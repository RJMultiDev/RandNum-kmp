package rj.randnum

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TimePicker
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.random.Random
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import randnum.composeapp.generated.resources.Res
import java.time.LocalTime

@Composable
fun App(){
    TimeClock()
}

@Composable
@Preview
fun TimeClock() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        var text by remember { mutableStateOf(LocalTime.now().toString().split(".")[0]) }
        LaunchedEffect(true) {
            flow {
                while(true) {
                    delay(10)
                    emit(LocalTime.now())
                }
            }.collect { text = it.toString().split(".")[0] }
        }

        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("Platform: ${platform.name}", fontSize = 3.sp, modifier = Modifier.align(Alignment.Start))
            AnimatedVisibility(true) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    //Image(painterResource(Res.drawable.compose_multiplatform), null)
                    BasicText(text, autoSize = TextAutoSize.StepBased(maxFontSize = 300.sp), style = TextStyle(fontSize = 100.sp))
                }
            }
        }
    }
}

@Composable
fun Dial(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    
    Column {
        
    }
}