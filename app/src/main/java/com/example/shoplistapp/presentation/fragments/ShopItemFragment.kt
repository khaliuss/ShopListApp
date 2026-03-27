package com.example.shoplistapp.presentation.fragments

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.widget.doOnTextChanged
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.shoplistapp.R
import com.example.shoplistapp.databinding.FragmentShopItemBinding
import com.example.shoplistapp.presentation.viewmodel.ShopItemViewModel

class ShopItemFragment : Fragment() {


    private var _binding: FragmentShopItemBinding? = null
    private val binding: FragmentShopItemBinding
        get() = _binding ?: throw RuntimeException("Unknown binding element")

    private val viewModel by lazy {
        ViewModelProvider(this)[ShopItemViewModel::class.java]
    }


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentShopItemBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        onErrorListener(view)

        binding.saveButton.setOnClickListener {
            val name = binding.nameEditText.text.toString()
            val count = binding.countEditText.text.toString()
            viewModel.addShopItem(name, count)
        }

    }

    private fun onErrorListener(view: View) {

        viewModel.nameErrorLd.observe(viewLifecycleOwner) {

            binding.nameInputLayout.error =
                if (it) {
                    ContextCompat.getString(view.context, R.string.invalid_value)
                } else { null }

        }

        viewModel.countErrorLd.observe(viewLifecycleOwner) {
            if (it) binding.countInputLayout.error =
                ContextCompat.getString(view.context, R.string.invalid_value)
        }


        binding.nameEditText.doOnTextChanged { _,_,_,_ ->
            viewModel.resetNameError()
        }

        binding.countEditText.doOnTextChanged { _, _, _, _ ->
            viewModel.resetCountError()
        }


    }

    companion object {
        fun newInstance(): ShopItemFragment {
            return ShopItemFragment()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}