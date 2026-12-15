package ph.edu.comteq.studyplaner.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FindInPage
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Unique UI Data Model for Tasks
data class TaskItemUi(
    val title: String,
    val subject: String,
    val dueDate: String,
    val priority: String,
    val isCompleted: Boolean
)

/**
 * Reusable Priority Pill Composable
 */
@Composable
fun PriorityPill(
    priority: String,
    modifier: Modifier = Modifier
) {
    val (backgroundColor, textColor) = when (priority.lowercase()) {
        "high" -> Pair(Color(0xFFFFEBEE), Color(0xFFD32F2F))
        "medium" -> Pair(Color(0xFFFFF3E0), Color(0xFFEF6C00))
        else -> Pair(Color(0xFFE8F5E9), Color(0xFF2E7D32))
    }

    Box(
        modifier = modifier
            .background(color = backgroundColor, shape = RoundedCornerShape(12.dp))
            .padding(horizontal = 8.dp, vertical = 2.dp)
    ) {
        Text(
            text = priority,
            color = textColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

/**
 * Reusable Task Card Composable
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskCard(
    task: TaskItemUi,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = { },
    onToggleCompletion: () -> Unit = { },
    onDeleteClick: () -> Unit = { }
) {
    val darkNavy = Color(0xFF0D0D5C)
    val purpleAccent = Color(0xFF6552A3)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE0E0E0)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Checkbox (Interactive - toggles task completion)
            Checkbox(
                checked = task.isCompleted,
                onCheckedChange = { onToggleCompletion() },
                colors = CheckboxDefaults.colors(
                    checkedColor = purpleAccent,
                    uncheckedColor = purpleAccent,
                    checkmarkColor = Color.White
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Task Details Column
            Column(
                modifier = Modifier.weight(1f)
            ) {
                // Title (Strikethrough if completed)
                Text(
                    text = task.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = darkNavy,
                    textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                )

                Spacer(modifier = Modifier.height(2.dp))

                // Subject name
                Text(
                    text = task.subject,
                    fontSize = 13.sp,
                    color = purpleAccent,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Due date (Only display Priority status badge for High level tasks)
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = "Due Date",
                        tint = Color.Gray,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = task.dueDate,
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                    if (task.priority.equals("High", ignoreCase = true)) {
                        Text(
                            text = " • ",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                        PriorityPill(priority = task.priority)
                    }
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Delete Task Button
            IconButton(onClick = onDeleteClick) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete Task",
                    tint = Color(0xFFD32F2F)
                )
            }
        }
    }
}

/**
 * Reusable Empty Tasks State Composable
 */
@Composable
fun EmptyTasksState(
    modifier: Modifier = Modifier,
    subjectFilter: String? = null,
    onAddTaskClick: () -> Unit = { }
) {
    val darkNavy = Color(0xFF0D0D5C)
    val buttonGreen = Color(0xFF2E7D32)

    val titleText = if (!subjectFilter.isNullOrBlank()) "No tasks for $subjectFilter" else "No tasks found"

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Color(0xFFF0E6FF), shape = RoundedCornerShape(40.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.FindInPage,
                contentDescription = "No Tasks",
                tint = Color(0xFF6552A3),
                modifier = Modifier.size(40.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = titleText,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = darkNavy
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Try adjusting your search or filter.",
            fontSize = 14.sp,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onAddTaskClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .padding(horizontal = 20.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = buttonGreen
            )
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add Task",
                tint = Color.White
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Add Task",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

private val defaultSampleSubjects = listOf(
    SubjectItemUi("Mathematics", 0, Icons.Default.Calculate, Color(0xFFF0E6FF), Color(0xFF7C4DFF)),
    SubjectItemUi("Science", 0, Icons.Default.Science, Color(0xFFE8F5E9), Color(0xFF2E7D32)),
    SubjectItemUi("English", 0, Icons.AutoMirrored.Filled.MenuBook, Color(0xFFFFF3E0), Color(0xFFEF6C00)),
    SubjectItemUi("Programming", 0, Icons.Default.Code, Color(0xFFE3F2FD), Color(0xFF1565C0))
)

/**
 * Reusable Subject Filter Card Box Composable
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectFilterCard(
    subjectName: String,
    icon: ImageVector,
    iconBackgroundColor: Color = Color(0xFFF0E6FF),
    iconTint: Color = Color(0xFF7C4DFF),
    taskCount: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val darkNavy = Color(0xFF0D0D5C)
    val selectedGrey = Color(0xFF616161)

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) selectedGrey else Color.White
        ),
        border = BorderStroke(
            width = if (isSelected) 2.dp else 1.dp,
            color = if (isSelected) Color(0xFF424242) else Color(0xFFE0E0E0)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 1.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(
                        color = if (isSelected) Color.White.copy(alpha = 0.25f) else iconBackgroundColor,
                        shape = RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = subjectName,
                    tint = if (isSelected) Color.White else iconTint,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(
                    text = subjectName,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected) Color.White else darkNavy
                )
                Text(
                    text = "$taskCount tasks",
                    fontSize = 11.sp,
                    color = if (isSelected) Color.White.copy(alpha = 0.85f) else Color.Gray
                )
            }
        }
    }
}

private fun getPriorityWeight(priority: String): Int {
    return when (priority.lowercase()) {
        "high" -> 1
        "medium" -> 2
        "low" -> 3
        else -> 4
    }
}

/**
 * Main Task List Screen UI Composable
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(
    modifier: Modifier = Modifier,
    tasks: List<TaskItemUi> = emptyList(),
    subjects: List<SubjectItemUi> = emptyList(),
    selectedSubjectFilter: String? = null,
    onSubjectFilterSelect: (String?) -> Unit = { },
    onToggleTaskCompletion: (TaskItemUi) -> Unit = { },
    onMoreClick: () -> Unit = { },
    onTaskClick: (TaskItemUi) -> Unit = { },
    onDeleteTask: (TaskItemUi) -> Unit = { },
    onBackClick: () -> Unit = { },
    onHomeClick: () -> Unit = { }
) {
    val darkNavy = Color(0xFF0D0D5C)
    val headerGray = Color(0xFF424242)
    val purpleAccent = Color(0xFF6552A3)
    val buttonGreen = Color(0xFF2E7D32)
    val backgroundColor = Color(0xFFF8F9FA)

    // Interactive Subject Filter state synced with parent parameter
    var currentSubjectFilter by remember(selectedSubjectFilter) { mutableStateOf(selectedSubjectFilter) }

    // Interactive Search & Status Filter States
    var searchQuery by remember { mutableStateOf("") }
    var selectedStatusFilter by remember { mutableStateOf("All") }

    val displaySubjects = if (subjects.isNotEmpty()) subjects else defaultSampleSubjects

    // Filter tasks by Subject + Search Query + Status Chip (All / Pending / Completed) and automatically sort High level tasks to top
    val displayedTasks = tasks
        .filter { task ->
            val matchesSubject = currentSubjectFilter.isNullOrBlank() ||
                    task.subject.equals(currentSubjectFilter, ignoreCase = true)

            val matchesSearch = searchQuery.isBlank() ||
                    task.title.contains(searchQuery, ignoreCase = true) ||
                    task.subject.contains(searchQuery, ignoreCase = true)

            val matchesStatus = when (selectedStatusFilter) {
                "Pending" -> !task.isCompleted
                "Completed" -> task.isCompleted
                else -> true
            }

            matchesSubject && matchesSearch && matchesStatus
        }
        .sortedWith(
            compareBy<TaskItemUi> { if (it.priority.equals("High", ignoreCase = true)) 0 else 1 }
                .thenBy { getPriorityWeight(it.priority) }
        )

    val pageTitle = if (!currentSubjectFilter.isNullOrBlank()) {
        "$currentSubjectFilter Tasks"
    } else {
        "Study Planner"
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = backgroundColor,
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { onHomeClick() }
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(
                                    color = Color(0xFF7C4DFF),
                                    shape = RoundedCornerShape(10.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.School,
                                contentDescription = "Go to Home",
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = pageTitle,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onMoreClick) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Add Task",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = headerGray
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(vertical = 12.dp)
        ) {
            // Search Field
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            text = "Search tasks by title...",
                            color = Color.Gray,
                            fontSize = 14.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search Icon",
                            tint = Color.Gray
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = "Clear Search",
                                    tint = Color.Gray
                                )
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color(0xFFD1C4E9),
                        focusedBorderColor = Color(0xFF757575),
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White
                    ),
                    singleLine = true
                )
            }

            // Subject Filter Cards Section
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text(
                        text = "Subject",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = darkNavy,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                    )

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        // "All Subjects" Card Box
                        item {
                            val isAllSelected = currentSubjectFilter.isNullOrBlank()
                            SubjectFilterCard(
                                subjectName = "All",
                                icon = Icons.Default.Folder,
                                iconBackgroundColor = Color(0xFFF0E6FF),
                                iconTint = Color(0xFF7C4DFF),
                                taskCount = tasks.size,
                                isSelected = isAllSelected,
                                onClick = {
                                    currentSubjectFilter = null
                                    onSubjectFilterSelect(null)
                                }
                            )
                        }

                        // Individual Subject Card Boxes
                        items(displaySubjects, key = { it.name }) { subject ->
                            val isSelected = currentSubjectFilter.equals(subject.name, ignoreCase = true)
                            val subjectTaskCount = tasks.count { it.subject.equals(subject.name, ignoreCase = true) }

                            SubjectFilterCard(
                                subjectName = subject.name,
                                icon = subject.icon,
                                iconBackgroundColor = subject.iconBackgroundColor,
                                iconTint = subject.iconTint,
                                taskCount = subjectTaskCount,
                                isSelected = isSelected,
                                onClick = {
                                    val newFilter = if (isSelected) null else subject.name
                                    currentSubjectFilter = newFilter
                                    onSubjectFilterSelect(newFilter)
                                }
                            )
                        }
                    }
                }
            }

            // Status Filter Chips Section (All, Pending, Completed)
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                ) {
                    listOf("All", "Pending", "Completed").forEach { filterLabel ->
                        val isSelected = selectedStatusFilter == filterLabel
                        val (selectedBg, selectedText) = when (filterLabel) {
                            "Pending" -> Pair(Color(0xFFFFEBEE), Color(0xFFD32F2F))
                            "Completed" -> Pair(Color(0xFFE8F5E9), Color(0xFF2E7D32))
                            else -> Pair(Color(0xFF616161), Color.White)
                        }

                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedStatusFilter = filterLabel },
                            label = {
                                Text(
                                    text = filterLabel,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = selectedBg,
                                selectedLabelColor = selectedText,
                                containerColor = Color(0xFFEEEEEE),
                                labelColor = darkNavy
                            ),
                            border = if (isSelected) {
                                when (filterLabel) {
                                    "Pending" -> FilterChipDefaults.filterChipBorder(borderColor = Color(0xFFEF9A9A), enabled = true, selected = true)
                                    "Completed" -> FilterChipDefaults.filterChipBorder(borderColor = Color(0xFFA5D6A7), enabled = true, selected = true)
                                    else -> null
                                }
                            } else FilterChipDefaults.filterChipBorder(
                                borderColor = Color(0xFFE0E0E0),
                                enabled = true,
                                selected = false
                            ),
                            shape = RoundedCornerShape(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                }
            }

            if (displayedTasks.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(350.dp)
                    ) {
                        EmptyTasksState(
                            subjectFilter = selectedSubjectFilter,
                            onAddTaskClick = onMoreClick
                        )
                    }
                }
            } else {
                // Task Cards List
                items(displayedTasks) { task ->
                    TaskCard(
                        task = task,
                        onClick = { onTaskClick(task) },
                        onToggleCompletion = { onToggleTaskCompletion(task) },
                        onDeleteClick = { onDeleteTask(task) }
                    )
                }

                // Add Task Button at bottom of list
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = onMoreClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .padding(horizontal = 20.dp),
                        shape = RoundedCornerShape(28.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = buttonGreen
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add Task",
                            tint = Color.White
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Add Task",
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskListScreenPreview() {
    TaskListScreen(
        tasks = listOf(
            TaskItemUi("Finish Jetpack Compose UI", "Programming", "May 24, 2025", "High", false)
        )
    )
}

@Preview(showBackground = true)
@Composable
fun EmptyTasksStatePreview() {
    EmptyTasksState()
}
