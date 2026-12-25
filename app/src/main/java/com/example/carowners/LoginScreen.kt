package com.example.carowners

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.material3.TextButton
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.material3.Button

@Composable
fun LoginScreen (
    modifier: Modifier = Modifier,
    onRegisterClick: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "车主登录")
        Spacer(modifier = Modifier.height(32.dp))
        OutlinedTextField(
            value = username,
            onValueChange = { input ->
                username = input
                    .filter { char ->
                        char in 'a'..'z' ||
                                char in 'A'..'Z' ||
                                char in '0'..'9'
                    }
                    .take(10)
            },
            label = { Text("账号") },
            placeholder = { Text("请输入账号") }
        )
        OutlinedTextField(
            value = password,
            onValueChange = { input ->
                password = input
                    .filter { char ->
                        char in 'a'..'z' ||
                                char in 'A'..'Z' ||
                                char in '0'..'9'
                    }
                    .take(10)
            },
            label = { Text("密码") },
            placeholder = { Text("请输入密码") },
            visualTransformation =
                if (passwordVisible) {
                    VisualTransformation.None
                } else {
                    PasswordVisualTransformation()
                },
            trailingIcon = {
                TextButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {
                    Text(
                        if (passwordVisible) "隐藏" else "显示"
                    )
                }
            }
        )
        Button(
            onClick = {
                errorMessage = when {
                    username.isBlank() -> "请输入账号"
                    password.isBlank() -> "请输入密码"
                    password.length < 6 -> "密码长度不能少于6位"
                    else -> ""
                }
            }
        ) {
            Text("登录")
        }
        TextButton(
            onClick = onRegisterClick
        ) {
            Text("用户注册")
        }
        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage
            )
        }
    }
}