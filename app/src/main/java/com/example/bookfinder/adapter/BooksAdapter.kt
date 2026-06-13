package com.example.bookfinder.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.bookfinder.R
import com.example.bookfinder.data.model.BookItem

class BooksAdapter : RecyclerView.Adapter<BooksAdapter.BookViewHolder>() {

    private var books: List<BookItem> = emptyList()

    fun submitList(list: List<BookItem>) {
        books = list
        notifyDataSetChanged()
    }

    class BookViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvTitle)
        val authors: TextView = view.findViewById(R.id.tvAuthor)
        val date: TextView = view.findViewById(R.id.tvDate)
        val cover: ImageView = view.findViewById(R.id.imgCover)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)

        return BookViewHolder(view)
    }

    override fun getItemCount(): Int = books.size

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {

        val book = books[position]

        holder.title.text = book.volumeInfo.title ?: "Sin título"
        holder.authors.text = book.volumeInfo.authors?.joinToString(", ") ?: "Autor desconocido"
        holder.date.text = book.volumeInfo.publishedDate ?: ""

        val imageUrl = book.volumeInfo.imageLinks?.thumbnail
            ?.replace("http://", "https://")

        Glide.with(holder.itemView.context)
            .load(imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_report_image)
            .into(holder.cover)
    }
}