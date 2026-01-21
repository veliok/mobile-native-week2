package com.example.week2.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalFocusManager
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.week2.domain.Task

@Composable
fun HomeScreen(taskViewModel: TaskViewModel = viewModel()) {
    // Näytetään joko filtteröidyt tai kaikki taskit
    val visibleTasks = if (taskViewModel.doneTasks) {
        taskViewModel.tasks.filter { it.done }
    } else {
        taskViewModel.tasks
    }

    Scaffold { paddingValues ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(24.dp)
        ) {
            // Painikkeet
            Row(modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Näytä done / näytä kaikki
                Button(onClick = {
                    taskViewModel.filterByDone()
                }) {
                    Text(if (taskViewModel.doneTasks) "Show all" else "Show done")
                }
                // Järjestä
                Button(onClick = { taskViewModel.sortByDueDate() }) {
                    Text("Sort")
                }
            }

            // Tekstikenttä uudelle taskille TaskInput Compose-funktiolla
            TaskInput(taskViewModel = taskViewModel)

            Spacer(modifier = Modifier.height(16.dp))

            // Taskilista TaskItem Compose-funktiolla
            LazyColumn(modifier = Modifier
                .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(items = visibleTasks) { item ->
                    TaskItem(
                        task = item,
                        onToggle = { taskViewModel.toggleDone(item.id) },
                        onDelete = { taskViewModel.removeTask(item.id) }
                    )
                }
            }
        }
    }
}

// Composable funktio taskilistalle
@Composable
fun TaskItem (
    task: Task,
    onToggle: () -> Unit,
    onDelete: () -> Unit
) {
    // Kortin väri muuttuu tilasta riippuen
    val containerColor = if (task.done) {
        MaterialTheme.colorScheme.surfaceVariant
    } else {
        MaterialTheme.colorScheme.surface
    }
    // Kortin läpinäkyvyys vaihtuu tilasta riippuen
    val alpha = if (task.done) 0.6f else 1f

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (task.done) 0.dp else 2.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = containerColor
        )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(12.dp)
                .alpha(alpha)
        ) {
            Checkbox(
                checked = task.done,
                onCheckedChange = { onToggle() }
            )

            Column(modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.bodyLarge,
                )
                Text(
                    text = task.dueDate,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = task.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Poistonappi
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete task",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

// Composable funktio tekstikentälle
@Composable
fun TaskInput(taskViewModel: TaskViewModel) {
    var text by remember { mutableStateOf("") }

    // FocusManager, jotta tekstikentän focus poistuukin joskus
    val focusManager = LocalFocusManager.current

    Row(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("New task") },
            singleLine = true,
            modifier = Modifier
                .weight(1f)
                .padding(bottom = 8.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))

        Button(onClick = {
            if (text.isNotBlank()) {
                taskViewModel.addTask(
                    Task(
                        id = taskViewModel.tasks.size + 1,
                        title = text,
                        description = "New task",
                        priority = 1,
                        dueDate = "2026-10-31",
                        done = false
                    )
                )
                text = ""
                focusManager.clearFocus()
            }
        },
            // Painikkeen tyyli
            modifier = Modifier.height(56.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Add")
        }
    }
}