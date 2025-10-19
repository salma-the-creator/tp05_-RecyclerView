package com.example.tp05

import com.google.android.filament.View

class AdapterAnimaux(
    private val animaux: MutableList<Animal>,
    private val onDetail: (Animal) -> Unit,
    private val onDelete: (Animal) -> Unit
) : RecyclerView.Adapter<AdapterAnimaux.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nom: TextView = view.findViewById(R.id.nomAnimal)
        val espece: TextView = view.findViewById(R.id.especeAnimal)
        val image: ImageView = view.findViewById(R.id.imageAnimal)
        val btnDetails: Button = view.findViewById(R.id.btnDetails)
        val btnSupprimer: Button = view.findViewById(R.id.btnSupprimer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.animal_item, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val animal = animaux[position]
        holder.nom.text = animal.nom
        holder.espece.text = animal.espece
        holder.image.setImageResource(animal.imageResId)

        holder.btnDetails.setOnClickListener { onDetail(animal) }
        holder.btnSupprimer.setOnClickListener {
            onDelete(animal)
            notifyItemRemoved(position)
        }
    }

    override fun getItemCount() = animaux.size
}

private fun AdapterAnimaux.notifyItemRemoved(position: Int) {}
