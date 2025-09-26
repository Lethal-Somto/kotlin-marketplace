package com.example.kotlin_marketplace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.benchmark.traceprocessor.Row
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlin_marketplace.ui.theme.KotlinmarketplaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinmarketplaceTheme {
                Scaffold(modifier = Modifier
                               .fillMaxSize()
                    .background(color = Color.Black),

                    bottomBar = {
                        Box(
                            modifier = Modifier
                                .background(color = Color.White)
                                .fillMaxWidth()
                                .height(height = 75.dp)
                                .border(width = 0.dp, color = Color.Transparent, shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
                                )


                        )
                        {
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                horizontalArrangement = Arrangement.SpaceAround,
                                verticalAlignment = Alignment.CenterVertically
                            ){
                                Iconbox(Icons.Default.Home)
                                Iconbox(Icons.Default.Create)
                                Iconbox(Icons.Default.FavoriteBorder)
                                Iconbox (Icons.Default.Person)
                            }

                        }


                    }) { innerPadding ->
                         Column(modifier = Modifier .padding(paddingValues = innerPadding)) {

                         }


                }
            }
        }
    }
}

@Composable
fun Iconbox(icons: ImageVector ) {
   Box{
       Column(
           horizontalAlignment = Alignment.CenterHorizontally
       ){
           Icon(
               imageVector = icons,
               contentDescription = null,
               modifier = Modifier.size(width = 32.dp, height = 32.dp).clickable(onClick = {}),
               tint = Color.Black
           )

       }
   }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinmarketplaceTheme {

    }
}