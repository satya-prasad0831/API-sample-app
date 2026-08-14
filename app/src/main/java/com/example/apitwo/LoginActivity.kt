package com.example.apitwo

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.VerticalAlignmentLine
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity
import com.example.apitwo.api.RetrofitInstance
import com.example.apitwo.model.DeviceDetails
import com.example.apitwo.model.LoginRequest
import com.example.apitwo.model.isInternetAvailable
import com.example.apitwo.ui.theme.APITWOTheme
import kotlinx.coroutines.launch
import java.net.UnknownHostException

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Loginscreen()
        }
    }
}


@Preview(showBackground = true)
@Composable
fun Loginscreen() {

    var email by remember {
        mutableStateOf("")
    }
    var password by remember {
        mutableStateOf("")
    }
    var isChecked by remember {
        mutableStateOf(false)
    }
    val isEmailValid =
        android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()

    val isPasswordvalid =
        password.length >= 6

    val context = LocalContext.current

    val scope = rememberCoroutineScope()

    var isLoading by remember {
        mutableStateOf(false)
    }

    Box(Modifier.fillMaxSize())
    {
        Column()

        {
            Image(
                painter = painterResource(R.drawable.monalisa),
                contentDescription = null,
                Modifier
                    .height(320.dp)
                    .fillMaxWidth(),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(5.dp))
            Column(Modifier.padding(16.dp)) {
                Text(
                    text = "Log In",
                    Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 25.sp
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = "Login to your screen ",
                    Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(15.dp))
                Text("E-mail!", fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(5.dp))
                TextField(
                    value = email,
                    onValueChange = { email = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("enter email here")
                    }
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text("Password*", fontWeight = FontWeight.SemiBold)
                TextField(
                    value = password,
                    onValueChange = {
                        password = it
                    },
                    Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("enter password here")
                    }
                )
                Spacer(modifier = Modifier.height(10.dp))

                Box(Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = isChecked,
                                onCheckedChange = {
                                    isChecked = it
                                }
                            )
                            Text(
                                text = "Remember me",
                            )
                        }
                        Text(
                            text = "forgot your password ?",
                            modifier = Modifier.clickable {
                                val intent= Intent(context, ForgotActivity::class.java)
                                context.startActivity(intent)
                            },
                            color = Color.DarkGray
                        )
                    }
                }
                Spacer(Modifier.height(15.dp))
                Button(
                    onClick = {
                        if (!isEmailValid) {
                            Toast.makeText(context, "Enter valid email", Toast.LENGTH_SHORT).show()
                        } else if (!isPasswordvalid) {
                            Toast.makeText(
                                context, "password must be greater than or equal to 6 characters",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            scope.launch {
                                Log.e("TAG", "Loginscreen:API call ")
                                val request = LoginRequest(
                                    email = email,
                                    password = password,
                                    device_id = "123456789",
                                    platform = 2,
                                    device_details = DeviceDetails(
                                        device_name = Build.MODEL,
                                        os_version = Build.VERSION.RELEASE,

                                        app_version = "1.0"
                                    )
                                )

                                try {

                                    if (isInternetAvailable(context)) {
                                        isLoading = true
                                        val response = RetrofitInstance.api.login(request)
                                        if (response.isSuccessful) {
                                            Log.d("login_API", response.body().toString())
                                            //isLoading = false

                                        } else {
                                            Toast.makeText(
                                                context,
                                                "${response.errorBody()?.string()}",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                          //  isLoading = false

                                            Log.d(
                                                "Login_API",
                                                response.message().toString() ?: "unknown errorRe"
                                            )
                                        }
                                        isLoading = false

                                    } else {
                                        Toast.makeText(
                                            context,
                                            "please connect to internet",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }


                                } catch (e: Exception) {

                                    Toast.makeText(
                                        context,
                                        "Something went wrong",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    Log.e("TAG", e.toString())
                                } catch (e: UnknownHostException) {

                                    Toast.makeText(
                                        context,
                                        "Unable to connect to server",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    Log.e("TAG", e.toString())

                                } finally {
                                    //isLoading = false
                                }
                            }
                        }
                    },
                    enabled = !isLoading,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFF9800),
                        contentColor = Color.White
                    )
                ) {
                    Text("Login")
                }
                Spacer(Modifier.height(15.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(text = "Don't have an account?")
                    Spacer(Modifier.width(5.dp))
                    Text(
                        text = "Sign-up",
                        color = Color.Red,
modifier = Modifier.clickable{
    val intent= Intent(context, RegisterActivity::class.java)
    context.startActivity(intent)
}
                        )
                }
                Spacer(Modifier.width(15.dp))
                HorizontalDivider(
                    Modifier, DividerDefaults.Thickness, DividerDefaults.color,
                )
            }

        }

        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
    }
}