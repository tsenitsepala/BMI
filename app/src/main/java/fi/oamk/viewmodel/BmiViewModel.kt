package fi.oamk.viewmodel
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    var height by mutableStateOf("")
    var weight by mutableStateOf("")

    val bmi: Double
        get() {
            val h = height.toDoubleOrNull() ?: 0.0
            val w = weight.toDoubleOrNull() ?: 0.0

            if (h > 0 && w > 0) {
                return w / (h * h)
            }

            return 0.0
        }
}