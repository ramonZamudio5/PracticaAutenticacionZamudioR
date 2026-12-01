package zamudio.ramon.practicaautenticacioinzamudior

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import zamudio.ramon.practicaautenticacioinzamudior.presentation.home.HomeScreen
import zamudio.ramon.practicaautenticacioinzamudior.presentation.initial.InitialScreen
import zamudio.ramon.practicaautenticacioinzamudior.presentation.login.LoginScreen
import zamudio.ramon.practicaautenticacioinzamudior.presentation.signup.SignUpScreen

@Composable
fun NavigationWrapper(
    navHostController: NavHostController,
    auth: FirebaseAuth,
    startDestination: String = "initial"
) {
    NavHost(navController = navHostController, startDestination = startDestination) {
        composable("initial") {
            InitialScreen(
                navigateToLogin = { navHostController.navigate("logIn") },
                navigateToSignUp = { navHostController.navigate("signUp") }
            )
        }
        composable("logIn") {
            LoginScreen(
                auth = auth,
                navigateToHome = {
                    navHostController.navigate("home") {
                        popUpTo("initial") { inclusive = true }
                    }
                },
                navigateBack = { navHostController.popBackStack() }
            )
        }
        composable("signUp") {
            SignUpScreen(
                auth = auth,
                navigateToHome = {
                    navHostController.navigate("home") {
                        popUpTo("initial") { inclusive = true }
                    }
                },
                navigateBack = { navHostController.popBackStack() }
            )
        }
        composable("home") {
            HomeScreen(
                auth = auth,
                onSignOut = {
                    navHostController.navigate("initial") {
                        popUpTo("home") { inclusive = true }
                    }
                })
        }
    }
}
