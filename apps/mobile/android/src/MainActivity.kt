package nl.entreco.elchrono

import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.ComposeUiFlags
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalComposeUiApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        ComposeUiFlags.isMediaQueryIntegrationEnabled = true
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            App(
                onBackgroundChanged = { color ->
                    window.setBackgroundDrawable(ColorDrawable(color.toInt()))
                },
            )
        }
    }

}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}
