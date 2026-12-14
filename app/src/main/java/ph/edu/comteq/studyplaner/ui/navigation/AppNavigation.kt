package ph.edu.comteq.studyplaner.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Science
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import ph.edu.comteq.studyplaner.ui.screens.HomeScreen
import ph.edu.comteq.studyplaner.ui.screens.SubjectFormScreen
import ph.edu.comteq.studyplaner.ui.screens.SubjectItemUi
import ph.edu.comteq.studyplaner.ui.screens.SubjectManagementScreen
import ph.edu.comteq.studyplaner.ui.screens.TaskFormScreen
import ph.edu.comteq.studyplaner.ui.screens.TaskItemUi
import ph.edu.comteq.studyplaner.ui.screens.TaskListScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: Routes.HOME

    // Shared Tasks State across screens
    val tasksList = remember { mutableStateListOf<TaskItemUi>() }
    var selectedTaskToEdit by remember { mutableStateOf<TaskItemUi?>(null) }
    var activeSubjectFilter by remember { mutableStateOf<String?>(null) }

    // Shared Subjects State across screens
    val defaultSubjects = listOf(
        SubjectItemUi("Mathematics", 0, Icons.Default.Calculate, Color(0xFFF0E6FF), Color(0xFF7C4DFF)),
        SubjectItemUi("Science", 0, Icons.Default.Science, Color(0xFFE8F5E9), Color(0xFF2E7D32)),
        SubjectItemUi("English", 0, Icons.AutoMirrored.Filled.MenuBook, Color(0xFFFFF3E0), Color(0xFFEF6C00)),
        SubjectItemUi("Programming", 0, Icons.Default.Code, Color(0xFFE3F2FD), Color(0xFF1565C0))
    )
    val subjectsList = remember { mutableStateListOf<SubjectItemUi>().apply { addAll(defaultSubjects) } }

    val topLevelRoutes = listOf(Routes.HOME, Routes.TASKS, Routes.SUBJECTS)
    val showBottomBar = currentRoute in topLevelRoutes

    val navigateToHome = {
        activeSubjectFilter = null
        navController.navigate(Routes.HOME) {
            popUpTo(navController.graph.findStartDestination().id) {
                inclusive = false
            }
            launchSingleTop = true
        }
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                AppBottomBar(
                    currentRoute = currentRoute,
                    onItemClick = { route ->
                        if (route == Routes.HOME) {
                            navigateToHome()
                        } else {
                            if (route == Routes.TASKS) {
                                activeSubjectFilter = null
                            }
                            navController.navigate(route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.HOME) {
                HomeScreen(
                    tasks = tasksList,
                    subjects = subjectsList,
                    onSubjectClick = { subjectName ->
                        activeSubjectFilter = subjectName
                        navController.navigate(Routes.TASKS)
                    }
                )
            }
            composable(Routes.TASKS) {
                TaskListScreen(
                    tasks = tasksList,
                    subjects = subjectsList,
                    selectedSubjectFilter = activeSubjectFilter,
                    onSubjectFilterSelect = { newFilter ->
                        activeSubjectFilter = newFilter
                    },
                    onToggleTaskCompletion = { taskToToggle ->
                        val index = tasksList.indexOf(taskToToggle)
                        if (index != -1) {
                            tasksList[index] = taskToToggle.copy(isCompleted = !taskToToggle.isCompleted)
                        }
                    },
                    onMoreClick = {
                        selectedTaskToEdit = null
                        navController.navigate(Routes.ADD_TASK)
                    },
                    onTaskClick = { task ->
                        selectedTaskToEdit = task
                        navController.navigate(Routes.EDIT_TASK)
                    },
                    onDeleteTask = { taskToDelete ->
                        tasksList.remove(taskToDelete)
                    },
                    onBackClick = {
                        activeSubjectFilter = null
                        navController.popBackStack()
                    },
                    onHomeClick = navigateToHome
                )
            }
            composable(Routes.SUBJECTS) {
                SubjectManagementScreen(
                    subjects = subjectsList,
                    onAddSubjectClick = { navController.navigate(Routes.ADD_SUBJECT) },
                    onSubjectClick = { navController.navigate(Routes.EDIT_SUBJECT) },
                    onDeleteSubject = { subjectToDelete ->
                        subjectsList.remove(subjectToDelete)
                    },
                    onHomeClick = navigateToHome
                )
            }
            composable(Routes.ADD_TASK) {
                TaskFormScreen(
                    isEditMode = false,
                    initialTask = null,
                    defaultSubject = activeSubjectFilter,
                    availableSubjects = subjectsList.map { it.name },
                    onBackClick = { navController.popBackStack() },
                    onSaveTask = { newTask ->
                        tasksList.add(newTask)
                    }
                )
            }
            composable(Routes.EDIT_TASK) {
                TaskFormScreen(
                    isEditMode = true,
                    initialTask = selectedTaskToEdit,
                    defaultSubject = activeSubjectFilter,
                    availableSubjects = subjectsList.map { it.name },
                    onBackClick = { navController.popBackStack() },
                    onSaveTask = { updatedTask ->
                        selectedTaskToEdit?.let { oldTask ->
                            val index = tasksList.indexOf(oldTask)
                            if (index != -1) {
                                tasksList[index] = updatedTask
                            }
                        }
                    },
                    onDeleteTask = {
                        selectedTaskToEdit?.let { taskToDelete ->
                            tasksList.remove(taskToDelete)
                        }
                    }
                )
            }
            composable(Routes.ADD_SUBJECT) {
                SubjectFormScreen(
                    isEditMode = false,
                    onBackClick = { navController.popBackStack() },
                    onSaveSubject = { newSubject ->
                        subjectsList.add(newSubject)
                    }
                )
            }
            composable(Routes.EDIT_SUBJECT) {
                SubjectFormScreen(
                    isEditMode = true,
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}
