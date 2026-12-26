package com.example.lab6.senya

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.lab6.senya.fruits.FruitNavigation

//import com.example.lab6.senya.fruits.FruitNavigation

class ArsentiyFragment : Fragment() {
//    override fun onCreateView(
//        inflater: android.view.LayoutInflater,
//        container: android.view.ViewGroup?,
//        savedInstanceState: android.os.Bundle?
//    ) = ComposeView(requireContext()).apply {
//        setContent {
////            FruitNavigation(onUp = { findNavController().navigateUp() })
//        }
//    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {

            setViewCompositionStrategy(
                ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed
            )

            setContent {
                FruitNavigation()
            }
        }
    }
}
