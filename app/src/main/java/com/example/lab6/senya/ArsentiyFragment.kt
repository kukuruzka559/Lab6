package com.example.lab6.senya

import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
//import com.example.lab6.senya.fruits.FruitNavigation

class ArsentiyFragment : Fragment() {
    override fun onCreateView(
        inflater: android.view.LayoutInflater,
        container: android.view.ViewGroup?,
        savedInstanceState: android.os.Bundle?
    ) = ComposeView(requireContext()).apply {
        setContent {
//            FruitNavigation(onUp = { findNavController().navigateUp() })
        }
    }
}
