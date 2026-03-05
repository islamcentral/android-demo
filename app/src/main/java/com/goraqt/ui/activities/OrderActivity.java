package com.goraqt.ui.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.goraqt.R;
import com.goraqt.adapters.RecyclerViewAdapter;
import com.goraqt.base.BaseActivity;
import com.goraqt.databinding.ActivityOrderBinding;
import com.goraqt.interfaces.OnItemClickListener;
import com.goraqt.models.BaseModel;
import com.goraqt.models.EquipmentModel;
import com.goraqt.utils.Constants;
import com.goraqt.utils.DateTimeUtils;

import java.util.ArrayList;

public class OrderActivity extends BaseActivity implements OnItemClickListener<BaseModel> {

    private ActivityOrderBinding binding;
    private ArrayList<EquipmentModel> listing;
    private RecyclerViewAdapter<BaseModel> adapter;
    private LinearLayoutManager linearLayoutManager;
    private String selectedOperation = "";

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(
                this,
                R.layout.activity_order
        );
        init();
    }

    private void init() {
        if (getIntent().hasExtra(Constants.INTENT_KEY_DATA)) {
            selectedOperation = getIntent().getStringExtra(Constants.INTENT_KEY_DATA);
        }
        listing = new ArrayList<>();
        binding.toolBar.ivCart.setVisibility(View.VISIBLE);
        setUpRecyclerView();
        setDummyList();
        setupClickListener();
        setDateTime();

    }

    private void setDateTime(){
        binding.toolBar.txtDate.setText(DateTimeUtils.getFormattedDateTime());
    }


    private void setDummyList() {
        listing.clear();
        EquipmentModel data = new EquipmentModel();
        data.setSelect(true);
        data.setName("Confirm");
        listing.add(data);

        EquipmentModel data1 = new EquipmentModel();
        data1.setSelect(false);
        data1.setName("Modify Order");
        listing.add(data1);

        EquipmentModel data2 = new EquipmentModel();
        data2.setSelect(false);
        data2.setName("Continue shopping");
        listing.add(data2);

        adapter.notifyDataSetChanged();
    }

    private void setUpRecyclerView() {
        linearLayoutManager = new LinearLayoutManager(binding.getRoot().getContext());
        binding.recyclerView.setLayoutManager(linearLayoutManager);
        adapter = new RecyclerViewAdapter(
                listing,
                this, R.layout.item_selection
        );
        binding.recyclerView.setAdapter(adapter);
    }

    private void setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this);
        binding.toolBar.icHome.setOnClickListener(this);
        binding.bottomBar.mbLanguage.setOnClickListener(this);
        binding.bottomBar.mbFAQs.setOnClickListener(this);
    }

    public void onClick(View view) {
        if (view != null) {
            int viewId = view.getId();

            if (viewId == R.id.ivBack) {
                onBackPressed();
            } else if (viewId == R.id.icHome) {
                Intent intent = new Intent(this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                switchActivity(intent);
            } else if (viewId == R.id.mbLanguage) {
                Intent intent = new Intent(this, SelectLanguageActivity.class);
                switchActivity(intent);
            } else if (viewId == R.id.mbFAQs) {
                Intent intent = new Intent(this, FAQActivity.class);
                switchActivity(intent);
            }
        }
    }


    @Override
    public void onItemClick(View view, BaseModel object) {
        if (view != null) {
            if (view.getId() == R.id.containerMain) {
                EquipmentModel obj = (EquipmentModel) object;
                for (EquipmentModel item : listing) {
                    item.setSelect(item.getName().equals(obj.getName()));
                }
                adapter.notifyDataSetChanged();
                switch (obj.getName()) {  // Use obj.getName() if 'name' is private
                    case "Confirm":
                        Intent intent = new Intent(this, KioskMachineActivity.class);
                        intent.putExtra(Constants.INTENT_KEY_DATA, selectedOperation);
                        switchActivity(intent);

                        break;

                    case "Continue shopping":
                        Intent shoppingIntent = new Intent(this, EquipmentActivity.class);
                        switchActivity(shoppingIntent);
                        finish();
                        break;

                    default:
                        // Handle unknown cases (optional)
                        break;
                }

            }
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }


}