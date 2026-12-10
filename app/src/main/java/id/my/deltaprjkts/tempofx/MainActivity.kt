package id.my.deltapjkts.tempofx

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tempofx.ui.TempoFXApp
import com.tempofx.ui.theme.TempoFXTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TempoFXTheme {
                TempoFXApp()
            }
        }
    }
}
