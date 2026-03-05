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
import com.goraqt.databinding.ActivitySelectDateTimePadelBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.OrderActivity
import com.goraqt.ui.activities.rackets.ConfirmReviewOrderActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils

class SelectDateTimePadelActivity : BaseActivity() , OnItemClickListener<BaseModel> {

    lateinit var binding: ActivitySelectDateTimePadelBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var listingColor: ArrayList<EquipmentModel>
    lateinit var listingSize: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var position=0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_select_date_time_padel)
        init()
    }


    private fun init() {
        binding.mbReserve.setOnClickListener(this)
        listing = arrayListOf()
        listingColor = arrayListOf()
        listingSize = arrayListOf()
        binding.toolBar.ivCart.visibility = View.VISIBLE
        setUpColorsRecyclerView()
        //setDummyListColor()
        setDummyListSize()
        setupClickListener()
        val buttonName = intent.getStringExtra(Constants.BUTTON_NAME)

        position = intent.getIntExtra("position",-1)
        if(position != null){
            when (position){
                0->{
                    binding.ivRacket.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.dunlop_padel_galacticapro1))
                    var data = EquipmentModel()
                    data.icon = ContextCompat.getDrawable(this,R.drawable.ic_circle_color3)
                    listingColor.add(data)
                    binding.racketTitle.text ="Galactica Pro"
                    binding.tvDescription.text ="Super-premium 16K Carbon construction for maximum consistency and performance in all shots. The Tri-Max reinforcement provides stability for increased control and 45º Face lay-up provides exceptional performance for the most advanced players. The exclusive Control Holes drilled hole pattern generates additional control and Extra Grip rough finish generates additional spin for more penetrating shots."
                }
                1->{
                    binding.ivRacket.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.dunlop_padel_aerostar_pro2))
                    var data1 = EquipmentModel()
                    data1.icon = ContextCompat.getDrawable(this,R.drawable.ic_circle_color2)
                    listingColor.add(data1)
                    binding.racketTitle.text ="Aero-Star Pro"
                    binding.tvDescription.text ="Super-premium 16K Carbon construction for maximum consistency and performance in all shots. The Tri-Clamp reinforcement provides stability for increased control and reduced drag for increased swing speeds and power in attacking shots. The exclusive Power Holes drilled hole pattern generates additional power on attacking shots and Hyper Gryp textured finish generates additional spin for more penetrating shots."
                }
                2->{
                    var data2 = EquipmentModel()
                    data2.icon = ContextCompat.getDrawable(this,R.drawable.ic_circle_color1)
                    listingColor.add(data2)
                    binding.ivRacket.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.dunlop_padel_galactica_prols1))
                    binding.racketTitle.text ="Galactica Pro LS"
                    binding.tvDescription.text ="Super-premium 16K Carbon construction with premium Carbon for maximum consistency and performance in all shots. The Tri-Max reinforcement provides stability for increased control for the most advanced players. The exclusive Control Holes drilled hole pattern generates additional control and Extra Grip rough finish generates additional spin for more penetrating shots."
                }
            }
        }

        if(buttonName != null){
            when (buttonName) {
                Constants.Buttons.TRY.name -> {
                    binding.clTry.visibility= View.VISIBLE
                }
                Constants.Buttons.RESERVE.name -> {
                   binding.clReserve.visibility= View.VISIBLE
                   binding.clTry.visibility= View.GONE
                }
                Constants.Buttons.Purchase.name -> {
                    binding.clPurchase.visibility= View.VISIBLE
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


/*    private fun setDummyListColor() {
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

    private fun setUpColorsRecyclerView() {
        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewColor.layoutManager = layoutManager
        adapter = RecyclerViewAdapter(listingColor, this, R.layout.item_color_images)
        binding.recyclerViewColor.adapter = adapter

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
            R.id.mbReserve -> {
                val intent = Intent(this,  OrderActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA,operations[1])
                switchActivity(intent)
            }
            R.id.mbCheckout -> {
                confirmActivity()
            }
            R.id.mbContinueShop -> {
                val intent = Intent(this, SelectBrandTypeActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                switchActivity(intent)
            }
            R.id.mbPurchase -> {
                confirmActivity()
            }
            R.id.mbReserve -> {
                val intent = Intent(this, SelectBrandTypeActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
                switchActivity(intent)
            }
            R.id.mbStandard -> {
                binding.clTry.visibility= View.VISIBLE
                binding.clPurchase.visibility= View.GONE
            }
            R.id.mbCustomize -> {
                binding.mbGrip.visibility= View.VISIBLE
                binding.mbCustomize.visibility= View.GONE
                binding.mbStandard.visibility= View.GONE
            }
            R.id.mbGrip -> {
              confirmActivity()
            }
            R.id.ivCart -> {
                val intent = Intent(this, ConfirmReviewOrderActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA_TWO,true)
                startActivity(intent)
            }
        }
    }

    private fun confirmActivity(){
        val intent = Intent(this, ConfirmReviewOrderActivity::class.java)
        intent.putExtra(Constants.INTENT_KEY_DATA,operations[1])
        intent.putExtra(Constants.INTENT_KEY_DATA_TWO,true)
        switchActivity(intent)
    }

    override fun onItemClick(view: View, `object`: BaseModel) {
        when (view.id) {
//            R.id.containerMain -> {
//                switchActivity(Intent(this, GripSizeActivity::class.java).apply {
//                })
//            }
        }
    }
}