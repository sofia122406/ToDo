package ru.lyceum.android

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import ru.lyceum.android.ui.theme.LyceumCourseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LyceumCourseTheme {
                Todo()
            }
        }
    }
}

@Composable
fun Todo() {
    var text by remember { mutableStateOf("") }

    val tasks = remember { mutableStateListOf<String>() }
    val checked = remember { mutableStateListOf<Boolean>() }
    val ids = remember { mutableStateListOf<Int>() }
    var nextId by remember { mutableStateOf(1) }

    Column {

        Text("Список дел")

        TextField(
            value = text,
            onValueChange = { text = it }
        )

        Button(
            onClick = {
                tasks.add(text.trim())
                checked.add(false)
                ids.add(nextId)
                nextId++
                text = ""
            },
            enabled = text.isNotBlank()
        ) {
            Text("Добавить")
        }

        if (tasks.isEmpty()) {
            Text("задач пока нет")
        }

        LazyColumn {
            items(tasks.size) { index ->
                val task = tasks[index]
                Row(verticalAlignment = Alignment.CenterVertically) {

                    Checkbox(
                        checked = checked[index],
                        onCheckedChange = { checked[index] = it }
                    )

                    Text(task, modifier = Modifier.weight(1f))

                    Button(onClick = {
                        val id = ids[index]
                        val pos = ids.indexOf(id)
                        tasks.removeAt(pos)
                        checked.removeAt(pos)
                        ids.removeAt(pos)
                    }) {
                        Text("Удалить")
                    }
                }
            }
        }
    }
}he