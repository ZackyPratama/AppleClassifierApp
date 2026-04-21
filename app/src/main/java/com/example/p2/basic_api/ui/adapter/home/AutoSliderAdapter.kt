package com.example.p2.basic_api.ui.adapter.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.p2.databinding.SlideItemBinding
import com.squareup.picasso.Picasso
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class AutoSliderAdapter (
    private val imageUrls: List<String>, // List of image URLs instead of resource IDs
    private val viewPager: ViewPager2
) : RecyclerView.Adapter<AutoSliderAdapter.ViewHolder>() {
    private var currentPosition = 0

    init {
        startAutoSlide()
    }

    class ViewHolder(val binding: SlideItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = SlideItemBinding.inflate(LayoutInflater.from(parent.context),parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
       // Load the image from the URL using Picasso
       Picasso.get().load(imageUrls[position]).into(holder.binding.slideImage)
   }

//    class SliderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
//        val imageView: ImageView = itemView.findViewById(R.id.slideImage)
//    }
//
//    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SliderViewHolder {
//        val view = LayoutInflater.from(parent.context).inflate(R.layout.slide_item, parent, false)
//        return SliderViewHolder(view)
//    }
//
//    override fun onBindViewHolder(holder: SliderViewHolder, position: Int) {
//        // Load the image from the URL using Picasso
//        Picasso.get().load(imageUrls[position]).into(holder.imageView)
//    }

    override fun getItemCount(): Int {
        return imageUrls.size
    }

    private fun startAutoSlide() {
        CoroutineScope(Dispatchers.Main).launch {
            while (true) {
                delay(3000)  // 3 seconds
                currentPosition = (currentPosition + 1) % itemCount
                viewPager.setCurrentItem(currentPosition, true)
            }
        }
    }
}
