package com.example.mybusinesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mybusinesscard.ui.theme.MyBusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyBusinessCardTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BussinessCardApp(modifier = Modifier)



                }
            }
        }
    }
}


@Composable
fun BussinessCardApp(modifier: Modifier = Modifier){
    Column(modifier.fillMaxSize()
        .padding(bottom = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically

            ) {
            ProfileHeader()
        }
        ContactInformation()
    }

}

@Composable
fun ProfileHeader(modifier: Modifier = Modifier){
    Column(modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
       val androidLogo =  painterResource(R.drawable.android_logo)
        Image(
            painter =androidLogo,
            contentDescription = null,
            modifier = Modifier.padding(8.dp)


        )

        Text(
            text = "Aditya Kumar Singh",
            fontSize = 35.sp,


        )
        Spacer(modifier = Modifier.height(7.dp))

        Text(
            text = " Android Developer",
            fontSize = 25.sp
        )


    }

}

@Composable
fun ContactInformation(modifier:Modifier = Modifier){
    Column(modifier = modifier.padding(8.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ContactRow(
            Icon = Icons.Rounded.Phone,
            text = "+91 9520474331"
        )
        ContactRow(
            Icon =Icons.Rounded.AccountCircle,
            text = "@AdityaKumarSingh"
        )
        ContactRow(
            Icon =Icons.Rounded.Email,
            text = "adityaksingh.it@gmail.com"
        )





    }
}

@Composable
fun ContactRow(Icon: ImageVector, text:String, modifier: Modifier = Modifier) {
    Row(modifier.padding(8.dp)) {
        Icon(
            imageVector = Icon,
            contentDescription = null

        )
        Spacer(Modifier.width(20.dp))
        Text(
            text = text,
            fontSize = 20.sp
        )

    }
}





