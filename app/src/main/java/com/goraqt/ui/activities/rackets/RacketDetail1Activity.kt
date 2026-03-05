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
import com.goraqt.databinding.ActivityRacketDetail1Binding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils
import pl.droidsonroids.gif.GifDrawable

class RacketDetail1Activity : BaseActivity(), OnItemClickListener<BaseModel> {

    lateinit var binding: ActivityRacketDetail1Binding
    lateinit var listing: ArrayList<EquipmentModel>

    //lateinit var listingColor: ArrayList<EquipmentModel>
    lateinit var listingSize: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    lateinit var adapterSize: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null
    var name = ""
    var step = 1
    var stepPurchase = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_racket_detail1
        )

        init()

    }

    private fun init() {

        getIntentt()
        listing = arrayListOf()
//      listingColor = arrayListOf()
        listingSize = arrayListOf()
        binding.toolBar.ivCart.visibility = View.VISIBLE
        setUpRecyclerView()
//      setUpColorsRecyclerView()
        setUpSizeRecyclerView()
        setDummyList()
//      setDummyListColor()
        setDummyListSize()
        setupClickListener()

        val gifDrawableCount = binding.ivAdd.drawable as GifDrawable
        gifDrawableCount.stop()
        gifDrawableCount.addAnimationListener {

        }
        binding.ivAdd.setOnClickListener {
            val gifDrawableCount = binding.ivAdd.drawable as GifDrawable
            gifDrawableCount.loopCount = 1
            gifDrawableCount.setSpeed(2.0f)
            gifDrawableCount.start()
        }
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun getIntentt() {
        if (intent.hasExtra(Constants.INTENT_KEY_DATA)) {
            name = intent.getStringExtra(Constants.INTENT_KEY_DATA)!!
            when (name) {
                "red" -> {
                    val drawable = ContextCompat.getDrawable(this, R.drawable.dummy_racket_straight)
                    val drawable1 = ContextCompat.getDrawable(this, R.drawable.circle_color)
                    binding.ivRacket.setImageDrawable(drawable)
                    binding.colorView.setImageDrawable(drawable1)
                    binding.racketTitle.text = "CX 200"
                    binding.tvDescription.text = "Take control of your game with the precision of the CX 200. Packing extra power and spin, this racket is fast and maneuverable. Ideal for advanced and intermediate players."
                }

                "mixed" -> {
                    val drawable =
                        ContextCompat.getDrawable(this, R.drawable.dummy_racket_staright1)
                    val drawable1 = ContextCompat.getDrawable(this, R.drawable.circle_green)
                    binding.colorView.setImageDrawable(drawable1)
                    binding.ivRacket.setImageDrawable(drawable)
                    binding.racketTitle.text = "SX 300"
                    binding.tvDescription.text = "Improved update of the previous version based on new technologies which improve the comfort and spin levels. Perfect for players who hit the ball with a normal to long swing and who are looking for a balanced combination of Power and Spin."
                }

                "blue" -> {
                    val drawable =
                        ContextCompat.getDrawable(this, R.drawable.dummy_racket_staright2)
                    val drawable1 = ContextCompat.getDrawable(this, R.drawable.circle_blue)
                    binding.colorView.setImageDrawable(drawable1)
                    binding.ivRacket.setImageDrawable(drawable)
                    binding.racketTitle.text = "FX 500"
                    binding.tvDescription.text = "Take on all-corners with the maneuverable and powerful FX 500, the ultimate all-round racket. If you play an attacking game, you’ve now got great spin to back you up and some forgiveness on those off-center strikes."
                }

                "grey" -> {
                    val drawable = ContextCompat.getDrawable(this, R.drawable.dummy_straight_grey)
                    val drawable1 = ContextCompat.getDrawable(this, R.drawable.circle_grey)
                    binding.colorView.setImageDrawable(drawable1)
                    binding.ivRacket.setImageDrawable(drawable)
                    binding.racketTitle.text = "LX 800"
                    binding.tvDescription.text = "The LX 800 features a larger head size for increased shot power and the bigger sweet spot makes your shots more comfortable and are more forgiving. So, you can play with an effortless focus on your shot quality. Suitable for players with a shorter swing style who want the racket to do the work."
                }
            }
        }
    }

    private fun setDummyListSize() {
        listingSize.clear()
        val data = EquipmentModel()
        data.icon = ContextCompat.getDrawable(this, R.drawable.four_one_eight)
        listingSize.add(data)

        val data1 = EquipmentModel()
        data1.icon = ContextCompat.getDrawable(this, R.drawable.four_one_four)
        listingSize.add(data1)

        val data2 = EquipmentModel()
        data2.icon = ContextCompat.getDrawable(this, R.drawable.four_three_eight)
        listingSize.add(data2)

        adapterSize.notifyDataSetChanged()
    }

    private fun setUpSizeRecyclerView() {
        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewSize.layoutManager = layoutManager
        adapterSize = RecyclerViewAdapter(listingSize, this, R.layout.item_sizes)
        binding.recyclerViewSize.adapter = adapterSize

    }

    private fun setDummyList() {
        listing.clear()
        val data = EquipmentModel()
        data.isSelect = false
        data.icon = ContextCompat.getDrawable(this, R.drawable.racket_image1)
        listing.add(data)

        val data1 = EquipmentModel()
        data1.isSelect = false
        data1.icon = ContextCompat.getDrawable(this, R.drawable.racket_image2)
        listing.add(data1)

        val data2 = EquipmentModel()
        data2.isSelect = false
        data2.icon = ContextCompat.getDrawable(this, R.drawable.racket_image3)
        listing.add(data2)

        adapter.notifyDataSetChanged()
    }

    private fun setUpRecyclerView() {
        linearLayoutManager = LinearLayoutManager(binding.root.context)
        binding.recyclerView.layoutManager = linearLayoutManager
        adapter = RecyclerViewAdapter(
            listing,
            this, R.layout.item_racket_images
        )
        binding.recyclerView.adapter = adapter
    }

    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.bottomBar.txtHelp.setOnClickListener(this)
        binding.toolBar.ivCart.visibility =View.VISIBLE
        binding.toolBar.ivCart.setOnClickListener(this)
        binding.ivArrowLeft.setOnClickListener(this)
        binding.ivArrowRight.setOnClickListener(this)
        binding.tvHelpMeChoose.setOnClickListener(this)
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                finish()
            }

            R.id.icHome -> {
                val intent = Intent(this, MainActivity::class.java)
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

            R.id.mbTryNow -> {

                binding.mbPurchase.visibility = View.GONE

                if (step == 2) {
//                    if (binding.mbTryNow.text.equals(getString(R.string.checkout)) || binding.mbReserve.text.equals(
//                            getString(R.string.continue_shopping)
//                        )
//                    ) {
                    val intent = Intent(this, SelectUpDownActivity::class.java)
                    intent.putExtra(Constants.INTENT_KEY_DATA, name)
                    switchActivity(intent)

//                    switchActivity(Intent(this, SelectUpDownActivity::class.java).apply {
//                    })

                } else if (step == 1) {
                    binding.mbReserve.text = getString(R.string.continue_shopping)
                    binding.mbTryNow.text = getString(R.string.checkout)
                }
                step += 1
            }

            R.id.mbReserve -> {
                val intent = Intent(this, SelectaDateTimeActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA, name)
                switchActivity(intent)
            }

            R.id.mbPurchase -> {
                binding.mbPurchase.visibility = View.GONE
                if (stepPurchase == 2) {
                    binding.mbReserve.text = getString(R.string.tension)
                    binding.mbTryNow.text = getString(R.string.strings)

                } else if (stepPurchase == 1) {
                    binding.mbReserve.text = getString(R.string.customize)
                    binding.mbTryNow.text = getString(R.string.standard)
                }

                else if (stepPurchase == 3) {
                    binding.mbReserve.text = getString(R.string.continue_shopping)
                    binding.mbTryNow.text = getString(R.string.checkout)
                }
                else if (stepPurchase == 4) {
                    val intent = Intent(this, SelectUpDownActivity::class.java)
                    intent.putExtra(Constants.INTENT_KEY_DATA, name)
                    switchActivity(intent)

                }
                stepPurchase += 1
            }
            R.id.ivArrowLeft -> {
                when (name) {
                    "red" -> {
                        val intent = Intent(this, RacketDetail1Activity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA, "grey")
                        switchActivity(intent)
                        finish()
                    }
                    "mixed" -> {
                        val intent = Intent(this, RacketDetail1Activity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA, "red")
                        switchActivity(intent)
                        finish()
                    }
                    "blue" -> {
                        val intent = Intent(this, RacketDetail1Activity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA, "mixed")
                        switchActivity(intent)
                        finish()
                    }
                    "grey" -> {
                        val intent = Intent(this, RacketDetail1Activity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA, "blue")
                        switchActivity(intent)
                        finish()
                    }
                }
            }
            R.id.ivArrowRight -> {
               when (name) {
                   "red" -> {
                       val intent = Intent(this, RacketDetail1Activity::class.java)
                       intent.putExtra(Constants.INTENT_KEY_DATA, "mixed")
                       switchActivity(intent)
                       finish()
                   }
                   "mixed" -> {
                       val intent = Intent(this, RacketDetail1Activity::class.java)
                       intent.putExtra(Constants.INTENT_KEY_DATA, "blue")
                       switchActivity(intent)
                       finish()
                   }
                   "blue" -> {
                       val intent = Intent(this, RacketDetail1Activity::class.java)
                       intent.putExtra(Constants.INTENT_KEY_DATA, "grey")
                       switchActivity(intent)
                       finish()
                   }
                   "grey" -> {
                       val intent = Intent(this, RacketDetail1Activity::class.java)
                       intent.putExtra(Constants.INTENT_KEY_DATA, "red")
                       switchActivity(intent)
                       finish()
                   }
               }

            }
            R.id.tvHelpMeChoose -> {
                switchActivity(Intent(this, GripSizeActivity::class.java).apply {
                })
            }
        }
    }

    override fun onItemClick(view: View, `object`: BaseModel) {
        when (view.id) {
            R.id.containerMainSizes -> {
                val obj = `object` as EquipmentModel
                var pos = listingSize.indexOf(obj)
                for(item in listingSize){
                    item.isSelect = false
                }
                listingSize[pos].isSelect = true
                adapterSize.notifyDataSetChanged()
            }
        }
    }
}