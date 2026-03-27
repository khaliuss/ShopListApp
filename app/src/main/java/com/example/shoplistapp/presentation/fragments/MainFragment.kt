package com.example.shoplistapp.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.shoplistapp.R
import com.example.shoplistapp.databinding.FragmentMainBinding
import com.example.shoplistapp.presentation.recyclerview.ShopItemRvAdapter
import com.example.shoplistapp.presentation.viewmodel.MainViewModel

class MainFragment : Fragment() {

    private lateinit var shopItemAdapter: ShopItemRvAdapter
    private var _binding: FragmentMainBinding? = null
    private val binding: FragmentMainBinding
        get() = _binding ?: throw RuntimeException("Unknown binding element")

    private val viewModel by lazy {
        ViewModelProvider(this)[MainViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setUpRecyclerView()
        addNewShopItem()

    }

    private fun addNewShopItem() {
        binding.addFAB.setOnClickListener {
            val fragment = ShopItemFragment.newInstance()

            requireActivity().supportFragmentManager.beginTransaction()
                .replace(R.id.mainFragmentContainer, fragment)
                .addToBackStack(null)
                .commit()
        }
    }

    private fun setUpRecyclerView() {
        shopItemAdapter = ShopItemRvAdapter()
        viewModel.getShopItemList().observe(viewLifecycleOwner) { shopItemAdapter.submitList(it) }
        binding.shopItemRv.adapter = shopItemAdapter
        shopItemAdapter.onLongClick = {
            viewModel.changeEnable(it)
        }
        onSwipeListener()
    }

    private fun onSwipeListener() {
        val simpleItemTouchCallback =
            object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {

                override fun onMove(
                    recyclerView: RecyclerView,
                    viewHolder: RecyclerView.ViewHolder,
                    target: RecyclerView.ViewHolder
                ): Boolean = true


                override fun onSwiped(
                    viewHolder: RecyclerView.ViewHolder,
                    direction: Int
                ) {
                    val item = shopItemAdapter.currentList[viewHolder.position]
                    viewModel.deleteShopItem(item)
                }

            }
        val itemTouchHelper = ItemTouchHelper(simpleItemTouchCallback)
        itemTouchHelper.attachToRecyclerView(binding.shopItemRv)
    }

}