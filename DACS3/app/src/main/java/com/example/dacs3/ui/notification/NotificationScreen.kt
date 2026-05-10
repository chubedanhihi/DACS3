package com.example.dacs3.ui.notification

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dacs3.ui.auth.BgColor
import com.example.dacs3.ui.auth.PrimaryColor
import com.example.dacs3.ui.auth.TextPrimary
import com.example.dacs3.ui.auth.TextSecondary

data class Notification(
    val id: Int,
    val title: String,
    val body: String,
    val type: NotificationType,
    val time: String,
    var isRead: Boolean = false
)

enum class NotificationType(val emoji: String, val color: Color, val bgColor: Color) {
    REMINDER("⏰", Color(0xFF7C3AED), Color(0xFFEDE9FE)),
    ORDER("🛍️", Color(0xFF059669), Color(0xFFD1FAE5)),
    SYSTEM("📢", Color(0xFF2563EB), Color(0xFFDBEAFE)),
    PROMOTION("🎁", Color(0xFFD97706), Color(0xFFFEF3C7))
}

val sampleNotifications = listOf(
    Notification(1, "Nhắc nhở học tập",
        "Bạn chưa học hôm nay! Hãy duy trì streak của mình nhé 🔥",
        NotificationType.REMINDER, "5 phút trước", false),
    Notification(2, "Đơn hàng đang giao",
        "Đơn hàng #DACS367890 đang trên đường đến bạn. Dự kiến giao trong 2-3 ngày.",
        NotificationType.ORDER, "1 giờ trước", false),
    Notification(3, "Khuyến mãi đặc biệt",
        "Giảm 20% tất cả sách tiếng Anh trong hôm nay. Đừng bỏ lỡ!",
        NotificationType.PROMOTION, "3 giờ trước", true),
    Notification(4, "Hoàn thành bài học",
        "Chúc mừng! Bạn đã hoàn thành bài học Từ vựng chủ đề Gia đình.",
        NotificationType.SYSTEM, "Hôm qua", true),
    Notification(5, "Đơn hàng thành công",
        "Đơn hàng #DACS312345 đã được giao thành công. Cảm ơn bạn đã mua hàng!",
        NotificationType.ORDER, "2 ngày trước", true),
    Notification(6, "Nhắc nhở học tập",
        "Streak của bạn là 3 ngày liên tiếp! Tiếp tục học để đạt mục tiêu.",
        NotificationType.REMINDER, "3 ngày trước", true),
    Notification(7, "Cập nhật hệ thống",
        "Ứng dụng vừa được cập nhật với nhiều tính năng mới. Khám phá ngay!",
        NotificationType.SYSTEM, "1 tuần trước", true),
)

@Composable
fun NotificationScreen(onBack: () -> Unit = {}) {
    var notifications by remember { mutableStateOf(sampleNotifications) }
    val unreadCount = notifications.count { !it.isRead }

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
                .padding(top = 52.dp, bottom = 16.dp, start = 8.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Thông báo",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                if (unreadCount > 0) {
                    Text(
                        text = "$unreadCount chưa đọc",
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }
            // Đánh dấu tất cả đã đọc
            if (unreadCount > 0) {
                IconButton(
                    onClick = {
                        notifications = notifications.map { it.copy(isRead = true) }
                    }
                ) {
                    Icon(
                        Icons.Default.DoneAll,
                        contentDescription = "Đánh dấu tất cả đã đọc",
                        tint = Color.White
                    )
                }
            }
        }

        if (notifications.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "🔔", fontSize = 52.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Chưa có thông báo",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                // Chưa đọc
                val unread = notifications.filter { !it.isRead }
                val read   = notifications.filter { it.isRead }

                if (unread.isNotEmpty()) {
                    item {
                        SectionLabel(text = "Chưa đọc (${unread.size})")
                    }
                    items(unread) { notification ->
                        NotificationItem(
                            notification = notification,
                            onRead = {
                                notifications = notifications.map {
                                    if (it.id == notification.id) it.copy(isRead = true) else it
                                }
                            }
                        )
                    }
                }

                if (read.isNotEmpty()) {
                    item {
                        SectionLabel(text = "Đã đọc")
                    }
                    items(read) { notification ->
                        NotificationItem(notification = notification, onRead = {})
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        color = TextSecondary,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    )
}

@Composable
private fun NotificationItem(
    notification: Notification,
    onRead: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (!notification.isRead) PrimaryColor.copy(alpha = 0.04f)
                else Color.Transparent
            )
            .clickable { if (!notification.isRead) onRead() }
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.Top
    ) {
        // Icon type
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(notification.type.bgColor, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(text = notification.type.emoji, fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = notification.title,
                    fontSize = 14.sp,
                    fontWeight = if (!notification.isRead) FontWeight.Bold else FontWeight.Medium,
                    color = TextPrimary,
                    modifier = Modifier.weight(1f)
                )
                // Chấm đỏ chưa đọc
                if (!notification.isRead) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(PrimaryColor, CircleShape)
                    )
                }
            }
            Text(
                text = notification.body,
                fontSize = 13.sp,
                color = TextSecondary,
                lineHeight = 18.sp,
                modifier = Modifier.padding(top = 3.dp),
                maxLines = 2
            )
            Text(
                text = notification.time,
                fontSize = 11.sp,
                color = notification.type.color,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(top = 5.dp)
            )
        }
    }

    Divider(
        modifier = Modifier.padding(start = 72.dp),
        color = Color(0xFFF1F5F9),
        thickness = 0.5.dp
    )
}