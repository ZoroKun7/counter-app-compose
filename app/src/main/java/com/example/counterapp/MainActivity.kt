package com.example.counterapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CounterApp()
        }
    }
}

@Composable
fun CounterApp(){

    // State: stores the current counter value
    var count by remember {
        mutableIntStateOf(0)
    }

    // Screen Background Container
    Surface(
        modifier = Modifier.fillMaxSize()
    ) {

        // Main Screen Layout
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            // App Title
            Text(
                text = "Counter App",
                fontWeight = FontWeight.Bold,
                fontSize = 38.sp,
            )

            Spacer(modifier = Modifier.padding(8.dp))

            // Main Counter Card
            Card(
                modifier = Modifier.width(300.dp).height(450.dp),
            ) {
                Column {

                    // Counter Display Area
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxWidth()
                            .height(340.dp)
                            .clip(RoundedCornerShape(30.dp))
                            .padding(8.dp)
                            .background(Color.White)
                    ){
                        // Current Counter Value
                        Text(
                            text = "$count",
                            fontSize = 56.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }


                    // Action Buttons Section
                    Row(
                        modifier = Modifier.fillMaxWidth().height(90.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        // Decrease Counter Button
                        DecrementButton(
                            onDecrement = {
                                count--
                            }
                        )

                        Spacer(modifier = Modifier.padding(20.dp))

                        // Increase Counter Button
                        IncrementButton(
                            onIncrement = {
                                count++
                            }
                        )
                    }
                }
            }
        }
    }
}



// Reusable Increment Button
@Composable
fun IncrementButton(
    onIncrement: () -> Unit
){
    Button(
        onClick = onIncrement
    ) {
        Text(
            text = "+",
            fontSize = 30.sp,

            )
    }
}



// Reusable Decrement Button
@Composable
fun DecrementButton(
    onDecrement: () -> Unit
){
    Button(
        onClick = onDecrement
    ) {
        Text(
            text = "-",
            fontSize = 30.sp,

            )
    }
}