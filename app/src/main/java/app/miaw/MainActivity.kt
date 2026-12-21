package app.miaw
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
private val MiawColors=darkColorScheme(primary=Color(0xFFB46CFF),onPrimary=Color(0xFF17002E),secondary=Color(0xFF45F5A1),background=Color(0xFF100B1C),surface=Color(0xFF100B1C),surfaceVariant=Color(0xFF221A35))
class MainActivity:ComponentActivity() {
 override fun onCreate(savedInstanceState:Bundle?) { super.onCreate(savedInstanceState); val storage=SecureStorage(applicationContext); setContent { MaterialTheme(colorScheme=MiawColors) { Surface { var setup by remember { mutableStateOf(!storage.hasKey()) }; if(setup) KeyScreen(storage){setup=false} else MainScreen(FakeContentRepository(),storage){setup=true} } } } }
}