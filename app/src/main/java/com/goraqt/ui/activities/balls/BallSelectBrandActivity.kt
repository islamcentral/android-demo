package com.goraqt.ui.activities.balls

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.goraqt.R
import com.goraqt.adapters.RecyclerViewAdapter
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityBallsSelectBrandBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.ui.activities.checkout.ConfirmOrderActivity


class BallSelectBrandActivity : BaseActivity(),OnItemClickListener<BaseModel>  {

    lateinit var binding: ActivityBallsSelectBrandBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_balls_select_brand)
        init()
    }

    private fun init() {
        listing = arrayListOf()
        binding.toolBar.ivCart.visibility = View.VISIBLE
        setUpRecyclerView()
        setDummyList()
        setupClickListener()
    }

    private fun setDummyList() {
        listing.clear()
        val data = EquipmentModel()
        data.isSelect = false
        data.icon = ContextCompat.getDrawable(this,R.drawable.dunlop)
        listing.add(data)


        val data4 = EquipmentModel()
        data4.isSelect = false
        data4.icon = ContextCompat.getDrawable(this,R.drawable.wilson)
        listing.add(data4)

        val data1 = EquipmentModel()
        data1.isSelect = false
        data1.icon = ContextCompat.getDrawable(this,R.drawable.penn)
        listing.add(data1)

        val data2 = EquipmentModel()
        data2.isSelect = false
        data2.icon = ContextCompat.getDrawable(this,R.drawable.yonex)
        listing.add(data2)

        val data3 = EquipmentModel()
        data3.isSelect = false
        data3.icon = ContextCompat.getDrawable(this,R.drawable.head)
        listing.add(data3)

        adapter.notifyDataSetChanged()
    }

    private fun setUpRecyclerView() {
        linearLayoutManager = LinearLayoutManager(binding.root.context)
        binding.recyclerView.layoutManager = linearLayoutManager
        adapter = RecyclerViewAdapter(
            listing,
            this, R.layout.item_brand_balls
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

            R.id.txtHelp -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)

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
                val intent = Intent(this, ConfirmOrderActivity::class.java)
                startActivity(intent)
            }
        }
    }

    override fun onItemClick(view: View, `object`: BaseModel) {
        when (view?.id) {
            R.id.containerMain -> {
                val obj = `object` as EquipmentModel
                val pos = listing.indexOf(obj)
                for (item in listing) {
                    item.isSelect = item.icon?.equals(obj.icon)
                }
                adapter.notifyDataSetChanged()
                if(pos == 0){
                    val intent = Intent(this,  BallListingActivity::class.java)
                    switchActivity(intent)
                }

            }

        }
    }
}