package com.example.p2.basic_api.ui.adapter.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.p2.databinding.HomeNewItemHorizontalBinding
import com.example.p2.main.home.HomeNewsHorizontalModel
import com.squareup.picasso.Picasso

class HomeNewsHorizontalAdapter (
    private var mList: List<HomeNewsHorizontalModel>
) : RecyclerView.Adapter<HomeNewsHorizontalAdapter.ViewHolder>(){

    //retrofit
    fun updateData(newItems: List<HomeNewsHorizontalModel>){
        mList = newItems
        notifyDataSetChanged()
    }

    class ViewHolder(val binding: HomeNewItemHorizontalBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = HomeNewItemHorizontalBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position:Int){
        val item = mList[position]

        Picasso.get().load(item.imageUrl).into(holder.binding.NewsHoriImage)

        holder.binding.NewsHoriTitle.text = item.menuName

        println("Loading item pada position = $position")
    }


//    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HomeNewsHorizontalAdapter.ViewHolder {
//        val view= LayoutInflater.from(parent.context).inflate(R.layout.home_new_item_horizontal,parent,false)
//        return ViewHolder(view)
//    }
//
//    override fun onBindViewHolder(holder: HomeNewsHorizontalAdapter.ViewHolder, position:Int){
//        val item = mList[position]
//
//        Picasso.get().load(item.imageUrl).into(holder.NewsHoriImage)
//
//        holder.newsHoriTitle.text = item.menuName
//
//        println("Loading item pada position = $position")
//    }

    override fun getItemCount(): Int {
        return mList.size
    }
//    class ViewHolder(ItemView: View) :RecyclerView.ViewHolder(ItemView){
//        val NewsHoriImage: ImageView =  itemView.findViewById(R.id.NewsHoriImage)
//        val newsHoriTitle: TextView = itemView.findViewById(R.id.NewsHoriTitle)
//    }
}