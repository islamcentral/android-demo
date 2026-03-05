package com.goraqt.ui.activities;

import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.goraqt.R;
import com.house.djtennisracketmachinesdk.bll.MachineManager;
import com.house.djtennisracketmachinesdk.bll.QRCodeScannerManager;

public class QRcodeScanActivity extends AppCompatActivity {
    private final static String TAG = "QRcodeScanActivity";

    private TextView tvQrcodeText;
    private ImageView backButton;

    private QRCodeScannerManager qrCodeScannerManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qrcode_scan);

        tvQrcodeText = findViewById(R.id.tv_scan);
        backButton = findViewById(R.id.ivBack);
        backButton.setOnClickListener(v -> {
            onBackPressed();
        });

        qrCodeScannerManager = new QRCodeScannerManager(new QRCodeScannerManager.OnScanValueListener() {
            @Override
            public void onScanValue(String value) {
                Log.i(TAG, "ScanValue is " + value);
                tvQrcodeText.setText("ScanValue is " + value);
                MachineManager.getInstance().rentalRacketOperations(2);
            }
        });
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        qrCodeScannerManager.analysisKeyEvent(event);
        return true;
    }
}