package com.goraqt.ui.activities.rackets

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.goraqt.R
import com.goraqt.adapters.RecyclerViewAdapter
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivitySelectRacketBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils

class SelectRacketActivity : BaseActivity() , OnItemClickListener<BaseModel> {

    lateinit var binding: ActivitySelectRacketBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null
    var name =""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_select_racket
        )
        init()
    }

    private fun init() {
        listing = arrayListOf()
        binding.toolBar.ivCart.visibility = View.VISIBLE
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
        data.name = "red"
        data.title = "Control"
        data.description = "CX 200"
        data.icon = ContextCompat.getDrawable(this,R.drawable.dunlop_cx200_2)
        listing.add(data)

        val data1 = EquipmentModel()
        data1.name = "mixed"
        data1.title = "Spin"
        data1.description = "SX 300"
        data1.icon = ContextCompat.getDrawable(this,R.drawable.dunlop_sx300_2)
        listing.add(data1)

        val data2 = EquipmentModel()
        data2.name = "blue"
        data2.title = "Power"
        data2.description = "FX 500"
        data2.icon = ContextCompat.getDrawable(this,R.drawable.dunlop_fx500_2)
        listing.add(data2)

        val data3 = EquipmentModel()
        data3.name = "grey"
        data3.title = "Increased power"
        data3.description = "LX 800"
        data3.icon = ContextCompat.getDrawable(this,R.drawable.dunlop_lx800_2_1)
        listing.add(data3)
        adapter.notifyDataSetChanged()
    }

    private fun setUpRecyclerView() {

        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerView.layoutManager = layoutManager
        adapter = RecyclerViewAdapter(listing, this, R.layout.item_racket_detail)
        binding.recyclerView.adapter = adapter
    }

    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.bottomBar.txtHelp.setOnClickListener(this)
        binding.toolBar.ivCart.visibility =View.VISIBLE
        binding.toolBar.ivCart.setOnClickListener(this)
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                finish()
            }
            R.id.icHome -> {
                val intent = Intent(this,  MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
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
                 val intent = Intent(this, RacketDetailsActivity::class.java)
                 intent.putExtra(Constants.INTENT_KEY_DATA, obj.name)
                 switchActivity(intent)
            }

            R.id.ivAdd -> {
                val obj = `object` as EquipmentModel
                val intent = Intent(this, RacketDetailsActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA, obj.name)
                switchActivity(intent)

            }
        }
    }
}