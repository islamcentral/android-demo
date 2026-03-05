package com.goraqt.utils;

//import com.google.firebase.messaging.RemoteMessage;

/*public class FirebaseMessagingService extends com.google.firebase.messaging.FirebaseMessagingService {
    @Override
    public void onNewToken(@NonNull String s) {
        super.onNewToken(s);
        try {
            Utils.putStringDataInPreferences(Constants.PREFERENCE_KEY_DEVICE_TOKEN, s, getApplicationContext());
            Log.i("FCM", "get token:" + s);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void onMessageReceived(@NonNull RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        Log.i("FCM", "Notification Received");
        Log.i("FCM", "Notification data " + remoteMessage.getData().toString());
        if (remoteMessage.getNotification() != null) {
            Utils.sendNotification(remoteMessage.getNotification().getTitle(), remoteMessage, this);
        }

    }
}*/
