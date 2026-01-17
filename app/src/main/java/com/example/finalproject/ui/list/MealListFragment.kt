package com.example.finalproject.ui.list

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.finalproject.R
import com.example.finalproject.data.MealApiClient
import com.example.finalproject.databinding.FragmentMealListBinding
import com.example.finalproject.ui.detail.MealDetailFragment
import kotlinx.coroutines.launch

class MealListFragment : Fragment() {

    private var _binding: FragmentMealListBinding? = null
    private val binding get() = _binding!!

    private var currentQuery = DEFAULT_QUERY

    private val adapter = MealAdapter { meal ->
        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, MealDetailFragment.newInstance(meal))
            .addToBackStack(null)
            .commit()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMealListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.mealList.layoutManager = LinearLayoutManager(requireContext())
        binding.mealList.adapter = adapter
        binding.searchButton.setOnClickListener { submitSearch() }
        binding.searchInput.setOnEditorActionListener { _, _, _ ->
            submitSearch()
            true
        }
        fetchMeals(currentQuery)
    }

    private fun submitSearch() {
        val query = binding.searchInput.text?.toString()?.trim().orEmpty()
        currentQuery = if (query.isEmpty()) DEFAULT_QUERY else query
        fetchMeals(currentQuery)
    }

    private fun fetchMeals(query: String) {
        binding.loadingIndicator.isVisible = true
        binding.emptyText.isVisible = false

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val response = MealApiClient.api.searchMeals(query)
                val meals = response.meals.orEmpty()
                adapter.submitList(meals)
                binding.emptyText.text = getString(R.string.meal_list_empty)
                binding.emptyText.isVisible = meals.isEmpty()
            } catch (exception: Exception) {
                binding.emptyText.text = getString(R.string.meal_error_message)
                binding.emptyText.isVisible = true
            } finally {
                binding.loadingIndicator.isVisible = false
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val DEFAULT_QUERY = "chicken"
    }
}
