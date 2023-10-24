package com.gp.customer.utility;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.speech.RecognizerIntent;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

import com.gp.customer.R;
import com.gp.customer.activity.BaseActivity;
import com.gp.customer.view.BadgeDrawable;

import java.util.List;

public class Utils {


    public static void setBadgeCount(Context context, LayerDrawable icon, String count) {

        BadgeDrawable badge;
        // Reuse drawable if possible
        Drawable reuse = icon.findDrawableByLayerId(R.id.ic_badge);
        if (reuse != null && reuse instanceof BadgeDrawable) {
            badge = (BadgeDrawable) reuse;
        } else {
            badge = new BadgeDrawable(context);
        }

        badge.setCount(count);
        icon.mutate();
        icon.setDrawableByLayerId(R.id.ic_badge, badge);
    }

    public static boolean isVoiceAvailable(Context context) {
        PackageManager packageManager = context.getPackageManager();
        List<ResolveInfo> activities = packageManager.queryIntentActivities(new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH), 0);
        return activities.size() > 0;
    }

    public static String initCapitalize(final String line) {
        return Character.toUpperCase(line.charAt(0)) + line.substring(1);
    }

    public static int getScreenWidth() {
        DisplayMetrics metrics = Resources.getSystem().getDisplayMetrics();
        return metrics.widthPixels;
    }

    public static void hideKeyboard(Activity activity) {
        try {
            InputMethodManager inputManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
            //noinspection ConstantConditions
            if (activity.getCurrentFocus().getWindowToken() != null)
                inputManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showKeyboard(View view) {
        view.requestFocus();

        if (!isHardKeyboardAvailable(view)) {
            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
            inputMethodManager.showSoftInput(view, 0);
        }
    }

    private static boolean isHardKeyboardAvailable(View view) {
        return view.getContext().getResources().getConfiguration().keyboard != Configuration.KEYBOARD_NOKEYS;
    }


//    public  String getSessionId(HttpTransportSE ht, SharedPreferences configShared){
//
//		NAMESPACE = configShared.getString("NAMESPACE", "login");
//		URL = configShared.getString("URL", "");
//		soapUserName = configShared.getString("soapUserName", "");
//		soapPassword = configShared.getString("soapPassword", "");
//		try {
//    	SoapObject soapLoginRequest = new SoapObject(NAMESPACE, "login");
//		soapLoginRequest.addProperty("username", soapUserName);
//		soapLoginRequest.addProperty("apiKey", soapPassword);
//		SoapSerializationEnvelope envelope = getSoapSerializationEnvelope(soapLoginRequest);
//		while (true) {
//			try {
//				ht.call(NAMESPACE, envelope);
//				break;
//			} catch (IOException ex) {
//				ex.printStackTrace();
//			}
//		}
//		response = (Object) envelope.getResponse();
//		String session_id = response.toString();
//		return session_id;
//		}
//		catch(Exception ex){
//			ex.printStackTrace();
//			return "no";
//			}
//    }
//
//    private final SoapSerializationEnvelope getSoapSerializationEnvelope(SoapObject request) {
//	    SoapSerializationEnvelope envelope = new SoapSerializationEnvelope(SoapEnvelope.VER11);
//	    envelope.dotNet = false;
//	    envelope.xsd = SoapSerializationEnvelope.XSD;
//	    envelope.enc = SoapSerializationEnvelope.ENC;
//	    envelope.setOutputSoapObject(request);
//	    return envelope;
//	}

    public static boolean isPackageExisted(String targetPackage, Context context) {
        PackageManager pm = context.getPackageManager();
        try {
            PackageInfo info = pm.getPackageInfo(targetPackage, PackageManager.GET_META_DATA);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            BaseActivity.trackerObject.trackException(e, context);
            return false;
        }
        return true;
    }

    public static int getRandomDarkColor() {
        return Color.argb(255, (int) (Math.floor(Math.random() * 128) + 50), (int) (Math.floor(Math.random() * 128) + 50), (int) (Math.floor(Math
                .random() * 128) + 50));
    }

}





