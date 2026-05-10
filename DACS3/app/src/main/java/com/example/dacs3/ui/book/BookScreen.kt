package com.example.dacs3.ui.book

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dacs3.ui.auth.BgColor
import com.example.dacs3.ui.auth.PrimaryColor
import com.example.dacs3.ui.auth.TextPrimary
import com.example.dacs3.ui.auth.TextSecondary

data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val price: Int,
    val originalPrice: Int,
    val rating: Float,
    val reviewCount: Int,
    val emoji: String,
    val color: Color,
    val category: String,
    val bookType: String
)

val bookCategories = listOf("Tất cả", "Từ vựng", "Ngữ pháp", "Luyện thi", "Giao tiếp", "Ebook")

val bookList = listOf(
    Book(1, "English Grammar in Use", "Raymond Murphy", 150000, 200000,
        4.8f, 1250, "📗", Color(0xFFD1FAE5), "Ngữ pháp", "physical"),
    Book(2, "Oxford Word Skills", "Ruth Gairns", 120000, 160000,
        4.6f, 890, "📘", Color(0xFFDBEAFE), "Từ vựng", "physical"),
    Book(3, "IELTS Practice Tests", "Peter May", 200000, 250000,
        4.9f, 2100, "📙", Color(0xFFFEF3C7), "Luyện thi", "physical"),
    Book(4, "English Vocabulary in Use", "Michael McCarthy", 95000, 120000,
        4.5f, 750, "📕", Color(0xFFFFE4E6), "Từ vựng", "ebook"),
    Book(5, "Speak English Fluently", "Alex Makar", 80000, 100000,
        4.3f, 430, "📓", Color(0xFFEDE9FE), "Giao tiếp", "ebook"),
    Book(6, "Business English", "Nick Brieger", 180000, 220000,
        4.7f, 560, "📒", Color(0xFFF0FDF4), "Giao tiếp", "physical"),
)

@Composable
fun BookScreen(
    onBookClick: (Book) -> Unit = {},
    cartCount: Int = 0,
    onCartClick: () -> Unit = {},
    onAddToCart: (Book) -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Tất cả") }

    val filteredBooks = bookList.filter { book ->
        val matchSearch = searchQuery.isEmpty() ||
                book.title.contains(searchQuery, ignoreCase = true) ||
                book.author.contains(searchQuery, ignoreCase = true)
        val matchCategory = selectedCategory == "Tất cả" ||
                book.category == selectedCategory ||
                (selectedCategory == "Ebook" && book.bookType == "ebook")
        matchSearch && matchCategory
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
    ) {
        // ─── Header ───────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(PrimaryColor)
                .padding(top = 52.dp, bottom = 16.dp, start = 24.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Cửa hàng sách",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "${bookList.size} đầu sách",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
            // Giỏ hàng — nhận cartCount và onCartClick từ MainScreen
            BadgedBox(
                badge = {
                    if (cartCount > 0) {
                        Badge { Text(text = cartCount.toString()) }
                    }
                }
            ) {
                IconButton(onClick = onCartClick) {
                    Icon(
                        Icons.Default.ShoppingCart,
                        contentDescription = "Giỏ hàng",
                        tint = Color.White
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // Search
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    placeholder = { Text("Tìm sách, tác giả...", color = TextSecondary) },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = null, tint = TextSecondary)
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PrimaryColor,
                        unfocusedBorderColor = Color(0xFFE5E7EB),
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White
                    )
                )
            }

            // Category filter
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    items(bookCategories) { category ->
                        val isSelected = selectedCategory == category
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = if (isSelected) PrimaryColor else Color.White,
                            modifier = Modifier.clickable { selectedCategory = category }
                        ) {
                            Text(
                                text = category,
                                fontSize = 13.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) Color.White else TextSecondary,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }

            // Book list
            items(filteredBooks) { book ->
                BookCard(
                    book = book,
                    onClick = { onBookClick(book) },
                    onAddToCart = { onAddToCart(book) }
                )
            }
        }
    }
}

@Composable
fun BookCard(book: Book, onClick: () -> Unit, onAddToCart: () -> Unit) {
    val discount = ((book.originalPrice - book.price).toFloat() / book.originalPrice * 100).toInt()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.padding(14.dp)) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(book.color),
                contentAlignment = Alignment.Center
            ) {
                Text(text = book.emoji, fontSize = 32.sp)
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = book.title,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = if (book.bookType == "ebook") Color(0xFFEDE9FE) else Color(0xFFD1FAE5)
                    ) {
                        Text(
                            text = if (book.bookType == "ebook") "Ebook" else "Sách",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (book.bookType == "ebook") PrimaryColor else Color(0xFF059669),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }

                Text(
                    text = book.author,
                    fontSize = 12.sp,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 2.dp)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Text(text = "⭐", fontSize = 11.sp)
                    Text(
                        text = " ${book.rating} (${book.reviewCount})",
                        fontSize = 11.sp,
                        color = TextSecondary
                    )
                }

                Row(
                    modifier = Modifier.padding(top = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${book.price.formatPrice()}đ",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryColor,
                        modifier = Modifier.weight(1f)
                    )
                    if (discount > 0) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFFFFE4E6)
                        ) {
                            Text(
                                text = "-$discount%",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE11D48),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = onAddToCart,
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryColor),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                        modifier = Modifier.height(32.dp)
                    ) {
                        Text(
                            text = "+ Giỏ hàng",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

fun Int.formatPrice(): String {
    return String.format("%,d", this).replace(",", ".")
}