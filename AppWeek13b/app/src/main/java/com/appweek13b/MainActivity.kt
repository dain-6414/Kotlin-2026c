package com.appweek13b

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.appweek13b.ui.theme.AppWeek13bTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

//        //val itemCount = 20000
        setContent {
            LazyColumn(
                modifier = Modifier
                    .background(color = Color.Red)
                    .fillMaxWidth()
            ) {
                //items(itemCount){ index ->
                items(90){ index ->
                    //Log.d("ScrollTest", "Column 아이템 생성: ${index + 1}")
                    Text(text = "코틀린 ${index + 1}")
                }
            }

//            val scrollState = rememberScrollState()
//
//            Column(
//                modifier = Modifier
//                    .background(color = Color.Blue)
//                    .fillMaxWidth()
//                    .verticalScroll(scrollState)
//            ){
//                //for(i in 1..20000){
//                for(i in 1..90){
//                    //Log.d("ScrollTest", "Column 아이템 생성: $i")
//                    Text("코틀린 $i")
//                }
//            }
        }
    }
}