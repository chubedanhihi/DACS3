package com.example.dacs3.ui.course

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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

// Data class bài học
data class Lesson(
    val id: Int,
    val title: String,
    val type: String, // vocabulary, grammar, listening, reading
    val durationMinutes: Int,
    val isCompleted: Boolean = false,
    val isLocked: Boolean = false
)

// Dữ liệu mẫu bài học
val sampleLessons = listOf(
    Lesson(1, "Từ vựng chủ đề Gia đình", "vocabulary", 15, isCompleted = false),
    Lesson(2, "Ngữ pháp: Thì hiện tại đơn", "grammar", 20, isCompleted = false),
    Lesson(3, "Luyện nghe: Giới thiệu bản thân", "listening", 25, isCompleted = false),
    Lesson(4, "Luyện đọc: Bài đọc hiểu cơ bản", "reading", 20, isLocked = true),
    Lesson(5, "Từ vựng chủ đề Trường học", "vocabulary", 15, isLocked = true),
    Lesson(6, "Ngữ pháp: Thì hiện tại tiếp diễn", "grammar", 20, isLocked = true),
    Lesson(7, "Luyện nghe: Hội thoại hàng ngày", "listening", 30, isLocked = true),
    Lesson(8, "Kiểm tra tổng hợp", "quiz", 45, isLocked = true),
)

@Composable
fun CourseDetailScreen(
    course: Course,
    onBack: () -> Unit = {},
    onLessonClick: (Lesson) -> Unit = {},
    onStartQuiz: () -> Unit = {}
) {
    val completedCount = sampleLessons.count { it.isCompleted }
    val progress = completedCount.toFloat() / sampleLessons.size

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
    ) {
        // ─── Header ───────────────────────────────────────
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PrimaryColor)
                    .padding(top = 52.dp, bottom = 24.dp, start = 16.dp, end = 16.dp)
            ) {
                Column {
                    // Back button
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color.White.copy(alpha = 0.2f), CircleShape)
                    ) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Quay lại", tint = Color.White)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.White.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = course.emoji, fontSize = 26.sp)
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = Color.White.copy(alpha = 0.2f)
                            ) {
                                Text(
                                    text = course.level,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            Text(
                                text = course.title,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Thống kê
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatItem(
                            modifier = Modifier.weight(1f),
                            icon = "📚",
                            value = "${sampleLessons.size}",
                            label = "Bài học"
                        )
                        StatItem(
                            modifier = Modifier.weight(1f),
                            icon = "✅",
                            value = "$completedCount",
                            label = "Đã học"
                        )
                        StatItem(
                            modifier = Modifier.weight(1f),
                            icon = "⏱",
                            value = "${sampleLessons.sumOf { it.durationMinutes }}p",
                            label = "Tổng thời gian"
                        )
                    }
                }
            }
        }

        // ─── Progress ─────────────────────────────────────
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Tiến độ học tập",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = "$completedCount/${sampleLessons.size} bài",
                            fontSize = 13.sp,
                            color = PrimaryColor,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = PrimaryColor,
                        trackColor = Color(0xFFEDE9FE)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "${(progress * 100).toInt()}% hoàn thành",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }
        }

        // ─── Nút bắt đầu ──────────────────────────────────
        item {
            Button(
                onClick = { if (sampleLessons.isNotEmpty()) onLessonClick(sampleLessons.first()) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryColor)
            ) {
                Icon(Icons.Default.PlayArrow, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (completedCount == 0) "Bắt đầu học" else "Tiếp tục học",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }

        // ─── Danh sách bài học ────────────────────────────
        item {
            Text(
                text = "Nội dung khoá học",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                modifier = Modifier.padding(start = 16.dp, top = 20.dp, bottom = 8.dp)
            )
        }

        itemsIndexed(sampleLessons) { index, lesson ->
            LessonItem(
                index = index + 1,
                lesson = lesson,
                onClick = {
                    if (!lesson.isLocked) onLessonClick(lesson)
                }
            )
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}

@Composable
private fun StatItem(modifier: Modifier, icon: String, value: String, label: String) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = Color.White.copy(alpha = 0.15f)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = icon, fontSize = 16.sp)
            Text(
                text = value,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Text(
                text = label,
                fontSize = 10.sp,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
private fun LessonItem(index: Int, lesson: Lesson, onClick: () -> Unit) {
    val typeIcon = when (lesson.type) {
        "vocabulary" -> "🔤"
        "grammar"    -> "📝"
        "listening"  -> "🎧"
        "reading"    -> "📖"
        "quiz"       -> "✏️"
        else         -> "📚"
    }
    val typeColor = when (lesson.type) {
        "vocabulary" -> Color(0xFFEDE9FE)
        "grammar"    -> Color(0xFFD1FAE5)
        "listening"  -> Color(0xFFDBEAFE)
        "reading"    -> Color(0xFFFEF3C7)
        "quiz"       -> Color(0xFFFFE4E6)
        else         -> Color(0xFFF1F5F9)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .background(
                if (lesson.isLocked) Color(0xFFF8F9FA) else Color.White,
                RoundedCornerShape(12.dp)
            )
            .clickable(enabled = !lesson.isLocked) { onClick() }
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Số thứ tự
        Box(
            modifier = Modifier
                .size(36.dp)
                .background(
                    if (lesson.isCompleted) PrimaryColor
                    else if (lesson.isLocked) Color(0xFFE5E7EB)
                    else typeColor,
                    CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            if (lesson.isCompleted) {
                Icon(Icons.Default.Check, contentDescription = null,
                    tint = Color.White, modifier = Modifier.size(16.dp))
            } else if (lesson.isLocked) {
                Icon(Icons.Default.Lock, contentDescription = null,
                    tint = Color(0xFF9CA3AF), modifier = Modifier.size(14.dp))
            } else {
                Text(text = "$index", fontSize = 13.sp,
                    fontWeight = FontWeight.Bold, color = PrimaryColor)
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = lesson.title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = if (lesson.isLocked) TextSecondary else TextPrimary
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 3.dp)
            ) {
                Text(text = typeIcon, fontSize = 11.sp)
                Text(
                    text = " ${lesson.type.replaceFirstChar { it.uppercase() }} • ${lesson.durationMinutes} phút",
                    fontSize = 11.sp,
                    color = TextSecondary
                )
            }
        }

        if (!lesson.isLocked) {
            Icon(
                Icons.Default.ArrowForwardIos,
                contentDescription = null,
                tint = PrimaryColor,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}