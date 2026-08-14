package com.example.apitwo

import android.R.attr.onClick
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apitwo.ui.theme.APITWOTheme

class StartActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
           welcomeScreen()
        }
    }
}



@Preview(showBackground = true)
@Composable
fun welcomeScreen() {
    val context= LocalContext.current
    Box(Modifier.fillMaxSize()) {
        Column() {
            Image(
                painter = painterResource(R.drawable.heroine),
                contentDescription = null,
                Modifier.height(400.dp).fillMaxWidth(),
                contentScale = ContentScale.Crop,

            )
            Column(Modifier.padding(16.dp).fillMaxWidth()) {

                Text(text = "Welcome to avisdevente",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(Modifier.height(18.dp))
                Text("Step into a modern digital marketplace" +
                        " designed for professionals and individuals." +
                        " Efficiently publish and discover online " +
                        "classified ads across the UEMOA" +
                        " region.",
                    textAlign = TextAlign.Center,
                    fontSize = 18.sp)
                Spacer(Modifier.height(18.dp))

                Button(onClick = {
                 val intent = Intent(context, RegisterActivity::class.java)
                    context.startActivity(intent)
                },
                    Modifier.fillMaxWidth(),
                 colors = ButtonDefaults.buttonColors(Color(0xFFFF9800))
                    )

                {
                    Text("Register",
                        fontWeight = FontWeight.SemiBold)
                }
                Spacer(Modifier.height(13.dp))
                Button(
                        onClick = {
                          val intent = Intent(context, LoginActivity::class.java)
                            context.startActivity(intent)
                     },
                    Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(androidx.compose.ui.graphics.Color(0xFFFF9800))
                )
                {
                   Text("Login")
                }
                Spacer(Modifier.height(18.dp))
                 Text("Or Login Using",
                     fontWeight = FontWeight.ExtraLight,
                     modifier = Modifier.fillMaxWidth(),
                     textAlign = TextAlign.Center,
                     fontSize = 15.sp)
                Spacer(Modifier.height(18.dp))
                HorizontalDivider(modifier = Modifier.height(1.dp))


            }
        }
    }
}