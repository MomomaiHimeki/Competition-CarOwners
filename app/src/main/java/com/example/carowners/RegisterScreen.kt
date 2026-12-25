package com.example.carowners

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.material3.TextButton
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation

@Composable
fun RegisterScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit
) {
    var username by remember {mutableStateOf("")}
    var realName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextButton(
            onClick = onBackClick
        ) {
            Text("返回")
        }
        Text("用户注册")

        OutlinedTextField(
            value = username,
            onValueChange = { input ->
                username = input
                    .filter { char ->
                        char in 'a'..'z' ||
                        char in 'A'..'Z' ||
                        char in '1'..'9'
                    }
                    .take(10)
            },
            label = { Text("账号") },
            placeholder = { Text("请输入账号") }
        )

        OutlinedTextField(
            value = realName,
            onValueChange = { input ->
                realName = input
                    .filter { char ->
                        char in 'a'..'z' ||
                        char in 'A'..'Z' ||
                        char in '0'..'9'
                    }
                    .take(12)
            },
            label = { Text("姓名") },
            placeholder = { Text("请输入姓名") }
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { input ->
                phone = input
                    .filter { char -> char in '0'..'9' }
                    .take(11)
            },
            label = { Text("手机号") },
            placeholder = { Text("请输入手机号") }
        )

        OutlinedTextField(
            value = email,
            onValueChange = { input ->
                email = input
                    .filter { char -> char in '0'..'9' }
            },
            label = { Text("邮箱") },
            placeholder = { Text("请输入邮箱") }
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

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { input ->
                confirmPassword = input
                    .filter { char ->
                        char in 'a'..'z' ||
                                char in 'A'..'Z' ||
                                char in '0'..'9'
                    }
                    .take(10)
            },
            label = { Text("确认密码") },
            placeholder = { Text("请确认密码") },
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
            }
        ) {
            Text("注册")
        }
    }
}