package com.example.a24102025_mob_3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.Navigation
import com.example.a24102025_mob_3.databinding.FragmentFirstBinding

class FirstFragment : Fragment() {

    lateinit var binding : FragmentFirstBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFirstBinding.inflate(layoutInflater,container,false)
        return binding.root
    }

    //with(binding) ->ასეთნაირად binding-ით წვდომა გვაქვს
    //ყველა fragment_second.xml-ის id-ზე
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding) {
        super.onViewCreated(view, savedInstanceState)

        //controller-ი გვეხმარება ნავიგაციის გაკონტროლებაში
        val controller = Navigation.findNavController(requireView())

        nextBtn.setOnClickListener {

            val number = numberEditText.text.toString()

            //თუ ცარიელია მაშინ Listener-დან გამოდი
            if (number.isNullOrEmpty()){
                return@setOnClickListener
            }

            val myNumber = number.toInt()

            //ვეძებთ რომელი მიმართულებით მივდივართ, და რა ცვლადს ვატანთ თან.
            controller.navigate(
                FirstFragmentDirections
                    .actionFirstFragmentToSecondFragment(myNumber)
            )

        }
    }
}