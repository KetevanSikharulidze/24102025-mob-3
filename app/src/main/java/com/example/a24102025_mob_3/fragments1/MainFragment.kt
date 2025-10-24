package com.example.a24102025_mob_3.fragments1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.a24102025_mob_3.R
import com.example.a24102025_mob_3.databinding.FragmentMainBinding

class MainFragment : Fragment() {

    lateinit var binding : FragmentMainBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMainBinding.inflate(layoutInflater, container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

//        val clickMeBtn = view.findViewById<TextView>(R.id.mainClickMeTextView)

        val clickMeBtn = binding.mainClickMeTextView

        clickMeBtn.setOnClickListener {

            replaceFragment(ClickMeFragment())

        }

    }

    private fun replaceFragment(f : Fragment) {
        parentFragmentManager
            .beginTransaction()
            .replace(
                R.id.main, f
            ).commit()
    }

}