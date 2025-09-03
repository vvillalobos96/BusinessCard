package com.example.businesscard

import android.graphics.drawable.Icon
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme
import java.io.StringReader

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CardLayout(

                    )
                }
            }
        }
    }
}

@Composable
fun CardHead(name: String, title: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.me)
    Column (
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(
            painter = image,
            contentDescription = null
        )
        Text(
            text = name,
            fontWeight = FontWeight.Bold,
            fontSize = 35.sp,
            color = Color.White,
            modifier = modifier
        )
        Text(
            text = title,
            fontSize = 25.sp,
            color = Color.White,
            modifier = modifier
        )
    }
}

@Composable
fun CardContact(iconName: Int, detail: String, modifier: Modifier = Modifier) {
    val icon = painterResource(iconName)
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = icon,
            contentDescription = null,
            Modifier.size(30.dp)
        )
        Text(
            text = detail,
            fontSize = 20.sp,
            color = Color.White,
            modifier = Modifier.padding(start = 10.dp)
        )
    }
}

@Composable
fun CardLayout(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.background(color = Color.Black)
    ) {
        CardHead(
            name = stringResource(R.string.fullName),
            title = stringResource(R.string.jobTitle)
        )
        Column(
            Modifier.padding(top = 75.dp)
        ) {
            CardContact(
                iconName = R.drawable.phoneicon,
                detail = stringResource(R.string.phone),
            )
            CardContact(
                iconName = R.drawable.emailicon,
                detail = stringResource(R.string.email)
            )
            CardContact(
                iconName = R.drawable.webicon,
                detail = stringResource(R.string.website)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BusinessCardTheme {
        CardLayout()
    }
}