
package com.example.postsapp.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.postsapp.data.model.Post

private val DetailBackground = Color(0xFFF5F6FA)
private val DetailAccent = Color(0xFF5865A8)
private val DetailText = Color(0xFF25283A)
private val DetailSecondary = Color(0xFF777D8E)

@Composable
fun PostDetailScreen(
    post: Post?,
    isLoading: Boolean,
    error: String?,
    onBack: () -> Unit,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DetailBackground)
    ) {
        // Верхняя панель
        TextButton(
            onClick = onBack,
            modifier = Modifier.padding(start = 8.dp, top = 8.dp)
        ) {
            Text(
                text = "← Назад",
                color = DetailAccent,
                fontWeight = FontWeight.SemiBold
            )
        }

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = DetailAccent)
                }
            }

            error != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Не удалось загрузить публикацию",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = DetailText
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = error,
                        color = DetailSecondary
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = onRetry,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DetailAccent
                        )
                    ) {
                        Text("Повторить")
                    }
                }
            }

            post != null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp)
                        .padding(bottom = 24.dp)
                ) {
                    Spacer(modifier = Modifier.height(12.dp))

                    // Номер публикации
                    Surface(
                        color = Color(0xFFE6E9F7),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "ПУБЛИКАЦИЯ №${post.id}",
                            modifier = Modifier.padding(
                                horizontal = 12.dp,
                                vertical = 8.dp
                            ),
                            color = DetailAccent,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Заголовок
                    Text(
                        text = post.title.replaceFirstChar {
                            it.uppercase()
                        },
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = DetailText
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Текст публикации
                    Text(
                        text = "СОДЕРЖАНИЕ",
                        style = MaterialTheme.typography.labelMedium,
                        color = DetailSecondary,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = post.body.replaceFirstChar {
                            it.uppercase()
                        },
                        style = MaterialTheme.typography.bodyLarge,
                        color = DetailText,
                        lineHeight = MaterialTheme.typography.bodyLarge.lineHeight * 1.3
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    // Информация об авторе
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 2.dp
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {
                            Text(
                                text = "ИНФОРМАЦИЯ",
                                style = MaterialTheme.typography.labelMedium,
                                color = DetailSecondary,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            Text(
                                text = "Автор публикации",
                                style = MaterialTheme.typography.bodySmall,
                                color = DetailSecondary
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "Пользователь №${post.userId}",
                                style = MaterialTheme.typography.titleMedium,
                                color = DetailText,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
        }
    }
}
