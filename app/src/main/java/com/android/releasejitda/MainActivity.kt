package com.android.releasejitda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.android.releasejitda.ui.theme.ReleasejitdaTheme

private val Ink = Color(0xFF37334A)
private val Muted = Color(0xFF777187)
private val DeepLavender = Color(0xFF9782BD)
private val Paper = Color(0xFFFFFCF7)
private val WarmWhite = Color(0xFFFFFAF5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReleasejitdaTheme(dynamicColor = false) {
                ReleaseJitdaApp()
            }
        }
    }
}

@Composable
private fun ReleaseJitdaApp() {
    val viewModel: ReleaseJitdaViewModel = viewModel()
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Surface(modifier = Modifier.fillMaxSize(), color = WarmWhite) {
        when (state.screen) {
            ReleaseJitdaScreen.Home -> HomeScreen(onStart = viewModel::startWriting)
            ReleaseJitdaScreen.Write -> WriteScreen(
                value = state.entry,
                onValueChange = viewModel::updateEntry,
                onBack = viewModel::returnHome,
                onDiscard = viewModel::discardEntry,
                canDiscard = state.canDiscard
            )
            ReleaseJitdaScreen.Done -> DoneScreen(onAgain = viewModel::startAgain)
        }
    }
}

@Composable
private fun HomeScreen(onStart: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(
            androidx.compose.ui.graphics.Brush.verticalGradient(listOf(Color(0xFFF9F5FC), Color(0xFFEAE2F2)))
        ).statusBarsPadding().navigationBarsPadding().padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(Modifier.fillMaxWidth().padding(top = 16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("◉", color = Muted, fontSize = 22.sp)
            Text("비우짓다", color = Muted, fontSize = 14.sp, letterSpacing = 2.sp)
            Text("☰", color = Muted, fontSize = 20.sp)
        }
        Spacer(Modifier.weight(0.6f))
        Text("🍃", fontSize = 31.sp)
        Spacer(Modifier.height(8.dp))
        Text("비우짓다.", color = Ink, fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text("지금 마음속 무거운 것들을\n가볍게 비워보세요.", color = Ink, fontSize = 17.sp, lineHeight = 26.sp, textAlign = TextAlign.Center)
        Spacer(Modifier.height(35.dp))
        Box(Modifier.fillMaxWidth().height(300.dp), contentAlignment = Alignment.Center) {
            Canvas(Modifier.fillMaxSize()) {
                drawOval(Color(0x337C699D), topLeft = Offset(size.width * .18f, size.height * .77f), size = Size(size.width * .64f, size.height * .10f))
            }
            TrashCan(Modifier.size(width = 190.dp, height = 225.dp))
            CrumpledPaper(Modifier.align(Alignment.BottomStart).offset(x = 18.dp, y = (-12).dp).size(56.dp))
            CrumpledPaper(Modifier.align(Alignment.BottomEnd).offset(x = (-12).dp, y = (-4).dp).size(58.dp))
            CrumpledPaper(Modifier.align(Alignment.BottomCenter).offset(y = 38.dp).size(48.dp))
        }
        Spacer(Modifier.height(38.dp))
        Text("마음에 걸리는 일이 있나요?", color = Ink, fontSize = 16.sp, fontWeight = FontWeight.Medium)
        Spacer(Modifier.height(14.dp))
        PrimaryButton(text = "구겨진 종이로 시작하기", onClick = onStart)
        Spacer(Modifier.height(12.dp))
        Text("작성한 내용은 저장되지 않아요", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.weight(0.55f))
    }
}

@Composable
private fun WriteScreen(
    value: String,
    onValueChange: (String) -> Unit,
    onBack: () -> Unit,
    onDiscard: () -> Unit,
    canDiscard: Boolean
) {
    Column(
        Modifier.fillMaxSize()
            .background(Color(0xFFF3EDF7))
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .padding(horizontal = 20.dp)
    ) {
        Row(Modifier.fillMaxWidth().height(62.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("‹", Modifier.clickable(onClick = onBack).padding(horizontal = 8.dp), color = Ink, fontSize = 36.sp)
            Spacer(Modifier.weight(1f))
            Text("잠시 적어두기", color = Muted, fontSize = 14.sp)
            Spacer(Modifier.weight(1f))
            Text("", Modifier.width(28.dp))
        }
        Surface(
            modifier = Modifier.fillMaxWidth().weight(1f).padding(vertical = 12.dp),
            shape = RoundedCornerShape(22.dp), color = Paper, shadowElevation = 5.dp
        ) {
            Column(Modifier.fillMaxSize().padding(horizontal = 27.dp, vertical = 30.dp)) {
                Text("지금 버리고 싶은\n생각이나 감정을 적어보세요.", color = Ink, fontSize = 18.sp, lineHeight = 27.sp)
                Spacer(Modifier.height(22.dp))
                BasicTextField(
                    value = value, onValueChange = onValueChange,
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    textStyle = TextStyle(color = Ink, fontSize = 17.sp, lineHeight = 27.sp),
                    decorationBox = { inner ->
                        Box {
                            if (value.isEmpty()) Text("여기에 편하게 적어보세요…", color = Color(0xFFB7B0BE), fontSize = 16.sp)
                            inner()
                        }
                    }
                )
            }
        }
        Text("이 내용은 기기에 저장되지 않으며, 버리면 사라져요.", Modifier.fillMaxWidth().padding(vertical = 12.dp), color = Muted, fontSize = 12.sp, textAlign = TextAlign.Center)
        PrimaryButton(text = "♜  쓰레기 버리기", onClick = onDiscard, enabled = canDiscard)
        Spacer(Modifier.height(12.dp))
    }
}

@Composable
private fun DoneScreen(onAgain: () -> Unit) {
    Column(
        Modifier.fillMaxSize().background(androidx.compose.ui.graphics.Brush.verticalGradient(listOf(Color(0xFFB8A8D0), Color(0xFF9282AD)))).statusBarsPadding().navigationBarsPadding().padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(Modifier.fillMaxWidth().padding(top = 20.dp), horizontalArrangement = Arrangement.End) {
            Text("×", Modifier.clickable(onClick = onAgain).padding(8.dp), color = Color.White, fontSize = 34.sp)
        }
        Spacer(Modifier.weight(1f))
        CrumpledPaper(Modifier.size(50.dp))
        Spacer(Modifier.height(12.dp))
        TrashCan(Modifier.size(width = 170.dp, height = 178.dp))
        Spacer(Modifier.height(35.dp))
        Text("잘 버렸어요!", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(9.dp))
        Text("조금 더 가벼워졌을 거예요.  ☺", color = Color(0xFFF9F6FC), fontSize = 15.sp)
        Spacer(Modifier.height(34.dp))
        Surface(Modifier.fillMaxWidth().height(58.dp).clickable(onClick = onAgain), shape = CircleShape, color = Paper, shadowElevation = 3.dp) {
            Box(contentAlignment = Alignment.Center) { Text("또 비우기", color = Ink, fontSize = 16.sp, fontWeight = FontWeight.SemiBold) }
        }
        Spacer(Modifier.weight(1f))
    }
}

@Composable
private fun PrimaryButton(text: String, onClick: () -> Unit, enabled: Boolean = true) {
    Surface(
        modifier = Modifier.fillMaxWidth().height(58.dp).clip(CircleShape).clickable(enabled = enabled, onClick = onClick),
        shape = CircleShape, color = if (enabled) DeepLavender else Color(0xFFC8C0D2), shadowElevation = 3.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(text, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun TrashCan(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width; val h = size.height
        // Soft shadow
        drawOval(Color(0x227D6E96), Offset(w * .12f, h * .86f), Size(w * .76f, h * .09f))
        // Lid tilted slightly upward
        val lid = Path().apply {
            moveTo(w * .19f, h * .40f); quadraticTo(w * .48f, h * .25f, w * .84f, h * .34f)
            lineTo(w * .79f, h * .42f); quadraticTo(w * .48f, h * .49f, w * .16f, h * .47f); close()
        }
        drawPath(lid, Color(0xFFFDFBFF))
        val body = Path().apply {
            moveTo(w * .18f, h * .45f); lineTo(w * .82f, h * .45f); lineTo(w * .75f, h * .88f)
            quadraticTo(w * .50f, h * .95f, w * .25f, h * .88f); close()
        }
        drawPath(body, Color(0xFFFFFCFF))
        drawPath(body, Color(0x22FFFFFF), style = Stroke(width = w * .018f))
        for (x in listOf(.38f, .50f, .62f)) {
            drawLine(Color(0xFFD8CDE4), Offset(w * x, h * .57f), Offset(w * (x - .015f), h * .80f), strokeWidth = w * .045f)
        }
        // lid rim
        drawLine(Color(0xFFEEE8F3), Offset(w * .17f, h * .46f), Offset(w * .81f, h * .42f), strokeWidth = w * .035f)
    }
}

@Composable
private fun CrumpledPaper(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val w = size.width; val h = size.height
        val paper = Path().apply {
            moveTo(w * .50f, h * .02f); lineTo(w * .68f, h * .19f); lineTo(w * .96f, h * .28f)
            lineTo(w * .82f, h * .53f); lineTo(w * .92f, h * .76f); lineTo(w * .62f, h * .96f)
            lineTo(w * .39f, h * .84f); lineTo(w * .11f, h * .91f); lineTo(w * .04f, h * .61f)
            lineTo(w * .17f, h * .39f); lineTo(w * .09f, h * .15f); close()
        }
        drawCircle(Color(0x227D6E96), radius = w * .45f, center = Offset(w * .52f, h * .89f))
        drawPath(paper, Color(0xFFFFFCF7))
        val crease1 = Path().apply { moveTo(w * .17f, h * .39f); lineTo(w * .52f, h * .49f); lineTo(w * .82f, h * .53f) }
        val crease2 = Path().apply { moveTo(w * .39f, h * .84f); lineTo(w * .52f, h * .49f); lineTo(w * .62f, h * .96f) }
        drawPath(crease1, Color(0x22A89DB0), style = Stroke(width = w * .018f))
        drawPath(crease2, Color(0x18A89DB0), style = Stroke(width = w * .018f))
    }
}
