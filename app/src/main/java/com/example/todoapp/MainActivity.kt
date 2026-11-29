package com.example.todoapp

import android.os.Bundle
import androidx.compose.material3.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.todoapp.ui.theme.TodoAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TodoAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TaskScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Composable
fun TaskScreen(
    modifier: Modifier = Modifier
) {
    var newTaskTitle by rememberSaveable { mutableStateOf("") }
    val taskList = remember {
        mutableStateListOf(
            Task(1, "Купить хлеб", false),
            Task(2, "Вынести мусор", false)
        )
    }


    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        TextField(
            value = newTaskTitle,
            label = { Text("Новая задача") },
            onValueChange = { newValue -> newTaskTitle = newValue }
        )

        Button(
            onClick = {
                if (newTaskTitle.isNotBlank()) {
                    val maxId = taskList.maxOfOrNull { it.id } ?: 0
                    val newId = maxId + 1
                    taskList.add(Task(newId, newTaskTitle.trim(), false))
                    newTaskTitle = ""
                }
            }
        ) {
            Text("Добавить")
        }

        val doneCount = taskList.count { it.isDone }

        Text("Выполнено $doneCount из ${taskList.size}")

        LazyColumn {
            items(taskList, key = { task -> task.id })
            { task ->
                TaskItem(
                    task = task,
                    onCheckedChange = { isChecked ->
                        val index = taskList.indexOfFirst { it.id == task.id }
                        val updated = task.copy(isDone = isChecked)
                        taskList[index] = updated
                    },
                    onDelete = {
                        taskList.removeAll { it.id == task.id }
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TaskItemPreview() {
    TodoAppTheme{
        TaskItem(Task(1, "Купить хлеб", false),{},{})
    }
}