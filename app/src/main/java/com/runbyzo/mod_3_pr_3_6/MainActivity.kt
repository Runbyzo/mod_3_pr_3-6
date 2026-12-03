package com.runbyzo.mod_3_pr_3_6

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.runbyzo.mod_3_pr_3_6.ui.theme.Mod_3_pr_36Theme


// task 3
//class MainActivity : ComponentActivity() {
//    val TAG = "MainActivity"
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContent{
//            Greeting("aaaaaaaa")
//        }
//
//        Log.d(TAG, "onCreate()")
//    }
//
//    override fun onStart() {
//        super.onStart()
//
//        Log.d(TAG, "onStart()")
//    }
//
//    override fun onResume() {
//        super.onResume()
//
//        Log.d(TAG, "onResume()")
//    }
//
//    override fun onPause() {
//        super.onPause()
//
//        Log.d(TAG, "onPause()")
//    }
//
//    override fun onStop() {
//        super.onStop()
//
//        Log.d(TAG, "onStop()")
//    }
//
//    override fun onDestroy() {
//        super.onDestroy()
//
//        Log.d(TAG, "onDestroy()")
//    }
//}
//
//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    Mod_3_pr_36Theme {
//        Greeting("Android")
//    }
//}

// task 4
//class MainActivity : ComponentActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        setContent {
//            MaterialTheme {
//                CounterScreen()
//            }
//        }
//    }
//}
//
//@Composable
//fun CounterScreen(
//    viewModel: CounterViewModel = viewModel()
//) {
//    val counter by viewModel.counter.collectAsStateWithLifecycle()
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(16.dp),
//        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
//    ) {
//
//        Text(
//            text = "Счетчик: $counter",
//            style = MaterialTheme.typography.headlineMedium
//        )
//
//        Spacer(modifier = Modifier.height(24.dp))
//
//        Button(
//            onClick = {
//                viewModel.incrementCounter()
//            }
//        ) {
//            Text(text = "Увеличить")
//        }
//    }
//}

// tsk 5
//class MainActivity : ComponentActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        setContent {
//            MaterialTheme {
//                Navigation()
//            }
//        }
//    }
//}

// tsk 6

class MainActivity : ComponentActivity() {

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val windowSize = calculateWindowSizeClass(
                this@MainActivity
            )

            MaterialTheme {
                AdaptiveApp(
                    windowSize = windowSize.widthSizeClass
                )
            }
        }
    }
}