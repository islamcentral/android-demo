package com.goraqt.ui.activities;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.goraqt.R;
import com.goraqt.receiver.MyAdminReceiver;
import com.goraqt.ui.activities.checkout.SomethingElseActivity;
import com.goraqt.utils.Constants;
import com.goraqt.utils.DateTimeUtils;
import com.goraqt.utils.LogUtils;
import com.house.djtennisracketmachinesdk.bean.LowerComputerInfo;
import com.house.djtennisracketmachinesdk.bean.OperationResultBean;
import com.house.djtennisracketmachinesdk.bll.MachineManager;
import com.house.djtennisracketmachinesdk.bll.enums.OperationType;
import com.house.djtennisracketmachinesdk.bll.enums.ProcessStatus;
import com.house.djtennisracketmachinesdk.bll.enums.RacketType;
import com.house.djtennisracketmachinesdk.services.USBMonitorService;

public class KioskMachineActivity extends AppCompatActivity {
    private static final String TAG = "KioskMachineActivity";
    private static final String DEFAULT_OPERATION = "Locker Operations";
    private boolean isPaddleFlow =  false;
    private MachineManager.OnMachineOperationResultListener mainListener;
    private TextView txtHome,txtBack,txtDate;
    private TextView txtTitle;
    private ImageView ivBack,icHome;

    private int selectedChannel = 2;
    private String selectedOperation = DEFAULT_OPERATION;
    private String selectSportType  = "Locker Operations";

    private RacketType curRacketType = RacketType.LONG_RACKET;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        hideSystemBars();
        setContentView(R.layout.activity_sdkdemo);
        initViews();
        setupListeners();
        setDateTime();
        Intent usbServiceIntent = new Intent(KioskMachineActivity.this, USBMonitorService.class);
        startService(usbServiceIntent);
        if (getIntent().hasExtra(Constants.INTENT_KEY_DATA)) {
            selectSportType = getIntent().getStringExtra(Constants.INTENT_KEY_DATA);
        }
        if(getIntent().hasExtra(Constants.INTENT_KEY_DATA_TWO)){
            isPaddleFlow = getIntent().getBooleanExtra(Constants.INTENT_KEY_DATA_TWO,false);
        }
        showTitleMessageData(selectSportType);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Your function to be called after 3 seconds
                setupSendDataButton();
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        Intent intent = new Intent(KioskMachineActivity.this, SomethingElseActivity.class);
                        startActivity(intent);
                    }
                }, 10000);
            }
        }, 3000);
    }

    public void hideSystemBars() {
        Window window = getWindow(); // Assuming this method is in an Activity
        window.getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY |
                        View.SYSTEM_UI_FLAG_FULLSCREEN |
                        View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                        View.SYSTEM_UI_FLAG_LAYOUT_STABLE |
                        View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN |
                        View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
        );
    }

    private void setDateTime(){
        txtDate.setText(DateTimeUtils.getFormattedDateTime());
    }

    private void showTitleMessageData(String selectedOperation){
        switch (selectedOperation){
            case "Ball Vending Operations" -> {
                txtTitle.setText("Balls dispensing below.");
            }
            case "Rental Racket Operations" -> {
                if(isPaddleFlow){
                    txtTitle.setText("Bat dispensing below.");
                }else{
                    txtTitle.setText("Racquet dispensing below.");
                }
            }
            case "Return Racket Operations" -> {
                txtTitle.setText("Return the racquet below.");
            }
            case "Locker Operations" -> {
                txtTitle.setText("Locker opened.");
            }
        }
    }

    private void initViews() {
        txtTitle = findViewById(R.id.txtTitle);
        ivBack = findViewById(R.id.ivBack);
        txtBack = findViewById(R.id.txtBack);
        txtHome = findViewById(R.id.txtHome);
        icHome = findViewById(R.id.icHome);
        txtDate = findViewById(R.id.txtDate);
        ivBack.setVisibility(View.GONE);
        txtBack.setVisibility(View.GONE);
        txtHome.setVisibility(View.GONE);
        icHome.setVisibility(View.GONE);
      //  enableKioskMode();
    }

    public void enableKioskMode() {
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | View.SYSTEM_UI_FLAG_FULLSCREEN);
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) getSystemService(Context.DEVICE_POLICY_SERVICE);
        ComponentName componentName = new ComponentName(this, MyAdminReceiver.class);

        if (devicePolicyManager.isDeviceOwnerApp(getPackageName())) {
            devicePolicyManager.setLockTaskPackages(componentName, new String[]{getPackageName()});
        }

        startLockTask(); // Start Kiosk Mode
    }

    private void setupListeners() {
        mainListener = new MachineManager.OnMachineOperationResultListener() {
            @Override
            public void onOperationResult(OperationResultBean operationResultBean) {
                runOnUiThread(() -> {
                    // Update the UI here
                    String logFile = new Gson().toJson(operationResultBean);
                    LogUtils.writeLogToFile(KioskMachineActivity.this, logFile);
                    String logMessage = operationResultBean.getOperationType() + " Received: " + operationResultBean.getProcessStatus();
                    Log.i(TAG, logMessage);
                    if(operationResultBean.getProcessStatus() == ProcessStatus.COMPLETED) {
                         // Your function to be called after COMPLETED

                    }else if (operationResultBean.getOperationType() == OperationType.RETURN_RACKET &&
                            operationResultBean.getProcessStatus() == ProcessStatus.PUT_RACKET_IN) {
                        curRacketType = RacketType.fromCode(Integer.parseInt(operationResultBean.getData().toString()));

                    } else if(operationResultBean.getProcessStatus() == ProcessStatus.FAILED) {
                        Toast.makeText(KioskMachineActivity.this, "This is "+selectSportType +" is failed.",
                                Toast.LENGTH_LONG).show();
                    } else if(operationResultBean.getOperationType() == OperationType.UPDATE_LOWER_COMPUTER_OPERATION
                            && operationResultBean.getProcessStatus() == ProcessStatus.UPDATE_LOWER_COMPUTER_BEGIN) {
                        MachineManager.getInstance().resetOperationData();
                    }
                });
            }

            @Override
            public void onHeartBeatReceiving(LowerComputerInfo data) {
                String logMessage = "onHeartBeatReceiving Received: " + data.getVersion() + " | " + data.getNumber();
                Log.d(TAG, logMessage);
                runOnUiThread(() -> {
                    // Update the UI here
                });
            }
        };

        MachineManager.getInstance().setMachineOperationResultListener(mainListener);
    }

    private void setupSendDataButton() {

        //Since the SDK includes simulation code, please use the following parameters for testing and do not modify them.
        switch (selectSportType) {
            case "Locker Operations":
                //The complete process includes: opening the locker door, closing the locker door, etc.
                //Applicable to item storage, item retrieval, and other business processes.
                MachineManager.getInstance().lockerOperations(1);
                break;
            case "Rental Racket Operations":
                //The complete process includes: selecting the tray, pushing out the tray, taking the racket, and retrieving the tray.
                //This applies to the racket rental business process.
                MachineManager.getInstance().rentalRacketOperations(2);
                break;
            case "Return Racket Operations":
                //The complete process includes: selecting a tray, pushing out the tray, placing the racket, and retracting the tray.
                // It is applicable to the racket return process.
                MachineManager.getInstance().returnRacketOperations(2);
                break;
            case "Ball Vending Operations":
                //The complete process includes: selecting the ball tube channel number, pushing out the ball tube,
                // waiting for the operator to pull out the ball tube, and other steps.
                // It is applicable to the ball tube vending process.
                MachineManager.getInstance().ballVendingOperationos(1);
                break;
            case "Move to Camera Operations":
                //Move the tray to the camera for subsequent AI vision analysis.
                MachineManager.getInstance().moveToCameraOperations(2);
                break;
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause - removing listener");
        MachineManager.getInstance().setListener(null);
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume - setting listener");
        MachineManager.getInstance().setMachineOperationResultListener(mainListener);
    }

}