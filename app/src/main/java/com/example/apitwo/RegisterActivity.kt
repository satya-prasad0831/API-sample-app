@file:kotlin.OptIn(ExperimentalMaterial3Api::class)

package com.example.apitwo
import android.R.string.yes
import android.content.Intent
import android.net.Uri
import androidx.compose.material3.ExperimentalMaterial3Api
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.OptIn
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.apitwo.model.countries
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import coil.compose.AsyncImage
import com.example.apitwo.api.RetrofitInstance
import com.example.apitwo.model.Country
import com.example.apitwo.model.RegisterRequest
import kotlinx.coroutines.launch
import java.net.URI


class RegisterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RegisterScreen()
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3Api::class,
    ExperimentalMaterial3Api::class
)
@Preview(showBackground = true)
@Composable
fun RegisterScreen(){
    val context= LocalContext.current

    val scope= rememberCoroutineScope()

    var name by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    var selectedCountry by remember { mutableStateOf(countries[0]) }

    var phoneNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var whatsapp by remember { mutableStateOf("") }
    var commercialCode by remember { mutableStateOf("") }
    var isProfessional by remember { mutableStateOf(false) }

    var acceptedTerms by remember { mutableStateOf(false) }

    var imageUri by remember {
        mutableStateOf<Uri?>(null)
    }
    val galleryLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri ->

            imageUri = uri

        }




    Box(Modifier
        .fillMaxSize()
        .padding(16.dp)){
       Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally)
       {
           Spacer(Modifier.height(50.dp))
           Text(text = "Register",
              fontSize = 25.sp,
              fontWeight = FontWeight.Bold,
              )
           Spacer(Modifier.height(10.dp))

           Text(text = "Fill out the form to register",
               fontSize = 15.sp,
               fontWeight = FontWeight.SemiBold)
           Spacer(Modifier.height(10.dp))

           Spacer(modifier = Modifier.height(10.dp))
           LazyColumn() {
              item {
                  Row(Modifier
                      .fillMaxWidth()
                      .height(80.dp),Arrangement.SpaceBetween) {
                      if (imageUri == null) {

                          Image(
                              painter = painterResource(R.drawable.frame24),
                              contentDescription = null,
                              contentScale = ContentScale.Crop,
                              modifier = Modifier
                                  .height(80.dp)
                                  .clickable {
                                      galleryLauncher.launch("image/*")
                                  }
                          )

                      } else {

                          AsyncImage(
                              model = imageUri,
                              contentDescription = null,
                              modifier = Modifier
                                  .height(80.dp)
                                  .clickable {
                                      galleryLauncher.launch("image/*")
                                  }
                          )

                      }

                      Column(verticalArrangement = Arrangement.Center) {
                          Text(text = "(Upload your profile picture,")
                          Spacer(modifier = Modifier.height(5.dp))
                          Text(text = "Image size to download")
                          Spacer(modifier = Modifier.height(5.dp))
                          Text(text = "200x100px)")
                      }
                  }
                  Spacer(Modifier.height(10.dp))
                  Text(
                      text = "Full name*",
                      fontWeight = FontWeight.SemiBold
                  )
                  Spacer(modifier = Modifier.height(5.dp))
                  TextField(
                      value = name,
                      onValueChange = {
                          name= it
                      },
                      modifier = Modifier.fillMaxWidth(),
                      placeholder = {
                          Text("Enter full name here")
                      }
                  )
                  Spacer(modifier = Modifier.height(5.dp))
                  Text("Country",
                      fontWeight = FontWeight.SemiBold)
                  Spacer(modifier = Modifier.height(5.dp))
                  ExposedDropdownMenuBox(
                      expanded = expanded,
                      onExpandedChange = {
                          expanded = !expanded
                      }
                  ) {
                      TextField(
                          value = selectedCountry.code,
                          onValueChange = {

                          },
                          readOnly = true,
                          modifier = Modifier
                              .fillMaxWidth()
                              .menuAnchor(),
                          trailingIcon = {
                              ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                          }
                      )
                      ExposedDropdownMenu(
                          expanded = expanded,
                          onDismissRequest = {
                              expanded = false
                          }
                      ) {

                          countries.forEach { country ->

                              DropdownMenuItem(
                                  text = {
                                      Text("${country.name} (${country.code})")
                                  },
                                  onClick = {
                                      selectedCountry = country
                                      expanded = false
                                  }
                              )

                          }
                      }
                  }
                  Text(
                      text = "Phone Number",
                      fontWeight = FontWeight.SemiBold
                  )

                  Spacer(Modifier.height(5.dp))

                  Row {

                      TextField(
                          value = selectedCountry.code,
                          onValueChange = {},
                          readOnly = true,
                          modifier = Modifier.width(90.dp)
                      )

                      Spacer(Modifier.width(8.dp))

                      TextField(
                          value = phoneNumber,
                          onValueChange = {
                              phoneNumber = it
                          },
                          modifier = Modifier.weight(1f),
                          placeholder = {
                              Text("Enter phone number")
                          }
                      )

                  }
                  Spacer(Modifier.height(10.dp))

                  Text(
                      "Whatsapp Number",
                      fontWeight = FontWeight.SemiBold
                  )

                  TextField(
                      value = whatsapp,
                      onValueChange = {
                          whatsapp = it
                      },
                      modifier = Modifier.fillMaxWidth(),
                      placeholder = {
                          Text("Enter whatsapp number")
                      }
                  )
                  Spacer(Modifier.height(10.dp))

                  Text("Email")

                  TextField(
                      value = email,
                      onValueChange = {
                          email = it
                      },
                      modifier = Modifier.fillMaxWidth(),
                      placeholder = {
                          Text("Enter email")
                      }
                  )
                  Spacer(Modifier.height(10.dp))

                  Text("Password")

                  TextField(
                      value = password,
                      onValueChange = {
                          password = it
                      },
                      modifier = Modifier.fillMaxWidth(),
                      placeholder = {
                          Text("Enter password")
                      }
                  )
                  Spacer(Modifier.height(10.dp))

                  Text("Address")

                  TextField(
                      value = address,
                      onValueChange = {
                          address = it
                      },
                      modifier = Modifier.fillMaxWidth(),
                      placeholder = {
                          Text("Enter address")
                      }
                  )
                  Spacer(Modifier.height(10.dp))




                  Row(
                      verticalAlignment = Alignment.CenterVertically
                  ) {
                      Text(
                          text = "Are you a professional?",
                          fontWeight = FontWeight.SemiBold
                      )
                      Spacer(Modifier.width(25.dp))
                      RadioButton(
                          selected = isProfessional,
                          onClick = {
                              isProfessional = true
                          }
                      )

                      Text("Yes")

                      Spacer(modifier = Modifier.width(20.dp))

                      RadioButton(
                          selected = !isProfessional,
                          onClick = {
                              isProfessional = false
                          }
                      )

                      Text("No")
                  }
                  Spacer(Modifier.height(10.dp))

                  Text("Commercial Code")

                  TextField(
                      value = commercialCode,
                      onValueChange = {
                          commercialCode = it
                      },
                      modifier = Modifier.fillMaxWidth()
                  )
                  Spacer(modifier = Modifier.height(10.dp))

                  Row(
                      verticalAlignment = Alignment.CenterVertically
                  ) {

                      Checkbox(
                          checked = acceptedTerms,
                          onCheckedChange = {
                              acceptedTerms = it
                          }
                      )

                      Text("I accept the Terms and Conditions")
                  }
                  Spacer(Modifier.height(20.dp))

                  Button(
                      onClick = {

                          scope.launch {
                              if (name.isEmpty()||
                                  email.isEmpty()||
                                  password.isEmpty()||
                                  address.isEmpty()){

                                  Toast.makeText(context, "Please fill all the details ", Toast.LENGTH_SHORT).show()
                                  return@launch
                              }
                              if (!acceptedTerms){
                                  Toast.makeText(context, "Please Accept Terms and Conditions", Toast.LENGTH_SHORT).show()
                                  return@launch
                              }

                              val request = RegisterRequest(
                                  name = name,
                                  country = selectedCountry.name,
                                  phone = selectedCountry.code + phoneNumber,
                                  whatsapp = whatsapp,
                                  email = email,
                                  password = password,
                                  address = address,
                                  professional = isProfessional,
                                  commercialCode = commercialCode
                              )

                              val response= RetrofitInstance.api.register(request)


                              if (response.isSuccessful){
                                  Toast.makeText(context, "Registered successfully", Toast.LENGTH_SHORT).show()

                                  val intent= Intent(context, LoginActivity::class.java)
                                  context.startActivity(intent)
                              }
                              else{
                                  Toast.makeText(context,"Register Unsuccessful", Toast.LENGTH_SHORT).show()
                              }

                          }


                          },
                      modifier = Modifier.fillMaxWidth(),
                      colors = ButtonDefaults.buttonColors(Color.Red)
                  ) {
                      Text("Register")
                  }
                  Spacer(modifier = Modifier.height(15.dp))
                   Row() {
                          Text("Do you already have an account? ", color = Color.Red)
                       Text(text = "Log-in", Modifier.clickable{
                           val intent= Intent(context, LoginActivity::class.java)
                           context.startActivity(intent)
                       }
                       )
                   }
                  }
              }
           }
       }
    }
