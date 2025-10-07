package android.bignerdranch.minishopmanager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Button
import android.widget.Toast
import android.bignerdranch.minishopmanager.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val btnSuivant = findViewById<Button>(R.id.btnSuivant)
// Affiche un Toast et lance ProfilActivity
        btnSuivant.setOnClickListener {
            Toast.makeText(this, "Bouton cliqué !",
                Toast.LENGTH_SHORT).show()
            val intent = Intent(this, ProfilActivity::class.java)
            startActivity(intent)
        }
    }
}