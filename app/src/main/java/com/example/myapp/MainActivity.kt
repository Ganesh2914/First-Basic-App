package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapp.ui.theme.MyAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color= MaterialTheme.colorScheme.background

                ) {
                    GreetingImage(getString(R.string.happy_birthday_to_ganesh),
                        getString(R.string.from_akshitha),Modifier)
                }
            }
        }
    }
}

@Composable
fun GreetingImage(message:String,from:String,modifier: Modifier= Modifier){
    val image= painterResource(R.drawable.androidparty)
    Box(modifier) {
        Image(
            painter = image,
            contentDescription = null,
            modifier = modifier,
            contentScale = ContentScale.Crop,
            alpha = 0.8F

        )
        GreetingText(message = message, from = from)
    }

}

@Composable
fun GreetingText(message : String,from:String){

    Column (verticalArrangement = Arrangement.Center,
        modifier=Modifier.fillMaxSize()){
            Text(
                text = message,
                textAlign = TextAlign.Center,
                fontSize = 100.sp,
                lineHeight = 116.sp,
                modifier = Modifier
            )
        Text(
            text=from,
            fontSize = 36.sp,
            lineHeight = 50.sp,
            modifier= Modifier.align(alignment =Alignment.CenterHorizontally)
        )
    }

}

@Preview(showBackground = true)
@Composable
fun BirthdayCardPreview(){
    MyAppTheme {
//        GreetingText("Happy birthday to ganesh"," from Akshitha")
        GreetingImage("Happy birthday to ganesh"," from Akshitha",Modifier)
    }
}


