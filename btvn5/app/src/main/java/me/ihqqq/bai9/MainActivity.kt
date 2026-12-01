    package me.ihqqq.bai9

    import android.os.Bundle
    import androidx.activity.ComponentActivity
    import androidx.activity.compose.setContent
    import androidx.activity.enableEdgeToEdge
    import androidx.compose.foundation.Image
    import androidx.compose.foundation.background
    import androidx.compose.foundation.layout.Arrangement
    import androidx.compose.foundation.layout.Box
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.ColumnScope
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.fillMaxWidth
    import androidx.compose.foundation.layout.padding
    import androidx.compose.foundation.layout.size
    import androidx.compose.foundation.shape.RoundedCornerShape
    import androidx.compose.material3.Button
    import androidx.compose.material3.ButtonDefaults
    import androidx.compose.material3.Scaffold
    import androidx.compose.material3.Text
    import androidx.compose.runtime.Composable
    import androidx.compose.runtime.getValue
    import androidx.compose.runtime.mutableStateOf
    import androidx.compose.runtime.remember
    import androidx.compose.runtime.setValue
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.draw.clip
    import androidx.compose.ui.graphics.Color
    import androidx.compose.ui.graphics.painter.Painter
    import androidx.compose.ui.res.painterResource
    import androidx.compose.ui.text.font.FontStyle
    import androidx.compose.ui.text.font.FontWeight
    import androidx.compose.ui.text.style.TextAlign
    import androidx.compose.ui.tooling.preview.Preview
    import androidx.compose.ui.unit.dp
    import me.ihqqq.bai9.ui.theme.Bai9Theme

    class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()
            setContent {
                Bai9Theme {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        HomeScreen(modifier = Modifier.padding(innerPadding))

                    }
                }
            }
        }
    }

    @Composable
    fun Greeting(name: String) {
        Text(
            text = "Hello $name!",
        )
    }

    @Composable
    fun App() {
        var text by remember() {
            mutableStateOf("Hello")
        }
        Column(
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxSize().padding(24.dp)
        ) {
            Image(painter = painterResource(id = R.drawable.image1), contentDescription = null,
            )

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Jetpack Compose",
                    fontWeight = FontWeight.SemiBold,)

                Text(text = "Jetpack Compose is a modern UI toolkit for building native Android applications using a declarative programming approach.",
                    textAlign = TextAlign.Center)
            }

            Button(
                colors = ButtonDefaults.buttonColors(Color.Blue),

                onClick = {
                    text = "Im Tran Van Phi"

            }) {
                Text(text = "I'm ready", color = Color.White, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)

            }
        }

    }


    @Composable
    fun HomeScreen(modifier: Modifier) {
        Column(modifier = modifier) {
            App()
        }
    }


    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        Bai9Theme {
            Greeting("Android")
        }
    }