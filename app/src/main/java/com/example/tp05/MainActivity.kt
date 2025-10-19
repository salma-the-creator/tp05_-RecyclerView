package com.example.tp05

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager

private var RecyclerView.layoutManager: LinearLayoutManager

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AdapterAnimaux
    private val animaux = mutableListOf(
        Animal("Chat", "Mammifère", R.drawable.chat),
        Animal("Aigle", "Oiseau", R.drawable.aigle),
        Animal("Crocodile", "Reptile", R.drawable.crocodile)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = AdapterAnimaux(
            animaux,
            onDetail = { animal ->
                Toast.makeText(this, "${animal.nom} est un ${animal.espece}", Toast.LENGTH_SHORT).show()
            },
            onDelete = { animal ->
                animaux.remove(animal)
            }
        )

        recyclerView.adapter = adapter
    }
}

private fun Toast.Companion.makeText(
    activity: MainActivity,
    string: String,
    lengthShort: Any
) {
}
