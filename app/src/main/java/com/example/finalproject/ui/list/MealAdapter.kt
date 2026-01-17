package com.example.finalproject.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.finalproject.data.Meal
import com.example.finalproject.databinding.ItemMealBinding

class MealAdapter(
    private val onClick: (Meal) -> Unit
) : ListAdapter<Meal, MealAdapter.MealViewHolder>(mealDiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MealViewHolder {
        val binding = ItemMealBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MealViewHolder(binding, onClick)
    }

    override fun onBindViewHolder(holder: MealViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class MealViewHolder(
        private val binding: ItemMealBinding,
        private val onClick: (Meal) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(meal: Meal) {
            binding.mealName.text = meal.strMeal
            binding.mealMeta.text = listOfNotNull(meal.strCategory, meal.strArea).joinToString(" • ")
            Glide.with(binding.mealImage.context)
                .load(meal.strMealThumb)
                .centerCrop()
                .into(binding.mealImage)

            binding.root.setOnClickListener { onClick(meal) }
        }
    }

    companion object {
        private val mealDiffCallback = object : DiffUtil.ItemCallback<Meal>() {
            override fun areItemsTheSame(oldItem: Meal, newItem: Meal): Boolean {
                return oldItem.idMeal == newItem.idMeal
            }

            override fun areContentsTheSame(oldItem: Meal, newItem: Meal): Boolean {
                return oldItem == newItem
            }
        }
    }
}
