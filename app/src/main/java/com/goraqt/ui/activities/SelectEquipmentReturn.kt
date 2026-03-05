package com.goraqt.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.goraqt.R
import com.goraqt.adapters.RecyclerViewAdapter
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivitySelectEquipmentReturnBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.rackets.ConfirmReviewOrderActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils

class SelectEquipmentReturn : BaseActivity(), OnItemClickListener<BaseModel> {

    lateinit var binding: ActivitySelectEquipmentReturnBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_select_equipment_return
        )

        init()
    }

    private fun setUpRecyclerView() {
        linearLayoutManager = LinearLayoutManager(binding.root.context)
        binding.recyclerView.layoutManager = linearLayoutManager
        adapter = RecyclerViewAdapter(
            listing,
            this, R.layout.item_selection
        )
        binding.recyclerView.adapter = adapter

    }


    private fun init() {

        listing = arrayListOf()
        setUpRecyclerView()
        setDummyList()
        setupClickListener()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.toolBar.ivCart.visibility =View.VISIBLE
        binding.toolBar.ivCart.setOnClickListener(this)
    }

    private fun setDummyList() {
        listing.clear()
        val data = EquipmentModel()
        data.isSelect = false
        data.name = "Return"
        listing.add(data)
        adapter.notifyDataSetChanged()
    }

    override fun onItemClick(view: View, `object`: BaseModel) {
        when (view.id) {
            R.id.containerMain -> {
                val intent = Intent(this, HaveFunActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,"Thank you")
                switchActivity(intent)
            }
        }
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                onBackPressed()

            }

            R.id.icHome -> {
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                switchActivity(intent)
                finish()
            }

            R.id.txtHelp -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)

            }
            R.id.ivCart -> {
                val intent = Intent(this, ConfirmReviewOrderActivity::class.java)
                startActivity(intent)
            }
        }
    }

}