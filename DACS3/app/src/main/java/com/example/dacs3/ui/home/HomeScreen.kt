package com.example.dacs3.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dacs3.ui.auth.BgColor
import com.example.dacs3.ui.auth.PrimaryColor
import com.example.dacs3.ui.auth.TextPrimary
import com.example.dacs3.ui.auth.TextSecondary
import com.example.dacs3.utils.SessionManager

// Màu bổ sung cho HomeScreen
val Purple100 = Color(0xFFEDE9FE)
val Purple600 = Color(0xFF7C3AED)
val Teal100   = Color(0xFFD1FAE5)
val Teal600   = Color(0xFF059669)
val Amber100  = Color(0xFFFEF3C7)
val Amber600  = Color(0xFFD97706)
val Red100    = Color(0xFFFFE4E6)
val Red600    = Color(0xFFE11D48)

@Composable
fun HomeScreen(onNavigateToCourse: () -> Unit, onNavigateToBook: () -> Unit) {
    val context = LocalContext.current
    val sessionManager = remember { SessionManager(context) }
    val userName = sessionManager.getUserName() ?: "Học viên"

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // ─── Header ───────────────────────────────────────
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PrimaryColor)
                    .padding(top = 52.dp, bottom = 28.dp, start = 24.dp, end = 24.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Xin chào! 👋",
                                fontSize = 14.sp,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                            Text(
                                text = userName,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        // Avatar
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.25f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = userName.first().uppercaseChar().toString(),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Streak banner
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color.White.copy(alpha = 0.18f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(text = "🔥", fontSize = 22.sp)
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "Chuỗi học liên tiếp",
                                    fontSize = 12.sp,
                                    color = Color.White.copy(alpha = 0.8f)
                                )
                                Text(
                                    text = "1 ngày",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                            Spacer(modifier = Modifier.weight(1f))
                            Text(
                                text = "Tiếp tục học →",
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.9f),
                                modifier = Modifier.clickable { onNavigateToCourse() }
                            )
                        }
                    }
                }
            }
        }

        // ─── Thống kê nhanh ───────────────────────────────
        item {
            Spacer(modifier = Modifier.height(20.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    modifier = Modifier.weight(1f),
                    emoji = "📚",
                    value = "0",
                    label = "Bài đã học",
                    bgColor = Purple100,
                    textColor = Purple600
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    emoji = "✅",
                    value = "0",
                    label = "Quiz đã làm",
                    bgColor = Teal100,
                    textColor = Teal600
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    emoji = "🛒",
                    value = "0",
                    label = "Sách đã mua",
                    bgColor = Amber100,
                    textColor = Amber600
                )
            }
        }

        // ─── Khoá học nổi bật ─────────────────────────────
        item {
            Spacer(modifier = Modifier.height(24.dp))
            SectionHeader(
                title = "Khoá học nổi bật",
                onSeeAll = { onNavigateToCourse() }
            )
            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(sampleCourses) { course ->
                    CourseCard(course = course, onClick = { onNavigateToCourse() })
                }
            }
        }

        // ─── Sách mới nhất ────────────────────────────────
        item {
            Spacer(modifier = Modifier.height(24.dp))
            SectionHeader(
                title = "Sách mới nhất",
                onSeeAll = { onNavigateToBook() }
            )
            Spacer(modifier = Modifier.height(12.dp))

            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(sampleBooks) { book ->
                    BookCard(book = book, onClick = { onNavigateToBook() })
                }
            }
        }

        // ─── Tiếp tục học ─────────────────────────────────
        item {
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "Tiếp tục học",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            ContinueLearningCard(onClick = { onNavigateToCourse() })
        }
    }
}

// ─── Sub-components ───────────────────────────────────────

@Composable
private fun SectionHeader(title: String, onSeeAll: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
        Text(
            text = "Xem tất cả",
            fontSize = 13.sp,
            color = PrimaryColor,
            modifier = Modifier.clickable { onSeeAll() }
        )
    }
}

@Composable
private fun StatCard(
    modifier: Modifier = Modifier,
    emoji: String,
    value: String,
    label: String,
    bgColor: Color,
    textColor: Color
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = bgColor
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = emoji, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
            Text(
                text = label,
                fontSize = 10.sp,
                color = textColor.copy(alpha = 0.7f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
private fun CourseCard(course: SampleCourse, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(200.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            // Header màu
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .background(course.color),
                contentAlignment = Alignment.Center
            ) {
                Text(text = course.emoji, fontSize = 32.sp)
            }
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = course.level,
                    fontSize = 11.sp,
                    color = PrimaryColor,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = course.title,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "${course.lessons} bài học",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { 0f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp)),
                    color = PrimaryColor,
                    trackColor = Purple100
                )
            }
        }
    }
}

@Composable
private fun BookCard(book: SampleBook, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(140.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(book.color),
                contentAlignment = Alignment.Center
            ) {
                Text(text = book.emoji, fontSize = 36.sp)
            }
            Column(modifier = Modifier.padding(10.dp)) {
                Text(
                    text = book.title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    maxLines = 2,
                    lineHeight = 18.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = book.price,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryColor
                )
            }
        }
    }
}

@Composable
private fun ContinueLearningCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Purple100),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "📖", fontSize = 22.sp)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Từ vựng cơ bản A1",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = "Bài 1 • Chưa bắt đầu",
                    fontSize = 12.sp,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { 0f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .clip(RoundedCornerShape(2.dp)),
                    color = PrimaryColor,
                    trackColor = Purple100
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Icon(
                imageVector = Icons.Default.ArrowForward,
                contentDescription = null,
                tint = PrimaryColor,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

// ─── Sample data (sẽ thay bằng API sau) ──────────────────

data class SampleCourse(
    val title: String,
    val level: String,
    val lessons: Int,
    val emoji: String,
    val color: Color
)

data class SampleBook(
    val title: String,
    val price: String,
    val emoji: String,
    val color: Color
)

val sampleCourses = listOf(
    SampleCourse("Tiếng Anh A1", "Cơ bản", 20, "🔤", Color(0xFFEDE9FE)),
    SampleCourse("Tiếng Anh B1", "Trung cấp", 30, "📝", Color(0xFFD1FAE5)),
    SampleCourse("IELTS Prep", "Nâng cao", 40, "🎯", Color(0xFFFEF3C7)),
)

val sampleBooks = listOf(
    SampleBook("English Grammar in Use", "150.000đ", "📗", Color(0xFFD1FAE5)),
    SampleBook("Oxford Vocabulary", "120.000đ", "📘", Color(0xFFDBEAFE)),
    SampleBook("IELTS 10 Tests", "200.000đ", "📙", Color(0xFFFEF3C7)),
)