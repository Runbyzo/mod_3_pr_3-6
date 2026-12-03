package com.runbyzo.mod_3_pr_3_6

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass

@Composable
fun AdaptiveApp(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    var selectedItem by rememberSaveable {
        mutableIntStateOf(0)
    }

    val items = listOf(
        "Главная",
        "Профиль",
        "Настройки"
    )

    when (windowSize) {

        WindowWidthSizeClass.Compact -> {
            // Для телефонов: одна колонка
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Адаптивное приложение",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Список разделов",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(12.dp))

                items.forEachIndexed { index, item ->
                    Button(
                        onClick = { selectedItem = index },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Text(item)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                DetailPanel(items[selectedItem])
            }
        }

        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded -> {
            // Для планшетов: две колонки
            Row(
                modifier = modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    Text(
                        text = "Список разделов",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    items.forEachIndexed { index, item ->
                        Button(
                            onClick = { selectedItem = index },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                        ) {
                            Text(item)
                        }
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(2f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.Center
                ) {
                    DetailPanel(items[selectedItem])
                }
            }
        }

        else -> {
            // Резервный вариант
            DetailPanel(items[selectedItem])
        }
    }
}

@Composable
fun DetailPanel(selectedItem: String) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = selectedItem,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Это информационная область выбранного раздела. " +
                        "Интерфейс автоматически адаптируется " +
                        "под размер экрана.",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

