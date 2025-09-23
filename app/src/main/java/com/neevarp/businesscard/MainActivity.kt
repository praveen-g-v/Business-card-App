package com.neevarp.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalProvider
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neevarp.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BusinessCard(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BusinessCard(name: String, modifier: Modifier = Modifier) {
    Box(
        modifier=modifier.fillMaxSize().background(Color(255, 236, 85, 255)),
    )
    {
        Column(modifier=Modifier.fillMaxWidth(1f).fillMaxHeight(.95f),Arrangement.Center,Alignment.CenterHorizontally) {

            Image(
                modifier=Modifier.fillMaxWidth(.4f).fillMaxHeight(.15f).clip(RoundedCornerShape(5.dp)).background(Color(28,37,65)),
                painter = painterResource(R.drawable.android_logo),
                contentDescription = "Android Logo",
                contentScale = ContentScale.Fit
            )
            Text(
                modifier = Modifier.padding(10.dp),
                text = "Praveen G V",
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                fontSize = 32.sp,
            )

            Text(
                text = "Software Developer",
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Medium,
                fontSize = 26.sp,
            )

        }

        Column(modifier=Modifier.fillMaxWidth(1f).fillMaxHeight(.95f),Arrangement.Bottom,Alignment.Start) {
            Column(modifier=Modifier.fillMaxWidth(),Arrangement.Bottom,Alignment.CenterHorizontally) {
                Row (modifier=Modifier.fillMaxWidth(.85f), Arrangement.Absolute.SpaceBetween,Alignment.CenterVertically){
                    Image(
                        modifier=Modifier.fillMaxWidth(.1f).fillMaxHeight(.03f).clip(RoundedCornerShape(5.dp)).background(Color(28,37,65)),
                        painter = painterResource(R.drawable.email),
                        contentDescription = "Android Logo",
                        contentScale = ContentScale.Fit
                    )
                    Row(modifier=Modifier.fillMaxWidth(.95f)) {
                        Text(
                            modifier = Modifier.padding(top = 2.dp,bottom=6.dp),
                            text = "gvpraveen1812@gmail.com",
                            textAlign = TextAlign.Start,
                            fontSize = 18.sp,

                            )
                    }

                }
                Row (modifier=Modifier.fillMaxWidth(.85f), Arrangement.Absolute.SpaceBetween,Alignment.CenterVertically){
                    Image(
                        modifier=Modifier.fillMaxWidth(.1f).fillMaxHeight(.03f).clip(RoundedCornerShape(5.dp)).background(Color(28,37,65)),
                        painter = painterResource(R.drawable.phone),
                        contentDescription = "Phone Logo",
                        contentScale = ContentScale.Fit
                    )
                    Row(modifier=Modifier.fillMaxWidth(.95f)) {
                        Text(
                            modifier = Modifier.padding(top = 2.dp,bottom=6.dp),
                            text = "6382214911",
                            textAlign = TextAlign.Start,
                            fontSize = 18.sp,

                            )
                    }
                    
                }
                Row (modifier=Modifier.fillMaxWidth(.85f), Arrangement.Absolute.SpaceBetween,Alignment.CenterVertically){
                Image(
                    modifier=Modifier.fillMaxWidth(.1f).fillMaxHeight(.03f).clip(RoundedCornerShape(5.dp)).background(Color(28,37,65)),
                    painter = painterResource(R.drawable.at_email),
                    contentDescription = "Android Logo",
                    contentScale = ContentScale.Fit
                )
                    Row(modifier=Modifier.fillMaxWidth(.95f)) {
                        Text(
                            modifier = Modifier.padding(top = 2.dp,bottom=6.dp),
                            text = "praveen_g_v",
                            textAlign = TextAlign.Start,
                            fontSize = 18.sp,

                            )
                    }

            }








            }


        }
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview() {
    BusinessCardTheme {
        BusinessCard("Android")
    }
}