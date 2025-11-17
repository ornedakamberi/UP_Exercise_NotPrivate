package fr.isep.ornedakamberi.up_exercise

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    // TODO 1: Replace this with a hard-coded secret string
    private val secret = "TODO_SECRET"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textSecret = findViewById<TextView>(R.id.textSecret)
        val buttonShow = findViewById<Button>(R.id.buttonShow)

        // TODO 2: When button is clicked, display the secret in the TextView
        buttonShow.setOnClickListener {
            textSecret.text = "TODO_DISPLAY_SECRET"
        }
    }
}
