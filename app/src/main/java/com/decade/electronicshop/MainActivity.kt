package com.decade.electronicshop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.decade.electronicshop.data.models.Product
import com.decade.electronicshop.ui.screens.*
import com.decade.electronicshop.ui.theme.ElectronicShopTheme
import com.decade.electronicshop.ui.viewmodels.AuthViewModel
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ElectronicShopTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ElectronicShopApp()
                }
            }
        }
    }
}

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Trang chủ", Icons.Default.Home)
    object Cart : Screen("cart", "Giỏ hàng", Icons.Default.ShoppingCart)
    object Profile : Screen("profile", "Tài khoản", Icons.Default.Person)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ElectronicShopApp() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = remember { AuthViewModel() }
    val currentUser by authViewModel.currentUser

    // Check if user is logged in
    val isLoggedIn = currentUser != null
    val startDestination = if (isLoggedIn) "main" else "login"

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // Auth Screens
        composable("login") {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate("register")
                },
                onLoginSuccess = {
                    navController.navigate("main") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                viewModel = authViewModel
            )
        }

        composable("register") {
            RegisterScreen(
                onNavigateToLogin = {
                    navController.popBackStack()
                },
                onRegisterSuccess = {
                    navController.navigate("main") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                viewModel = authViewModel
            )
        }

        // Main App with Bottom Navigation
        composable("main") {
            MainScreenWithBottomNav(
                parentNavController = navController,
                authViewModel = authViewModel
            )
        }

        // Product Detail - Changed to use productId only
        composable(
            route = "product_detail/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            ProductDetailScreenWrapper(
                productId = productId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // Checkout Success
        composable(
            route = "checkout_success/{orderTotal}",
            arguments = listOf(navArgument("orderTotal") { type = NavType.LongType })
        ) { backStackEntry ->
            val orderTotal = backStackEntry.arguments?.getLong("orderTotal") ?: 0L
            CheckoutSuccessScreen(
                orderTotal = orderTotal,
                onNavigateHome = {
                    navController.navigate("main") {
                        popUpTo("main") { inclusive = true }
                    }
                }
            )
        }
    }
}

@Composable
fun ProductDetailScreenWrapper(
    productId: String,
    onNavigateBack: () -> Unit
) {
    val firestore = FirebaseFirestore.getInstance()
    var product by remember { mutableStateOf<Product?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(productId) {
        try {
            val doc = firestore.collection("products").document(productId).get().await()
            product = doc.toObject(Product::class.java)?.copy(id = doc.id)
            isLoading = false
        } catch (e: Exception) {
            error = e.message
            isLoading = false
        }
    }

    when {
        isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        error != null -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Lỗi: $error")
                    Button(onClick = onNavigateBack) {
                        Text("Quay lại")
                    }
                }
            }
        }
        product != null -> {
            ProductDetailScreen(
                product = product!!,
                onNavigateBack = onNavigateBack
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreenWithBottomNav(
    parentNavController: androidx.navigation.NavHostController,
    authViewModel: AuthViewModel
) {
    val navControllerBottom = rememberNavController()
    val navBackStackEntry by navControllerBottom.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val items = listOf(
        Screen.Home,
        Screen.Cart,
        Screen.Profile
    )

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp
            ) {
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = {
                            Icon(screen.icon, contentDescription = screen.title)
                        },
                        label = { Text(screen.title) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navControllerBottom.navigate(screen.route) {
                                popUpTo(navControllerBottom.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navControllerBottom,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToCart = {
                        navControllerBottom.navigate(Screen.Cart.route)
                    },
                    onProductClick = { product ->
                        parentNavController.navigate("product_detail/${product.id}")
                    }
                )
            }

            composable(Screen.Cart.route) {
                CartScreen(
                    onNavigateBack = {
                        navControllerBottom.popBackStack()
                    },
                    onCheckoutSuccess = { total ->
                        parentNavController.navigate("checkout_success/$total")
                    }
                )
            }

            composable(Screen.Profile.route) {
                ProfileScreen(
                    onNavigateToLogin = {
                        parentNavController.navigate("login") {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                    viewModel = authViewModel
                )
            }
        }
    }
}

