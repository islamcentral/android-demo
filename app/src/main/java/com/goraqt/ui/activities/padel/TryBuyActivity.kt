package com.goraqt.ui.activities.padel

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.goraqt.R
import com.goraqt.adapters.RecyclerViewAdapter
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityTryBuyBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.rackets.ConfirmReviewOrderActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils

class TryBuyActivity : BaseActivity(), OnItemClickListener<BaseModel> {

    lateinit var binding: ActivityTryBuyBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var listingColor: ArrayList<EquipmentModel>
    lateinit var listingButton: ArrayList<EquipmentModel>
    lateinit var listingSize: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null
    var position=0


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_try_buy)
        init()
    }

    private fun init() {
        listing = arrayListOf()
        listingColor = arrayListOf()
        listingButton = arrayListOf()
        listingSize = arrayListOf()
        binding.toolBar.ivCart.visibility = View.VISIBLE
        setUpColorsRecyclerView()
        setDummyList()
        //setDummyListColor()
        setButtonList()
        setDummyListSize()
        setupClickListener()
        setUpButtonRecyclerView()
        this.position = intent.getIntExtra("position",-1)
        if(position != null){
            when (position){
                0->{
                    binding.ivRacket.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.dunlop_padel_galacticapro1))
                    var data = EquipmentModel()
                    data.icon = ContextCompat.getDrawable(this,R.drawable.ic_circle_color3)
                    listingColor.add(data)
                    binding.racketTitle.text ="Galactica Pro"
                }
                1->{
                    binding.ivRacket.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.dunlop_padel_aerostar_pro2))
                    var data1 = EquipmentModel()
                    data1.icon = ContextCompat.getDrawable(this,R.drawable.ic_circle_color2)
                    listingColor.add(data1)
                    binding.racketTitle.text ="Aero-Star Pro"
                }
                2->{
                    var data2 = EquipmentModel()
                    data2.icon = ContextCompat.getDrawable(this,R.drawable.ic_circle_color1)
                    listingColor.add(data2)
                    binding.ivRacket.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.dunlop_padel_galactica_prols1))
                    binding.racketTitle.text ="Galactica Pro LS"
                }
            }
        }
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun setDummyListSize() {
        listingSize.clear()
        val data = EquipmentModel()
        data.icon = ContextCompat.getDrawable(this,R.drawable.zero)
        listingSize.add(data)

        val data1 = EquipmentModel()
        data1.icon = ContextCompat.getDrawable(this,R.drawable.one)
        listingSize.add(data1)

        val data2 = EquipmentModel()
        data2.icon = ContextCompat.getDrawable(this,R.drawable.two)
        listingSize.add(data2)

        adapter.notifyDataSetChanged()
    }

  /*  private fun setDummyListColor() {
        listingColor.clear()
        var data = EquipmentModel()
        data.icon = ContextCompat.getDrawable(this,R.drawable.circle_color)
        listingColor.add(data)

        var data1 = EquipmentModel()
        data1.icon = ContextCompat.getDrawable(this,R.drawable.circle_color)
        listingColor.add(data1)

        var data2 = EquipmentModel()
        data2.icon = ContextCompat.getDrawable(this,R.drawable.circle_color)
        listingColor.add(data2)

        adapter.notifyDataSetChanged()
    }*/

    private fun setButtonList() {
        listingButton.clear()

        listingButton.let {
            val data = EquipmentModel()
            data.name = getString(R.string.try_it_now)
            it.add(data)

            val data1 = EquipmentModel()
            data1.name =getString(R.string.reserve)
            it.add(data1)

            val data2 = EquipmentModel()
            data2.name = getString(R.string.purchase)
            it.add(data2)
        }

        adapter.notifyDataSetChanged()
    }

    private fun setUpColorsRecyclerView() {
        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewColor.layoutManager = layoutManager
        adapter = RecyclerViewAdapter(listingColor, this, R.layout.item_color_images)
        binding.recyclerViewColor.adapter = adapter

    }

    private fun setUpButtonRecyclerView() {
        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.recyclerViewButton.layoutManager = layoutManager
        adapter = RecyclerViewAdapter(listingButton, this, R.layout.item_selection_button)
        binding.recyclerViewButton.adapter = adapter
    }


    private fun setDummyList() {
        listing.clear()
        var data = EquipmentModel()
        data.icon = ContextCompat.getDrawable(this,R.drawable.padel_straight)
        listing.add(data)

        var data1 = EquipmentModel()
        data1.icon = ContextCompat.getDrawable(this,R.drawable.padel_slant)
        listing.add(data1)

        var data2 = EquipmentModel()
        data2.icon = ContextCompat.getDrawable(this,R.drawable.padel_side)
        listing.add(data2)

        adapter.notifyDataSetChanged()
    }

    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.toolBar.ivCart.visibility =View.VISIBLE
        binding.toolBar.ivCart.setOnClickListener(this)
        binding.ivArrowRight.setOnClickListener(this)
        binding.ivArrowLeft.setOnClickListener(this)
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
            R.id.ivArrowLeft -> {
                when (position) {
                    0 -> {
                        switchActivity(Intent(this, TryBuyActivity::class.java).putExtra("position",2))
                        finish()
                    }
                    1 -> {
                        switchActivity(Intent(this, TryBuyActivity::class.java).putExtra("position",0))
                        finish()
                    }
                    2 -> {
                        switchActivity(Intent(this, TryBuyActivity::class.java).putExtra("position",1))
                        finish()
                    }
                }
            }
            R.id.ivArrowRight -> {
                when (position) {
                    0 -> {
                        switchActivity(Intent(this, TryBuyActivity::class.java).putExtra("position",1))
                        finish()
                    }
                    1 -> {
                        switchActivity(Intent(this, TryBuyActivity::class.java).putExtra("position",2))
                        finish()
                    }
                    2 -> {
                        switchActivity(Intent(this, TryBuyActivity::class.java).putExtra("position",0))
                        finish()
                    }
                }
            }
        }
    }

    override fun onItemClick(view: View, `object`: BaseModel) {
        when (view.id) {
            R.id.containerMain -> {
                val obj = `object` as EquipmentModel
                when (obj.name) {
                    getString(R.string.try_it_now) -> {
                        switchActivity(Intent(this, SelectDateTimePadelActivity::class.java).putExtra(Constants.BUTTON_NAME,Constants.Buttons.TRY.name).putExtra("position", position))
                    }
                    getString(R.string.reserve) -> {
                        switchActivity(Intent(this, SelectDateTimePadelActivity::class.java).putExtra(Constants.BUTTON_NAME,Constants.Buttons.RESERVE.name).putExtra("position", position))
                    }
                    getString(R.string.purchase) -> {
                        switchActivity(Intent(this, SelectDateTimePadelActivity::class.java).putExtra(Constants.BUTTON_NAME,Constants.Buttons.Purchase.name).putExtra("position", position))
                    }
                }
            }
        }
    }
}