package com.example.a214186_fatimah2_drrimaniza_project2

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.AboutScreen
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.ApiLearningScreen
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.AuthScreen
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.BossChallengeScreen
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.CommunityScreen
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.HomeScreen
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.LogicPointScreen
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.MissionScreen
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.ProgressScreen
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.QuickMathScreen
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.StudyLocationScreen
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.SummaryListScreen
import com.example.a214186_fatimah2_drrimaniza_project2.ui.screens.WordFlowScreen
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.MissionViewModel
import com.example.a214186_fatimah2_drrimaniza_project2.viewmodel.StudentViewModel

object BottomRoutes {
    const val AUTH = "auth"
    const val HOME = "home"
    const val MISSION = "mission"
    const val PROGRESS = "progress"
    const val ABOUT = "about"
    const val SUMMARY = "summary"

    const val MATHEMATICS = "mathematics"
    const val ENGLISH = "english"
    const val CRITICAL_THINKING = "critical_thinking"
    const val INTEGRATED_ASSESSMENT = "integrated_assessment"

    const val API_LEARNING = "api_learning"
    const val COMMUNITY = "community"
    const val STUDY_LOCATION = "study_location"
}

data class BottomNavItem(
    val title: String,
    val icon: String,
    val route: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    studentViewModel: StudentViewModel,
    missionViewModel: MissionViewModel,
    onLogout: () -> Unit
)

{
    val navController = rememberNavController()

    val bottomItems = listOf(
        BottomNavItem("Home", "🏠", BottomRoutes.HOME),
        BottomNavItem("Quest", "🎯", BottomRoutes.MISSION),
        BottomNavItem("XP", "🏆", BottomRoutes.PROGRESS),
        BottomNavItem("API", "🌐", BottomRoutes.API_LEARNING),
        BottomNavItem("Cloud", "☁️", BottomRoutes.COMMUNITY),
        BottomNavItem("GPS", "📍", BottomRoutes.STUDY_LOCATION),
        BottomNavItem("Me", "👤", BottomRoutes.ABOUT)
    )

    Scaffold(
        topBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            if (currentRoute != BottomRoutes.AUTH) {
                TopAppBar(
                    title = { Text("FunLearn Quest") },
                    navigationIcon = {
                        if (currentRoute != BottomRoutes.HOME) {
                            IconButton(
                                onClick = {
                                    navController.navigate(BottomRoutes.HOME) {
                                        popUpTo(BottomRoutes.HOME) {
                                            inclusive = false
                                        }
                                        launchSingleTop = true
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = "Back to Home"
                                )
                            }
                        }
                    }
                )
            }
        },
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            if (currentRoute != BottomRoutes.AUTH) {
                NavigationBar {
                    bottomItems.forEach { item ->
                        NavigationBarItem(
                            selected = currentRoute == item.route,
                            onClick = {
                                if (currentRoute != item.route) {
                                    navController.navigate(item.route) {
                                        popUpTo(BottomRoutes.HOME) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            icon = { Text(item.icon) },
                            label = { Text(item.title) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = BottomRoutes.AUTH,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomRoutes.AUTH) {
                AuthScreen(
                    onAuthSuccess = {
                        navController.navigate(BottomRoutes.HOME) {
                            popUpTo(BottomRoutes.AUTH) {
                                inclusive = true
                            }
                        }
                    }
                )
            }

            composable(BottomRoutes.HOME) {
                HomeScreen(
                    studentViewModel = studentViewModel,
                    missionViewModel = missionViewModel,
                    onStartClick = {
                        navController.navigate(BottomRoutes.MISSION)
                    },
                    onAboutClick = {
                        navController.navigate(BottomRoutes.ABOUT)
                    },
                    onGameDetailClick = { }
                )
            }

            composable(BottomRoutes.MISSION) {
                MissionScreen(
                    missionViewModel = missionViewModel,
                    onQuickMathClick = {
                        navController.navigate(BottomRoutes.MATHEMATICS)
                    },
                    onWordFlowClick = {
                        navController.navigate(BottomRoutes.ENGLISH)
                    },
                    onLogicPointClick = {
                        navController.navigate(BottomRoutes.CRITICAL_THINKING)
                    },
                    onBossChallengeClick = {
                        navController.navigate(BottomRoutes.INTEGRATED_ASSESSMENT)
                    },
                    onViewProgressClick = {
                        navController.navigate(BottomRoutes.PROGRESS)
                    }
                )
            }

            composable(BottomRoutes.MATHEMATICS) {
                QuickMathScreen(
                    missionViewModel = missionViewModel,
                    onBackToMissionClick = {
                        navController.navigate(BottomRoutes.MISSION)
                    },
                    onViewProgressClick = {
                        navController.navigate(BottomRoutes.PROGRESS)
                    }
                )
            }

            composable(BottomRoutes.ENGLISH) {
                WordFlowScreen(
                    missionViewModel = missionViewModel,
                    onBackToMissionClick = {
                        navController.navigate(BottomRoutes.MISSION)
                    },
                    onViewProgressClick = {
                        navController.navigate(BottomRoutes.PROGRESS)
                    }
                )
            }

            composable(BottomRoutes.CRITICAL_THINKING) {
                LogicPointScreen(
                    missionViewModel = missionViewModel,
                    onBackToMissionClick = {
                        navController.navigate(BottomRoutes.MISSION)
                    },
                    onViewProgressClick = {
                        navController.navigate(BottomRoutes.PROGRESS)
                    }
                )
            }

            composable(BottomRoutes.INTEGRATED_ASSESSMENT) {
                BossChallengeScreen(
                    missionViewModel = missionViewModel,
                    onViewProgressClick = {
                        navController.navigate(BottomRoutes.PROGRESS)
                    }
                )
            }

            composable(BottomRoutes.PROGRESS) {
                ProgressScreen(
                    studentViewModel = studentViewModel,
                    missionViewModel = missionViewModel,
                    onResetClick = {
                        missionViewModel.resetWeeklyProgress()
                    }
                )
            }

            composable(BottomRoutes.API_LEARNING) {
                ApiLearningScreen(
                    onBackClick = {
                        navController.navigate(BottomRoutes.HOME)
                    }
                )
            }

            composable(BottomRoutes.COMMUNITY) {
                CommunityScreen(
                    studentViewModel = studentViewModel,
                    missionViewModel = missionViewModel,
                    onBackClick = {
                        navController.navigate(BottomRoutes.HOME)
                    }
                )
            }

            composable(BottomRoutes.STUDY_LOCATION) {
                StudyLocationScreen(
                    onBackClick = {
                        navController.navigate(BottomRoutes.HOME)
                    }
                )
            }

            composable(BottomRoutes.ABOUT) {
                AboutScreen(
                    missionViewModel = missionViewModel,
                    onLogoutClick = onLogout
                )
            }

            composable(BottomRoutes.SUMMARY) {
                SummaryListScreen(
                    missionViewModel = missionViewModel
                )
            }
        }
    }
}