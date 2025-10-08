package com.example.blogpost.feature.home.adapter

import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.blogpost.data.local.dao.PostDao
import com.example.blogpost.feature.home.adapter.ListPostAdapter.ListViewHolder

class ListPostAdapter(private val listPost: List<PostDao>) : RecyclerView.Adapter<ListViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ListViewHolder {
        TODO("Not yet implemented")
    }

    override fun onBindViewHolder(
        holder: ListViewHolder,
        position: Int
    ) {
        TODO("Not yet implemented")
        val (title, writer, date, description, image) = listPost[position]

    }

    override fun getItemCount(): Int {
        TODO("Not yet implemented")
    }

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    }

}