package com.example.inventory

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Context
import android.icu.util.Calendar
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.inventory.ui.theme.InventoryTheme
import androidx.compose.ui.graphics.Color.Companion.Blue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import com.example.inventory.ui.theme.Pink80
import com.example.inventory.ui.theme.Purple80
import android.R.color.white
import com.example.inventory.viewmodel.UserViewModel
import com.example.inventory.repository.UserRepoImp
import com.example.inventory.model.UserModel
import androidx.compose.ui.graphics.Color.Companion.White
import com.example.inventory.ui.theme.PrimaryNavy
import com.example.inventory.ui.theme.SecondarySky
import com.example.inventory.ui.theme.SuccessGreen
import com.example.inventory.ui.theme.TextDarkGray

class RegisterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           RegistrationBody()
        }
    }
}


@Composable
fun RegistrationBody() {

    val userViewModel = remember { UserViewModel(UserRepoImp()) }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var visibility by remember { mutableStateOf(false) }

    var checkbox by remember { mutableStateOf(false) }


    val context = LocalContext.current
    val activity = context as Activity

    val  calendar = Calendar.getInstance()

    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)

    var selectedDate by remember { mutableStateOf("") }

    val sharedPreference = context.getSharedPreferences(
        "user",
        Context.MODE_PRIVATE
    )

    LazyColumn {
        item {

            Text(
                "Join Inventory System",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                style = TextStyle(
                    fontSize = 30.sp,
                    color = PrimaryNavy,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            )
            Text(
                "Create an account to manage inventory ",
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Light,
                    color = TextDarkGray,
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier.padding(vertical = 20.dp)
            )
            Spacer(modifier = Modifier.height(30.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { data -> email = data },
                placeholder = { Text("abc@gmail.com") },
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = SecondarySky,
                    focusedContainerColor = SecondarySky,
                    focusedIndicatorColor = PrimaryNavy,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 15.dp)
            )
            Spacer(modifier = Modifier.height(30.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { data -> password = data },
                placeholder = { Text("*********") },
                colors = TextFieldDefaults.colors(
                    unfocusedContainerColor = SecondarySky,
                    focusedContainerColor = SecondarySky,
                    focusedIndicatorColor = PrimaryNavy,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 15.dp),
                visualTransformation = if (visibility) VisualTransformation.None
                else
                    PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { visibility = !visibility }) {
                        Icon(
                            painter = if (visibility)
                                painterResource(com.example.inventory.R.drawable.baseline_visibility_24)
                            else
                                painterResource(com.example.inventory.R.drawable.baseline_visibility_off_24),
                            contentDescription = null
                        )
                    }
                }
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 15.dp)
            ) {
                Text(
                    "Forget Password?",
                    style = TextStyle(
                        textAlign = TextAlign.Right,
                        fontSize = 16.sp,
                        color = PrimaryNavy
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = checkbox,
                        onCheckedChange = {
                            checkbox = it
                        },
                        colors = CheckboxDefaults.colors(
                            checkmarkColor = White,
                            checkedColor = SuccessGreen
                        )
                    )
                    Text("I agree to terms & Conditions")
                }

                OutlinedButton(
                    onClick = {
                        if (!checkbox) {
                            Toast.makeText(
                                context,
                                "please accept terms & conditions",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            userViewModel.register(email, password) { success, message, userId ->
                                if (success) {
                                    val model = UserModel(
                                        id = userId,
                                        firstName = "",
                                        lastName = "",
                                        email = email,
                                        gender = "",
                                        dob = selectedDate
                                    )
                                    userViewModel.addUserToDatabase(userId, model) { success, message ->
                                        if (success) {
                                            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                                            activity.finish()
                                        } else {
                                            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                } else {
                                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                                }
                            }
//                            if (!checkbox){
//                                Toast.makeText(
//                                    context,
//                                    "please accept terms & conditions",
//                                    Toast.LENGTH_SHORT
//                                ).show()
//                            }else{
//
////                            editor.putString("email",email)
////                            editor.putString("password", password)
////                            editor.putString("date", selectedDate)
////
////                            editor.apply()
////                            Toast.makeText(context,
////                                "Register success",
////                                Toast.LENGTH_SHORT).show()
//                            }

                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 15.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Blue)
                ) {
                    Text(
                        "Sign Up",
                        style = TextStyle(
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    )
                }


            }
        }


    }
 
}

