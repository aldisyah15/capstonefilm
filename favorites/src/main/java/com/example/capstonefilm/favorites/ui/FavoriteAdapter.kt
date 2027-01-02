package com.example.capstonefilm.favorites.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.capstonefilm.core.domain.model.Movie
import com.example.capstonefilm.favorites.databinding.ItemFavoriteBinding

class FavoriteAdapter(
    private val onRemoveClick: (Movie) -> Unit,
    private val onItemClick: (Movie) -> Unit = {}
) :
    RecyclerView.Adapter<FavoriteAdapter.FavoriteViewHolder>() {

    private var movies = listOf<Movie>()

    fun submitList(list: List<Movie>) {
        movies = list
        notifyDataSetChanged()
    }

    inner class FavoriteViewHolder(private val binding: ItemFavoriteBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(movie: Movie) {
            binding.tvTitle.text = movie.title
            binding.tvRating.text = movie.rating.toString()
            Glide.with(binding.root.context)
                .load("https://image.tmdb.org/t/p/w500${movie.posterPath}")
                .into(binding.ivPoster)
            binding.btnRemove.setOnClickListener { onRemoveClick(movie) }
            // Klik item (di luar tombol Hapus) membuka halaman detail.
            binding.root.setOnClickListener { onItemClick(movie) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteViewHolder {
        val binding = ItemFavoriteBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return FavoriteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FavoriteViewHolder, position: Int) {
        holder.bind(movies[position])
    }

    override fun getItemCount(): Int = movies.size
}
