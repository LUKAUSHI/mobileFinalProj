package com.example.finalproject.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.example.finalproject.R
import com.example.finalproject.data.Meal
import com.example.finalproject.databinding.FragmentMealDetailBinding

class MealDetailFragment : Fragment() {

    private var _binding: FragmentMealDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMealDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val meal = arguments?.getParcelable<Meal>(ARG_MEAL)

        if (meal == null) {
            binding.detailToolbar.title = getString(R.string.meal_error_message)
            binding.detailToolbar.setNavigationOnClickListener {
                parentFragmentManager.popBackStack()
            }
            binding.detailTitle.text = getString(R.string.meal_error_message)
            binding.detailMeta.text = ""
            binding.detailInstructions.text = ""
            return
        }

        binding.detailToolbar.title = meal.strMeal
        binding.detailToolbar.setNavigationOnClickListener {
            parentFragmentManager.popBackStack()
        }

        binding.detailTitle.text = meal.strMeal
        binding.detailMeta.text = listOfNotNull(meal.strCategory, meal.strArea).joinToString(" • ")
        binding.detailInstructions.text =
            meal.strInstructions?.takeIf { it.isNotBlank() }
                ?: getString(R.string.meal_instructions_fallback)

        Glide.with(binding.detailImage.context)
            .load(meal.strMealThumb)
            .centerCrop()
            .into(binding.detailImage)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_MEAL = "arg_meal"

        fun newInstance(meal: Meal): MealDetailFragment {
            return MealDetailFragment().apply {
                arguments = bundleOf(ARG_MEAL to meal)
            }
        }
    }
}
