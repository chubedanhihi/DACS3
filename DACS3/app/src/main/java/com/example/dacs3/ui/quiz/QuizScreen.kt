package com.example.dacs3.ui.quiz

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dacs3.ui.auth.BgColor
import com.example.dacs3.ui.auth.PrimaryColor
import com.example.dacs3.ui.auth.TextPrimary
import com.example.dacs3.ui.auth.TextSecondary
import kotlinx.coroutines.delay

data class QuizQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctAnswer: Int // index của đáp án đúng
)

val sampleQuestions = listOf(
    QuizQuestion(1, "\"Hello\" có nghĩa là gì?",
        listOf("Tạm biệt", "Xin chào", "Cảm ơn", "Xin lỗi"), 1),
    QuizQuestion(2, "Từ nào có nghĩa là \"đẹp\"?",
        listOf("Ugly", "Small", "Beautiful", "Fast"), 2),
    QuizQuestion(3, "\"Study\" thuộc loại từ nào?",
        listOf("Danh từ", "Tính từ", "Động từ", "Trạng từ"), 2),
    QuizQuestion(4, "Chọn nghĩa đúng của \"Knowledge\"",
        listOf("Kỹ năng", "Kiến thức", "Kinh nghiệm", "Học vấn"), 1),
    QuizQuestion(5, "\"Ambitious\" có nghĩa là gì?",
        listOf("Lười biếng", "Kiên nhẫn", "Tham vọng", "Thân thiện"), 2),
)

@Composable
fun QuizScreen(onBack: () -> Unit = {}) {
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var selectedAnswer by remember { mutableStateOf<Int?>(null) }
    var isAnswered by remember { mutableStateOf(false) }
    var score by remember { mutableStateOf(0) }
    var isFinished by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableStateOf(30) }

    val currentQuestion = sampleQuestions[currentQuestionIndex]
    val progress = (currentQuestionIndex + 1).toFloat() / sampleQuestions.size

    // Đếm ngược thời gian
    LaunchedEffect(currentQuestionIndex, isAnswered) {
        if (!isAnswered && !isFinished) {
            timeLeft = 30
            while (timeLeft > 0 && !isAnswered) {
                delay(1000)
                timeLeft--
            }
            if (!isAnswered) {
                isAnswered = true
            }
        }
    }

    if (isFinished) {
        // ─── Màn hình kết quả ─────────────────────────────
        QuizResultScreen(
            score = score,
            total = sampleQuestions.size,
            onRetry = {
                currentQuestionIndex = 0
                selectedAnswer = null
                isAnswered = false
                score = 0
                isFinished = false
                timeLeft = 30
            },
            onBack = onBack
        )
        return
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
                .padding(top = 52.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.Close, contentDescription = null, tint = Color.White)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Bài kiểm tra",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = "Câu ${currentQuestionIndex + 1}/${sampleQuestions.size}",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
            // Đồng hồ đếm ngược
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (timeLeft <= 10) Color(0xFFFFE4E6) else Color.White.copy(alpha = 0.2f)
            ) {
                Text(
                    text = "⏱ $timeLeft",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (timeLeft <= 10) Color(0xFFE11D48) else Color.White,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }

        // Progress bar
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(4.dp),
            color = Color(0xFFA78BFA),
            trackColor = PrimaryColor.copy(alpha = 0.3f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // ─── Câu hỏi ──────────────────────────────────
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Text(
                    text = currentQuestion.question,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    textAlign = TextAlign.Center,
                    lineHeight = 26.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                )
            }

            // ─── Các lựa chọn ─────────────────────────────
            currentQuestion.options.forEachIndexed { index, option ->
                val isCorrect = index == currentQuestion.correctAnswer
                val isSelected = selectedAnswer == index

                val bgColor = when {
                    !isAnswered -> if (isSelected) PrimaryColor.copy(alpha = 0.1f) else Color.White
                    isCorrect -> Color(0xFFD1FAE5)
                    isSelected && !isCorrect -> Color(0xFFFFE4E6)
                    else -> Color.White
                }
                val borderColor = when {
                    !isAnswered -> if (isSelected) PrimaryColor else Color(0xFFE5E7EB)
                    isCorrect -> Color(0xFF059669)
                    isSelected && !isCorrect -> Color(0xFFE11D48)
                    else -> Color(0xFFE5E7EB)
                }
                val textColor = when {
                    !isAnswered -> if (isSelected) PrimaryColor else TextPrimary
                    isCorrect -> Color(0xFF059669)
                    isSelected && !isCorrect -> Color(0xFFE11D48)
                    else -> TextPrimary
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(bgColor, RoundedCornerShape(12.dp))
                        .border(1.5.dp, borderColor, RoundedCornerShape(12.dp))
                        .clickable(enabled = !isAnswered) {
                            selectedAnswer = index
                            isAnswered = true
                            if (isCorrect) score++
                        }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Label A B C D
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = borderColor.copy(alpha = 0.15f),
                        modifier = Modifier.size(30.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = ('A' + index).toString(),
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = borderColor
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = option,
                        fontSize = 15.sp,
                        fontWeight = if (isAnswered && isCorrect) FontWeight.Bold else FontWeight.Normal,
                        color = textColor,
                        modifier = Modifier.weight(1f)
                    )
                    if (isAnswered) {
                        Text(
                            text = if (isCorrect) "✓" else if (isSelected) "✗" else "",
                            fontSize = 18.sp,
                            color = if (isCorrect) Color(0xFF059669) else Color(0xFFE11D48)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // ─── Nút tiếp theo ────────────────────────────
            if (isAnswered) {
                Button(
                    onClick = {
                        if (currentQuestionIndex < sampleQuestions.size - 1) {
                            currentQuestionIndex++
                            selectedAnswer = null
                            isAnswered = false
                            timeLeft = 30
                        } else {
                            isFinished = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryColor)
                ) {
                    Text(
                        text = if (currentQuestionIndex < sampleQuestions.size - 1)
                            "Câu tiếp theo →" else "Xem kết quả",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun QuizResultScreen(score: Int, total: Int, onRetry: () -> Unit, onBack: () -> Unit) {
    val percentage = (score.toFloat() / total * 100).toInt()
    val isPassed = percentage >= 60

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BgColor)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = if (isPassed) "🎉" else "😔", fontSize = 64.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = if (isPassed) "Chúc mừng!" else "Cố gắng hơn nhé!",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = if (isPassed) "Bạn đã vượt qua bài kiểm tra!" else "Bạn chưa đạt điểm tối thiểu",
            fontSize = 14.sp,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Score card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isPassed) Color(0xFFD1FAE5) else Color(0xFFFFE4E6)
            )
        ) {
            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "$score/$total",
                    fontSize = 52.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isPassed) Color(0xFF059669) else Color(0xFFE11D48)
                )
                Text(
                    text = "câu trả lời đúng",
                    fontSize = 14.sp,
                    color = if (isPassed) Color(0xFF059669) else Color(0xFFE11D48)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "$percentage%",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isPassed) Color(0xFF059669) else Color(0xFFE11D48)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onRetry,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryColor)
        ) {
            Text(
                text = "Làm lại",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Quay lại",
                fontSize = 15.sp,
                color = PrimaryColor
            )
        }
    }
}