package com.example.dacs3.ui.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.dacs3.ui.auth.PrimaryColor
import com.example.dacs3.ui.book.*
import com.example.dacs3.ui.course.*
import com.example.dacs3.ui.home.HomeScreen
import com.example.dacs3.ui.lesson.FlashcardScreen
import com.example.dacs3.ui.navigation.BottomNavItem
import com.example.dacs3.ui.order.CheckoutScreen
import com.example.dacs3.ui.profile.ProfileScreen
import com.example.dacs3.ui.quiz.QuizScreen
import com.example.dacs3.ui.profile.EditProfileScreen
import com.example.dacs3.ui.order.OrderHistoryScreen
import com.example.dacs3.ui.notification.NotificationScreen
import com.example.dacs3.ui.help.HelpScreen
import com.example.dacs3.ui.library.MyBooksScreen
import com.example.dacs3.ui.reader.EbookReaderScreen

@Composable
fun MainScreen(onLogout: () -> Unit) {
    val navController = rememberNavController()
    var selectedRoute by remember { mutableStateOf(BottomNavItem.Home.route) }

    // State giỏ hàng toàn app
    var cartItems by remember { mutableStateOf(listOf<CartItem>()) }

    // Màn hình ẩn bottom nav
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute in listOf(
        BottomNavItem.Home.route,
        BottomNavItem.Course.route,
        BottomNavItem.Book.route,
        BottomNavItem.Profile.route
    )

    LaunchedEffect(navBackStackEntry) {
        currentRoute?.let { route ->
            if (listOf(
                    BottomNavItem.Home.route,
                    BottomNavItem.Course.route,
                    BottomNavItem.Book.route,
                    BottomNavItem.Profile.route
                ).contains(route)) {
                selectedRoute = route
            }
        }
    }

    val bottomNavItems = listOf(
        BottomNavItem.Home,
        BottomNavItem.Course,
        BottomNavItem.Book,
        BottomNavItem.Profile
    )

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(containerColor = Color.White, tonalElevation = 4.dp) {
                    bottomNavItems.forEach { item ->
                        val isSelected = selectedRoute == item.route
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = {
                                if (selectedRoute != item.route) {
                                    selectedRoute = item.route
                                    navController.navigate(item.route) {
                                        popUpTo(BottomNavItem.Home.route) {
                                            inclusive = false
                                            saveState = false
                                        }
                                        launchSingleTop = true
                                    }
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.title
                                )
                            },
                            label = { Text(text = item.title, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = PrimaryColor,
                                selectedTextColor = PrimaryColor,
                                indicatorColor = Color(0xFFEDE9FE),
                                unselectedIconColor = Color(0xFF9CA3AF),
                                unselectedTextColor = Color(0xFF9CA3AF)
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            // ─── Tab chính ────────────────────────────────
            composable(BottomNavItem.Home.route) {
                HomeScreen(
                    onNavigateToCourse = {
                        selectedRoute = BottomNavItem.Course.route
                        navController.navigate(BottomNavItem.Course.route)
                    },
                    onNavigateToBook = {
                        selectedRoute = BottomNavItem.Book.route
                        navController.navigate(BottomNavItem.Book.route)
                    }
                )
            }

            composable(BottomNavItem.Course.route) {
                CourseScreen(
                    onCourseClick = { course ->
                        navController.navigate("course_detail/${course.id}")
                    }
                )
            }

            composable(BottomNavItem.Book.route) {
                BookScreen(
                    onBookClick = { book ->
                        navController.navigate("book_detail/${book.id}")
                    },
                    cartCount = cartItems.size,
                    onCartClick = { navController.navigate("cart") },
                    onAddToCart = { book ->
                        val existing = cartItems.find { it.book.id == book.id }
                        cartItems = if (existing != null) {
                            cartItems.map {
                                if (it.book.id == book.id) it.copy(quantity = it.quantity + 1) else it
                            }
                        } else {
                            cartItems + CartItem(book)
                        }
                    }
                )
            }

            composable(BottomNavItem.Profile.route) {
                ProfileScreen(
                    onLogout = onLogout,
                    onNavigateToEditProfile = { navController.navigate("edit_profile") },
                    onNavigateToOrders = { navController.navigate("orders") },
                    onNavigateToNotifications = { navController.navigate("notifications") },
                    onNavigateToHelp = { navController.navigate("help") },
                    onNavigateToMyBooks = { navController.navigate("my_books") }  // ← thêm
                )
            }

            composable("edit_profile") {
                EditProfileScreen(
                    onBack = { navController.popBackStack() }
                )
            }

            // ─── Màn hình con khoá học ────────────────────
            composable("course_detail/{courseId}") { backStack ->
                val courseId = backStack.arguments?.getString("courseId")?.toIntOrNull() ?: 1
                val course = courseList.find { it.id == courseId } ?: courseList.first()
                CourseDetailScreen(
                    course = course,
                    onBack = { navController.popBackStack() },
                    onLessonClick = { lesson ->
                        if (lesson.type == "quiz") navController.navigate("quiz")
                        else navController.navigate("flashcard")
                    }
                )
            }

            composable("flashcard") {
                FlashcardScreen(onBack = { navController.popBackStack() })
            }

            composable("quiz") {
                QuizScreen(onBack = { navController.popBackStack() })
            }

            // ─── Màn hình con cửa hàng sách ──────────────
            composable("book_detail/{bookId}") { backStack ->
                val bookId = backStack.arguments?.getString("bookId")?.toIntOrNull() ?: 1
                val book = bookList.find { it.id == bookId } ?: bookList.first()
                BookDetailScreen(
                    book = book,
                    onBack = { navController.popBackStack() },
                    onAddToCart = { b ->
                        val existing = cartItems.find { it.book.id == b.id }
                        cartItems = if (existing != null) {
                            cartItems.map { if (it.book.id == b.id) it.copy(quantity = it.quantity + 1) else it }
                        } else {
                            cartItems + CartItem(b)
                        }
                        navController.popBackStack()
                    },
                    onBuyNow = { b ->
                        cartItems = listOf(CartItem(b))
                        navController.navigate("checkout")
                    }
                )
            }

            composable("cart") {
                CartScreen(
                    onBack = { navController.popBackStack() },
                    onCheckout = { items ->
                        cartItems = items
                        navController.navigate("checkout")
                    }
                )
            }

            composable("checkout") {
                CheckoutScreen(
                    cartItems = cartItems,
                    onBack = { navController.popBackStack() },
                    onOrderSuccess = {
                        cartItems = emptyList()
                        navController.navigate(BottomNavItem.Home.route) {
                            popUpTo(BottomNavItem.Home.route) { inclusive = true }
                        }
                    }
                )
            }

            composable("orders") {
                OrderHistoryScreen(
                    onBack = { navController.popBackStack() }
                )
            }

            composable("notifications") {
                NotificationScreen(
                    onBack = { navController.popBackStack() }
                )
            }
            composable("help") {
                HelpScreen(onBack = { navController.popBackStack() })
            }

            composable("my_books") {
                MyBooksScreen(
                    onBack = { navController.popBackStack() },
                    onReadBook = { book -> navController.navigate("reader/${book.id}") }
                )
            }
            composable("reader/{bookId}") { backStack ->
                val bookId = backStack.arguments?.getString("bookId")?.toIntOrNull() ?: 1
                val book = bookList.find { it.id == bookId } ?: bookList.first()
                EbookReaderScreen(book = book, onBack = { navController.popBackStack() })
            }
        }
    }
}