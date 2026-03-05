package com.goraqt.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.goraqt.R
import com.goraqt.adapters.RecyclerViewAdapter
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityWelcomeBackBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.utils.DateTimeUtils

class WelcomeBackActivity : BaseActivity() , OnItemClickListener<BaseModel> {

    lateinit var binding: ActivityWelcomeBackBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_welcome_back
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

    }

    private fun setDummyList() {
        listing.clear()
        val data = EquipmentModel()
        data.isSelect = false
        data.name = "Return equipment"
        listing.add(data)

        val data1 = EquipmentModel()
        data1.isSelect = false
        data1.name = "Extend playtime"
        listing.add(data1)
        adapter.notifyDataSetChanged()
    }

    override fun onItemClick(view: View, `object`: BaseModel) {

        when (view.id) {
            R.id.containerMain -> {
                val obj = `object` as EquipmentModel
                for (item in listing) {
                    item.isSelect = item.name.equals(obj.name)
                }
                adapter.notifyDataSetChanged()
                when (obj.name) {
                    "Return equipment" -> {
                        val intent = Intent(this, SelectEquipmentReturn::class.java)
                        switchActivity(intent)

                    }

                    "Extend playtime" -> {
                        val intent = Intent(this, SelectPlayTimeActivity::class.java)
                        switchActivity(intent)
                    }
                }
            }
        }
    }
}