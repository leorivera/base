package com.lcermeno.reddit.baseproject.viewmodel

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.lcermeno.reddit.baseproject.R
import com.lcermeno.reddit.baseproject.model.models.Character

class CharacterAdapter(
    private val onItemClicked: (Character) -> Unit
) : ListAdapter<Character, CharacterViewHolder>(CharacterDiffCallback()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CharacterViewHolder {
        // Inflamos el layout XML directamente.
        val view = LayoutInflater.from(parent.context).inflate(
            R.layout.item_character, // Reemplaza R.layout.item_character con el nombre de tu archivo XML
            parent,
            false
        )
        // Pasamos la vista inflada al ViewHolder
        return CharacterViewHolder(view)
    }

    override fun onBindViewHolder(holder: CharacterViewHolder, position: Int) {
        holder.bind(getItem(position), onItemClicked)
    }


}

class CharacterViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    // Referencias a las vistas del XML (usando findViewById)
    private val avatarImageView: ImageView = itemView.findViewById(R.id.imageViewAvatar)
    private val nameTextView: TextView = itemView.findViewById(R.id.textViewName)


    fun bind(character: Character, onItemClicked: (Character) -> Unit) {
        // Enlaza el texto
        nameTextView.text = character.name


        // Enlaza la imagen (Aquí iría tu lógica de Glide/Coil)
        Glide.with(avatarImageView.context).load(character.image).into(avatarImageView)

        // Lógica de clic
        itemView.setOnClickListener {
            onItemClicked(character)
        }
    }
}

class CharacterDiffCallback : DiffUtil.ItemCallback<Character>() {
    override fun areItemsTheSame(oldItem: Character, newItem: Character): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: Character, newItem: Character): Boolean {
        return oldItem == newItem
    }
}


