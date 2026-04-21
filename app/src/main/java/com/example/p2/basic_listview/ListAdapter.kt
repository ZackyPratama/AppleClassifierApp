package com.example.p2.basic_listview

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.ListView
import android.widget.TextView
import com.example.p2.R

class ListAdapter(
    context: Context,
    private val menulist:List<ListModel>
) : ArrayAdapter<ListModel>(context, 0, menulist){

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.list_item,parent, false)

        val menuItem = getItem(position)
        val imageView : ImageView = view.findViewById(R.id.imageViewitem)
        val textName : TextView = view.findViewById(R.id.textname)
        val textDesc : TextView = view.findViewById(R.id.textdesc)

        menuItem?.let {
            imageView.setImageResource(it.ImageResId)
            textName.text = it.name
            textDesc.text = it.desc
    }

        return view
    }
}