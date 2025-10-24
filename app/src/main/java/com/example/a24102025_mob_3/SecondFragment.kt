package com.example.a24102025_mob_3

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.a24102025_mob_3.databinding.FragmentSecondBinding

class SecondFragment : Fragment() {

    lateinit var binding: FragmentSecondBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSecondBinding.inflate(layoutInflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //ასეთნაირად binding-ით წვდომა გვაქვს ყველა fragment_second.xml-ის id-ზე
        binding.apply {

            //პირველი ფრაგმენტიდან ჩვენთან მოდის ინტეჯერი, ამიტომ მას ვინახავთ ცვლადში
            val receivedNumber = SecondFragmentArgs.fromBundle(requireArguments()).number

            //რადგან გვინდა, რომ ტექსტში ჩავწეროთ, ამიტომ გადაგვყავს სტრინგში
            val numberToString = receivedNumber.toString()

            //ჩაწერა
            numberTextView.text = numberToString

        }
    }

}