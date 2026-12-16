package fi.oamk.viewmodel
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            BmiScreen()
        }
    }
}
@Composable
fun BmiScreen(bmiViewModel: BmiViewModel = viewModel()) {

    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            text = "Bmi calculator",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 30.dp),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = bmiViewModel.height,
            onValueChange = {
                bmiViewModel.height = it
            },
            label = { Text("Height") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = bmiViewModel.weight,
            onValueChange = {
                bmiViewModel.weight = it
            },
            label = { Text("Weight") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Your bmi is %.1f".format(bmiViewModel.bmi)
        )
    }}