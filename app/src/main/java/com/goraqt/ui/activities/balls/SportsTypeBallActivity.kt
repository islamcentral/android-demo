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
import com.goraqt.databinding.ActivitySportsTypeBallsBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.ui.activities.rackets.ConfirmReviewOrderActivity
import com.goraqt.utils.DateTimeUtils
import pl.droidsonroids.gif.GifDrawable


class SportsTypeBallActivity : BaseActivity(),OnItemClickListener<BaseModel> {

    lateinit var binding: ActivitySportsTypeBallsBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_sports_type_balls
        )
        init()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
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
        var data = EquipmentModel()
        data.isSelect = false
        data.name = "Tennis"
        data.icon = ContextCompat.getDrawable(this,R.drawable.icon_tennis_list)
        listing.add(data)

        var data3 = EquipmentModel()
        data3.isSelect = false
        data3.name = "Padel"
        data3.icon = ContextCompat.getDrawable(this,R.drawable.icon_padel_list)
        listing.add(data3)

        var data2 = EquipmentModel()
        data2.isSelect = false
        data2.name = "Pickleball"
        data2.icon = ContextCompat.getDrawable(this,R.drawable.icon_pickleball_list)
        listing.add(data2)

        var data1 = EquipmentModel()
        data1.isSelect = false
        data1.name = "Platform tennis"
        data1.icon = ContextCompat.getDrawable(this,R.drawable.icon_platform_list)
        listing.add(data1)


        adapter.notifyDataSetChanged()



        val gifDrawable = binding.ivGif.drawable as GifDrawable
        gifDrawable.stop()
        gifDrawable.seekToFrame(gifDrawable.duration)
        binding.ivGif.setOnClickListener {
            /*gifDrawable.loopCount = 1
            gifDrawable.setSpeed(2.0f)
            gifDrawable.start()*/
            val intent = Intent(this,  SelectByBallsActivity::class.java)
            switchActivity(intent)
        }
        gifDrawable.addAnimationListener {
            val intent = Intent(this,  SelectByBallsActivity::class.java)
            switchActivity(intent)
        }


        val gifDrawable1 = binding.ivGif1.drawable as GifDrawable
        gifDrawable1.stop()
        gifDrawable1.seekToFrame(gifDrawable1.duration)
        binding.ivGif1.setOnClickListener {
        /*    gifDrawable1.loopCount = 1
            gifDrawable1.setSpeed(2.0f)
            gifDrawable1.start()*/
            val intent = Intent(this,  SelectByBallsActivity::class.java)
            switchActivity(intent)
        }
        gifDrawable1.addAnimationListener {
            val intent = Intent(this,  SelectByBallsActivity::class.java)
            switchActivity(intent)
        }
        val gifDrawable2 = binding.ivGif2.drawable as GifDrawable
        gifDrawable2.stop()
        gifDrawable2.seekToFrame(gifDrawable2.duration)
        binding.ivGif2.setOnClickListener {
       /*     gifDrawable2.loopCount = 1
            gifDrawable2.setSpeed(2.0f)
            gifDrawable2.start()*/
            val intent = Intent(this,  SelectByBallsActivity::class.java)
            switchActivity(intent)
        }
        gifDrawable2.addAnimationListener {
            val intent = Intent(this,  SelectByBallsActivity::class.java)
            switchActivity(intent)
        }
        val gifDrawable3 = binding.ivGif3.drawable as GifDrawable
        gifDrawable3.stop()
        gifDrawable3.seekToFrame(gifDrawable3.duration)
        binding.ivGif3.setOnClickListener {
           /* gifDrawable3.loopCount = 1
            gifDrawable3.setSpeed(2.0f)
            gifDrawable3.start()*/
            val intent = Intent(this,  SelectByBallsActivity::class.java)
            switchActivity(intent)
        }
        gifDrawable3.addAnimationListener {
            val intent = Intent(this,  SelectByBallsActivity::class.java)
            switchActivity(intent)
        }
    }

    private fun setUpRecyclerView() {
        linearLayoutManager = LinearLayoutManager(binding.root.context)
        binding.recyclerView.layoutManager = linearLayoutManager
        adapter = RecyclerViewAdapter(
            listing,
            this, R.layout.item_equpments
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
                val intent = Intent(this,  SelectByBallsActivity::class.java)
                switchActivity(intent)
            }
        }
    }

}