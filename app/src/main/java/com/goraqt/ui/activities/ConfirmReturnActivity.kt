package com.goraqt.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.goraqt.R
import com.goraqt.adapters.RecyclerViewAdapter
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityConfirmReturnBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.rackets.ConfirmReviewOrderActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils


class ConfirmReturnActivity : BaseActivity(),OnItemClickListener<BaseModel> {

    lateinit var binding: ActivityConfirmReturnBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null
    var selection = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_confirm_return
        )
        init()
    }

    private fun init() {
        listing = arrayListOf()
        binding.toolBar.ivCart.visibility = View.VISIBLE
        if(intent.hasExtra(Constants.INTENT_KEY_DATA)){
            selection = intent.getStringExtra(Constants.INTENT_KEY_DATA)!!
        }
        setUpRecyclerView()
        setDummyList()
        setupClickListener()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun setDummyList() {
        listing.clear()
        val data = EquipmentModel()
        data.isSelect = false
        data.name = "Confirm"
        listing.add(data)

        val data1 = EquipmentModel()
        data1.isSelect = false
        data1.name = "Modify reservation"
        listing.add(data1)

        val data2 = EquipmentModel()
        data2.name = "Add to order"
        listing.add(data2)


        adapter.notifyDataSetChanged()
    }

    private fun setUpRecyclerView() {
        linearLayoutManager = LinearLayoutManager(binding.root.context)
        binding.recyclerView.layoutManager = linearLayoutManager
        adapter = RecyclerViewAdapter(
            listing,
            this, R.layout.item_selection_new
        )
        binding.recyclerView.adapter = adapter

    }

    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.bottomBar.mbLanguage.setOnClickListener(this)
        binding.bottomBar.mbFAQs.setOnClickListener(this)
        binding.toolBar.ivCart.visibility =View.VISIBLE
        binding.toolBar.ivCart.setOnClickListener(this)
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                onBackPressed()
              
            }
            R.id.icHome -> {
                val intent = Intent(this,  MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                switchActivity(intent)
                finish()
            }

            R.id.mbLanguage -> {
                val intent = Intent(this, SelectLanguageActivity::class.java)
                switchActivity(intent)
            }
            R.id.mbFAQs -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)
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

    override fun onItemClick(view: View, `object`: BaseModel) {
        when (view.id) {
            R.id.containerMain -> {
                val obj = `object` as EquipmentModel
                for(item in listing){
                    item.isSelect = item.name.equals(obj.name)
                }
                adapter.notifyDataSetChanged()
                when(obj.name) {
                    "Confirm" -> {
                        val intent = Intent(this,  KioskMachineActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,selection)
                        switchActivity(intent)

                    }
                }
            }

        }
    }


}