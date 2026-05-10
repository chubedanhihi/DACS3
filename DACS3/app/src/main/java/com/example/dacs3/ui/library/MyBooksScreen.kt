package com.example.dacs3.ui.library

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dacs3.ui.auth.BgColor
import com.example.dacs3.ui.auth.PrimaryColor
import com.example.dacs3.ui.auth.TextPrimary
import com.example.dacs3.ui.auth.TextSecondary
import com.example.dacs3.ui.book.Book
import com.example.dacs3.ui.book.bookList
import com.example.dacs3.ui.book.formatPrice

data class PurchasedBook(
    val book: Book,
    val purchasedAt: String,
    val readingProgress: Int = 0,
    val lastPageRead: Int = 0
)

val samplePurchasedBooks = listOf(
    PurchasedBook(bookList[0], "23/03/2026", readingProgress = 65, lastPageRead = 142),
    PurchasedBook(bookList[2], "22/03/2026", readingProgress = 10, lastPageRead = 24),
    PurchasedBook(bookList[3], "20/03/2026", readingProgress = 100, lastPageRead = 280),
    PurchasedBook(bookList[4], "18/03/2026", readingProgress = 0, lastPageRead = 0),
)

@Composable
fun MyBooksScreen(
    onBack: () -> Unit = {},
    onReadBook: (Book) -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Tất cả", "Đang đọc", "Đã xong")

    val filteredBooks = when (selectedTab) {
        1 -> samplePurchasedBooks.filter { it.readingProgress in 1..99 }
        2 -> samplePurchasedBooks.filter { it.readingProgress == 100 }
        else -> samplePurchasedBooks
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
    ) {
        // ─── Header ───────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(PrimaryColor)
                .padding(top = 52.dp, bottom = 16.dp, start = 8.dp, end = 16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Sách đã mua",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Text(
                        text = "${samplePurchasedBooks.size} cuốn sách",
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }
        }

        // ─── Tabs ─────────────────────────────────────────
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.White,
            contentColor = PrimaryColor
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title, fontSize = 13.sp) }
                )
            }
        }

        if (filteredBooks.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "📚", fontSize = 52.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Chưa có sách nào",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = "Hãy mua sách để bắt đầu đọc",
                        fontSize = 13.sp,
                        color = TextSecondary,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filteredBooks) { purchasedBook ->
                    PurchasedBookCard(
                        purchasedBook = purchasedBook,
                        onRead = { onReadBook(purchasedBook.book) }
                    )
                }
            }
        }
    }
}

@Composable
private fun PurchasedBookCard(
    purchasedBook: PurchasedBook,
    onRead: () -> Unit
) {
    val book = purchasedBook.book
    val progressColor = when {
        purchasedBook.readingProgress == 100 -> Color(0xFF059669)
        purchasedBook.readingProgress > 0    -> PrimaryColor
        else                                  -> Color(0xFF9CA3AF)
    }
    val statusText = when {
        purchasedBook.readingProgress == 100 -> "Đã đọc xong"
        purchasedBook.readingProgress > 0    -> "Đang đọc • Trang ${purchasedBook.lastPageRead}"
        else                                  -> "Chưa đọc"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            // Ảnh bìa
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(book.color),
                contentAlignment = Alignment.Center
            ) {
                Text(text = book.emoji, fontSize = 28.sp)
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = book.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    maxLines = 2
                )
                Text(
                    text = book.author,
                    fontSize = 12.sp,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 2.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Progress bar
                LinearProgressIndicator(
                    progress = { purchasedBook.readingProgress / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = progressColor,
                    trackColor = Color(0xFFE5E7EB)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = statusText,
                        fontSize = 11.sp,
                        color = progressColor,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "${purchasedBook.readingProgress}%",
                        fontSize = 11.sp,
                        color = progressColor,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Nút đọc
                Button(
                    onClick = onRead,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(36.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (purchasedBook.readingProgress == 0)
                            PrimaryColor else Color(0xFFEDE9FE)
                    )
                ) {
                    Icon(
                        Icons.Default.MenuBook,
                        contentDescription = null,
                        tint = if (purchasedBook.readingProgress == 0) Color.White else PrimaryColor,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = when {
                            purchasedBook.readingProgress == 0    -> "Bắt đầu đọc"
                            purchasedBook.readingProgress == 100  -> "Đọc lại"
                            else                                   -> "Tiếp tục đọc"
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (purchasedBook.readingProgress == 0) Color.White else PrimaryColor
                    )
                }
            }
        }
    }
}