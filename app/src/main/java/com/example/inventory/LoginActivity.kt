package com.example.inventory

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inventory.ui.theme.InventoryTheme
import androidx.compose.ui.graphics.Color.Companion.Blue
import com.example.inventory.ui.theme.Purple80
import com.example.inventory.viewmodel.UserViewModel
import com.example.inventory.repository.UserRepoImp
import com.example.inventory.ui.theme.PrimaryNavy
import com.example.inventory.ui.theme.SecondarySky

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           LoginBody()
        }
    }
}

@Composable
fun LoginBody(){


    val userViewModel = remember { UserViewModel(UserRepoImp()) }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var visibility by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val activity = context as Activity

    val sharedPreferences = context.getSharedPreferences("User", Context.MODE_PRIVATE)

    val localEmail : String? = sharedPreferences.getString("email","")
    val localPassword : String? = sharedPreferences.getString("password","")
    LazyColumn {
        item {
            Column {
                Text(
                    "Welcome Back",
                    modifier = Modifier.fillMaxWidth(),
                    style = TextStyle(
                        textAlign = TextAlign.Center,
                        fontSize = 25.sp,
                        color = Blue,
                        fontWeight = FontWeight.Bold
                    )
                )

                Text("Login to manage products and inventory",
                    style = TextStyle(
                        textAlign = TextAlign.Center,
                        color = Color.Gray.copy(0.8f)
                    ),
                    modifier = Modifier.padding(vertical = 20.dp)
                )


                Spacer(modifier = Modifier.height(30.dp))
                OutlinedTextField(
                    value = email,
                    onValueChange = { data ->
                        email = data
                    },
                    placeholder = {
                        Text("abc@gmail.com")
                    },
                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = SecondarySky,
                        focusedContainerColor = SecondarySky,
                        focusedIndicatorColor = PrimaryNavy,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 15.dp)
                )
                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { data ->
                        password = data
                    },
                    placeholder = {
                        Text("*******")
                    },

                    colors = TextFieldDefaults.colors(
                        unfocusedContainerColor = SecondarySky,
                        focusedContainerColor = SecondarySky,
                        focusedIndicatorColor = PrimaryNavy,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 15.dp),
                    visualTransformation = if (visibility) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        IconButton(onClick = {
                            visibility = !visibility
                        }) {
                            Icon(
                                painter = if (visibility)
                                    painterResource(com.example.inventory.R.drawable.baseline_visibility_24)
                                else
                                    painterResource(
                                    com.example.inventory.R.drawable.baseline_visibility_off_24),
                                null

                            )

                        }
                    }
                )


            }

            Column(modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 15.dp)) {
                Text(
                    "Forget Password?",
                    style = TextStyle(
                        textAlign = TextAlign.Right,
                        fontSize = 16.sp,
                        color = Blue
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable {
                            userViewModel.forgetPassword(email) { success, message ->
                                Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                            }
                        }
                )
                Button(onClick = {
                    userViewModel.login(email, password) { success, message ->
                        if (success) {
                            Toast.makeText(
                                context, message,
                                Toast.LENGTH_SHORT
                            ).show()
                            activity.finish()
                        } else {
                            Toast.makeText(
                                context, message,
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }

//                if(localEmail == email && localPassword == password){
//                    val intent = Intent(
//                        context,
//                        DashboardActivity::class.java
//                    )
//                    context.startActivity(intent)
//                    activity.finish()
//                }else{
//                    Toast.makeText(context,"Invalid login", Toast.LENGTH_LONG).show()
//                }

                },
                    modifier = Modifier.fillMaxWidth()) {
                    Text("Login")
                }
                Text("Don't have an account, Signup", modifier = Modifier.clickable() {
                    val intent = Intent(
                        context,
                        LoginActivity::class.java
                    )

                    context.startActivity(intent)

                })
            }

        }
    }

}