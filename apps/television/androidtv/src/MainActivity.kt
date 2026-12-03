package nl.entreco.elchrono.tv

import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import nl.entreco.elchrono.App

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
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
