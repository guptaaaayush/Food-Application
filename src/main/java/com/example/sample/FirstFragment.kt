package com.example.sample

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class FirstFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_first, container, false)

        // Button 4 - Chest
        view.findViewById<Button>(R.id.button4).setOnClickListener {
            startActivity(Intent(requireContext(), chest::class.java))
        }

        // Button 5 - Back and Core
        view.findViewById<Button>(R.id.button5).setOnClickListener {
            startActivity(Intent(requireContext(), Backandcore::class.java))
        }

        // Button 6 - Shoulders and Traps
        view.findViewById<Button>(R.id.button6).setOnClickListener {
            startActivity(Intent(requireContext(), Shouldersandtraps::class.java))
        }

        // Button 7 - Legs
        view.findViewById<Button>(R.id.button7).setOnClickListener {
            startActivity(Intent(requireContext(), Legs::class.java))
        }

        // Button 8 - Arms
        view.findViewById<Button>(R.id.button8).setOnClickListener {
            startActivity(Intent(requireContext(), Arms::class.java))
        }

        return view
    }
}
