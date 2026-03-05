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
import com.goraqt.databinding.ActivityBallsListingBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.ui.activities.checkout.ConfirmOrderActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils


class BallListingActivity : BaseActivity(),OnItemClickListener<BaseModel>  {

    lateinit var binding: ActivityBallsListingBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_balls_listing)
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
        data.isSelect = false
        data.name ="Official Ball of the \nMiami Open (men)"
        data.icon = ContextCompat.getDrawable(this,R.drawable.ball_box)
        data.icon1 = ContextCompat.getDrawable(this,R.drawable.ball_image)
        listing.add(data)

        val data1 = EquipmentModel()
        data1.isSelect = false
        data1.name = "Official Ball of the \nMiami Open (women)"
        data1.icon = ContextCompat.getDrawable(this,R.drawable.grandprixball_can_2)
        data1.icon1 = ContextCompat.getDrawable(this,R.drawable.grandprix_ball_7)
        listing.add(data1)

        val data2 = EquipmentModel()
        data2.isSelect = false
        data2.name = "Suitable for \nall court surfaces"
        data2.icon = ContextCompat.getDrawable(this,R.drawable.atpchampionshipball_can_4)
        data2.icon1 = ContextCompat.getDrawable(this,R.drawable.atpchampionship_ball_2)
        listing.add(data2)

        val data3 = EquipmentModel()
        data3.isSelect = false
        data3.name = "The perfect \ntransition ball"
        data3.icon = ContextCompat.getDrawable(this,R.drawable.dunlop_balls_stage1)
        data3.icon1 = ContextCompat.getDrawable(this,R.drawable.dunlop_balls_stage1_ball_1)
        listing.add(data3)

        adapter.notifyDataSetChanged()
    }

    private fun setUpRecyclerView() {
        linearLayoutManager = LinearLayoutManager(binding.root.context)
        binding.recyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        adapter = RecyclerViewAdapter(
            listing,
            this, R.layout.item_ball_listing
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
        when (view.id) {
            R.id.containerMain -> {
                val obj = `object` as EquipmentModel
                var position = listing.indexOf(obj)
                val intent = Intent(this,  BallDetailsActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,position)
                switchActivity(intent)
            }

        }
    }
}