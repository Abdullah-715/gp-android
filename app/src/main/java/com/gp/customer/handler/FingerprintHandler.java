package com.gp.customer.handler;

import android.Manifest;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;

import androidx.core.app.ActivityCompat;

import android.widget.Toast;

import com.gp.customer.helper.AppSharedPref;

@TargetApi(Build.VERSION_CODES.M)
public class FingerprintHandler extends FingerprintManager.AuthenticationCallback {

    CancellationSignal cancellationSignal;
    private Context appContext;
    private Callback mCallback;
    private boolean mSelfCancelled;

    public FingerprintHandler(Context context, Callback callback) {
        appContext = context;
        mCallback = callback;
    }

    public void startAuth(FingerprintManager manager,
                          FingerprintManager.CryptoObject cryptoObject) {

        cancellationSignal = new CancellationSignal();
        mSelfCancelled = false;

        if (ActivityCompat.checkSelfPermission(appContext,
                Manifest.permission.USE_FINGERPRINT) !=
                PackageManager.PERMISSION_GRANTED) {
            return;
        }
        manager.authenticate(cryptoObject, cancellationSignal, 0, this, null);
    }

    public void stopListening() {
        if (cancellationSignal != null) {
            mSelfCancelled = true;
            cancellationSignal.cancel();
            cancellationSignal = null;
        }
    }

    @Override
    public void onAuthenticationError(int errMsgId,
                                      CharSequence errString) {
//        Toast.makeText(appContext,
//                "Authentication error\n" + errString,
//                Toast.LENGTH_LONG).show();
    }

    @Override
    public void onAuthenticationHelp(int helpMsgId,
                                     CharSequence helpString) {
        Toast.makeText(appContext,
                "Authentication help\n" + helpString,
                Toast.LENGTH_LONG).show();
    }

    @Override
    public void onAuthenticationFailed() {
//        Toast.makeText(appContext,
//                "Authentication failed.",
//                Toast.LENGTH_LONG).show();
        mCallback.onError();
    }

    @Override
    public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult result) {
        if (!AppSharedPref.isCustomerFingerEnable(appContext))
            AppSharedPref.setCustomerFingerEnable(appContext, true);
        mCallback.onAuthenticated();
    }

    public interface Callback {

        void onAuthenticated();

        void onError();
    }


}