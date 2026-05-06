package com.example.noutaylanefzaoui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.noutaylanefzaoui.data.Difficulty
import com.example.noutaylanefzaoui.data.QuestionCategory
import com.example.noutaylanefzaoui.ui.screens.*
import com.example.noutaylanefzaoui.viewmodel.QuizViewModel

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object MainMenu : Screen("main_menu")
    object CategorySelect : Screen("category_select")
    object DifficultySettings : Screen("difficulty_settings")
    object Quiz : Screen("quiz")
    object Result : Screen("result")
}

@Composable
fun QuizNavigation(
    quizViewModel: QuizViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        // Screen 1: Splash Screen
        composable(route = Screen.Splash.route) {
            SplashScreen(
                onTimeout = {
                    navController.navigate(Screen.MainMenu.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // Screen 2: Main Menu
        composable(route = Screen.MainMenu.route) {
            MainMenuScreen(
                quizViewModel = quizViewModel,
                onStartQuiz = {
                    navController.navigate(Screen.CategorySelect.route)
                }
            )
        }

        // Screen 3: Category Selection
        composable(route = Screen.CategorySelect.route) {
            CategorySelectScreen(
                quizViewModel = quizViewModel,
                onCategorySelected = { category ->
                    // Store selected category
                    navController.currentBackStackEntry?.savedStateHandle?.set("selected_category", category.name)
                    navController.navigate(Screen.DifficultySettings.route)
                }
            )
        }

        // Screen 4: Difficulty & Settings
        composable(route = Screen.DifficultySettings.route) {
            val categoryName = navController.previousBackStackEntry?.savedStateHandle?.get<String>("selected_category") ?: "PUNIC"
            val category = try {
                QuestionCategory.valueOf(categoryName)
            } catch (e: IllegalArgumentException) {
                QuestionCategory.PUNIC
            }

            DifficultySettingsScreen(
                quizViewModel = quizViewModel,
                category = category,
                onStartQuiz = { difficulty, timerEnabled ->
                    quizViewModel.resetQuiz()
                    // Store quiz settings
                    navController.currentBackStackEntry?.savedStateHandle?.set("selected_difficulty", difficulty?.name ?: "ALL")
                    navController.currentBackStackEntry?.savedStateHandle?.set("timer_enabled", timerEnabled)
                    navController.currentBackStackEntry?.savedStateHandle?.set("selected_category", category.name)
                    navController.navigate(Screen.Quiz.route)
                },
                onBackPressed = {
                    navController.popBackStack()
                }
            )
        }

        // Screen 5: Quiz Gameplay
        composable(route = Screen.Quiz.route) {
            val categoryName = navController.previousBackStackEntry?.savedStateHandle?.get<String>("selected_category") ?: "PUNIC"
            val difficultyStr = navController.previousBackStackEntry?.savedStateHandle?.get<String>("selected_difficulty") ?: "ALL"
            val timerEnabled = navController.previousBackStackEntry?.savedStateHandle?.get<Boolean>("timer_enabled") ?: true

            val category = try {
                QuestionCategory.valueOf(categoryName)
            } catch (e: IllegalArgumentException) {
                QuestionCategory.PUNIC
            }

            val difficulty = when (difficultyStr) {
                "EASY" -> Difficulty.EASY
                "MEDIUM" -> Difficulty.MEDIUM
                "HARD" -> Difficulty.HARD
                else -> null
            }

            // Start quiz with parameters
            androidx.compose.runtime.LaunchedEffect(Unit) {
                quizViewModel.startQuiz(category, difficulty, timerEnabled)
            }

            QuizScreen(
                quizViewModel = quizViewModel,
                onQuizComplete = { percentage, score, totalQuestions ->
                    // Store results
                    navController.currentBackStackEntry?.savedStateHandle?.set("result_percentage", percentage)
                    navController.currentBackStackEntry?.savedStateHandle?.set("result_score", score)
                    navController.currentBackStackEntry?.savedStateHandle?.set("result_total", totalQuestions)
                    navController.currentBackStackEntry?.savedStateHandle?.set("result_category", category.name)
                    navController.navigate(Screen.Result.route)
                },
                onBackPressed = {
                    navController.popBackStack()
                }
            )
        }

        // Screen 6: Quiz Results
        composable(route = Screen.Result.route) {
            val percentage = navController.previousBackStackEntry?.savedStateHandle?.get<Int>("result_percentage") ?: 0
            val score = navController.previousBackStackEntry?.savedStateHandle?.get<Int>("result_score") ?: 0
            val totalQuestions = navController.previousBackStackEntry?.savedStateHandle?.get<Int>("result_total") ?: 0
            val categoryName = navController.previousBackStackEntry?.savedStateHandle?.get<String>("result_category") ?: "PUNIC"

            ResultScreen(
                quizViewModel = quizViewModel,
                percentage = percentage,
                score = score,
                totalQuestions = totalQuestions,
                categoryName = categoryName,
                onPlayAgain = {
                    quizViewModel.resetQuiz()
                    navController.navigate(Screen.CategorySelect.route) {
                        popUpTo(Screen.CategorySelect.route) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onMainMenu = {
                    quizViewModel.resetQuiz()
                    navController.navigate(Screen.MainMenu.route) {
                        popUpTo(Screen.MainMenu.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}