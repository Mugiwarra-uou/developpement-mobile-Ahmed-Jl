package android.bignerdranch.minishopmanager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class ProfilActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)
        
        val btnRetour = findViewById<Button>(R.id.btnRetour)
        
        btnRetour.setOnClickListener {
            finish()
        }
    }
}