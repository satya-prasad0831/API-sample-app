package com.example.apitwo

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apitwo.viewmodel.ForgotViewModel

class ForgotActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ForgotScreen()
        }
    }
}



@Preview(showBackground = true)
@Composable
fun ForgotScreen() {
    var email by remember {
        mutableStateOf("")
    }
    val isemailvalid = Patterns.EMAIL_ADDRESS.matcher(email).matches()
    val viewModel = ForgotViewModel()
    val context= LocalContext.current
    Box(Modifier.fillMaxSize()){
        Column() {
        Image(
            painter = painterResource(R.drawable.monalisa),
            contentDescription = null,
            Modifier
                .height(400.dp)
                .fillMaxWidth(),
            contentScale = ContentScale.Crop
        )
            Spacer(Modifier.height(15.dp))
            Column(Modifier
                .fillMaxWidth()
                .padding(16.dp),){
                Text(
                    text = "Forgot your password?",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.W600,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(8.dp))
              Text(text =  "Enter registered email address to reset your password",
                  modifier = Modifier.fillMaxWidth(),
                  textAlign = TextAlign.Center,
                  fontSize = 18.sp

              )
                Spacer(Modifier.height(18.dp))
                  Text(text = "e-mail*",
                      fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                TextField(
                    value = email,
                    onValueChange = {
                        email= it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder= {
                        Text("Enter Your Email Address here")
                    }
                )
                Spacer(Modifier.height(18.dp))
                Button(
                    onClick = {
                       if (isemailvalid){
                        viewModel.forgotPassword(email)
                       }
                        else{
                           Toast.makeText(context, "Please Enter Valid E-mail address", Toast.LENGTH_SHORT).show()
                        }
                    },
                    Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor= Color(0xFFFF9800))
                )
                {
                 Text("Submit",
                     fontSize = 17.sp,
                     fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(8.dp))
                 Button(
                     onClick = {
                         val intent= Intent(context, LoginActivity::class.java)
                         context.startActivity(intent)
                     },
                     Modifier.fillMaxWidth(),
                     colors = ButtonDefaults.buttonColors(containerColor = androidx.compose.ui.graphics.Color.White)
                 ) {
                     Text("Login",
                         color = Color(0xFFFF9800),
                         fontWeight = FontWeight.Bold
                     )
                 }

            }

            }
        }
    }
