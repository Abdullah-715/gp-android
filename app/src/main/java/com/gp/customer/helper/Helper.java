package com.gp.customer.helper;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;

import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.NestedScrollView;
import androidx.appcompat.app.AppCompatActivity;
import es.dmoral.toasty.Toasty; // ✅ NEW IMPORT

import android.util.Base64;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ScrollView;

import com.gp.customer.ApplicationConstant;
//import com.valdesekamdem.library.mdtoast.MDToast;

import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Created by shubham.agarwal on 12/10/16. @Webkul Software Pvt. Ltd
 */
public class Helper {
    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@" + "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
    public static final String TAG = "Helper";
    private static final String RANDOM_PASSWORD_LETTERS = "abcdefghjklmnopqrstuvwxyzABCDEFGHJKMNOPQRSTUVWXYZ1234567890";
    private static final String RANDOM_PASSWORD_NUMBERS = "1234567890";
    private static final String RANDOM_PASSWORD_SPECIAL_CHARACTER = "!@#$%^&*_=+-/";
//    private static MDToast mdToast;
//    private static MDToast mdToastSuccess;

//    @SuppressWarnings("unused")
//    public static View darkLine(Context context) {
//        View lineView = new View(context);
//        lineView.setBackgroundColor(ContextCompat.getColor(context.getApplicationContext(), R.color.background_color));
//        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 1);
//        layoutParams.setMargins(0, 10, 0, 10);
//        lineView.setLayoutParams(layoutParams);
//        return lineView;
//    }
//
//    @SuppressWarnings("unused")
//    public static View lineLight(Context context) {
//        View lineView = new View(context);
//        lineView.setBackgroundColor(ContextCompat.getColor(context.getApplicationContext(), R.color.background_color));
//        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 1);
//        layoutParams.setMargins(0, 10, 0, 10);
//        lineView.setLayoutParams(layoutParams);
//        return lineView;
//    }
//
//    @SuppressWarnings("unused")
//    @Deprecated
//    public static int getScreenWidth(Activity activity) {
//        Display display = activity.getWindowManager().getDefaultDisplay();
//        Point size = new Point();
//        display.getSize(size);
//        return size.x;
//    }
//
//    public static int getScreenWidth() {
//        DisplayMetrics metrics = Resources.getSystem().getDisplayMetrics();
//        return metrics.widthPixels;
//    }


//    @SuppressWarnings("unused")
//    @Deprecated
//    public static Toast getToast(Activity activity, String message, int duration) {
//        LayoutInflater inflater = activity.getLayoutInflater();
//        View layout = inflater.inflate(R.layout.custom_toast_layout, (ViewGroup) activity.findViewById(R.id.toast_layout_root));
//        TextView text = (TextView) layout.findViewById(R.id.message_tv);
//        text.setText(message);
//        Toast toast = new Toast(activity.getApplicationContext());
//        toast.setGravity(Gravity.CENTER, 0, 0);
//        toast.setDuration(duration);
//        toast.setView(layout);
//        return toast;
//    }
//
//    @SuppressWarnings("unused")
//    public static Toast getToast(Context context, ViewGroup toastLayout, String message, int duration) {
//        LayoutInflater inflater = LayoutInflater.from(context);
//        View layout = inflater.inflate(R.layout.custom_toast_layout, toastLayout);
//        TextView text = (TextView) layout.findViewById(R.id.message_tv);
//        text.setText(message);
//        Toast toast = new Toast(context.getApplicationContext());
//        toast.setGravity(Gravity.CENTER, 0, 0);
//        toast.setDuration(duration);
//        toast.setView(layout);
//        return toast;
//    }


    @SuppressWarnings("unused")
//    public static void loadSharedPrefs(Context context, String... prefs) {
//
//        // Define default return values. These should not display, but are needed
//        final String STRING_ERROR = "error!";
//        final Integer INT_ERROR = -1;
//        // ...
//        final Set<String> SET_ERROR = new HashSet<>(1);
//
//        // Add an item to the set
//        SET_ERROR.add("Set Error!");
//
//        // Loop through the Shared Prefs
//        Log.i("Loading Shared Prefs", "-----------------------------------");
//        Log.i("------------------", "-------------------------------------");
//
//        for (String pref_name : prefs) {
//
//            SharedPreferences preference = context.getSharedPreferences(pref_name, MODE_PRIVATE);
//            Map<String, ?> prefMap = preference.getAll();
//
//            Object prefObj;
//            Object prefValue = null;
//
//            for (String key : prefMap.keySet()) {
//
//                prefObj = prefMap.get(key);
//
//                if (prefObj instanceof String) prefValue = preference.getString(key, STRING_ERROR);
//                if (prefObj instanceof Integer) prefValue = preference.getInt(key, INT_ERROR);
//                // ...
//                if (prefObj instanceof Set) prefValue = preference.getStringSet(key, SET_ERROR);
//
//                Log.i(String.format("Shared Preference : %s - %s", pref_name, key),
//                        String.valueOf(prefValue));
//
//            }
//
//            Log.i("------------------", "-------------------------------------");
//
//        }
//
//        Log.i("Loaded Shared Prefs", "------------------------------------");
//
//    }
//
//
//    public static void hideKeyboard(Activity activity) {
//        try {
//            InputMethodManager inputManager = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
//            //noinspection ConstantConditions
//            if (activity.getCurrentFocus().getWindowToken() != null)
//                inputManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    public static void hideKeyboard(Context context) {
//        if (context instanceof Activity) {
//            hideKeyboard((Activity) context);
//        }
//    }
//
//    @SuppressWarnings("unused")
//    public static boolean isEmulator() {
//        return Build.FINGERPRINT.startsWith("generic")
//                || Build.FINGERPRINT.startsWith("unknown")
//                || Build.MODEL.contains("google_sdk")
//                || Build.MODEL.contains("Emulator")
//                || Build.MODEL.contains("Android SDK built for x86")
//                || Build.MANUFACTURER.contains("Genymotion")
//                || (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"))
//                || "google_sdk".equals(Build.PRODUCT);
//    }
//
//    @SuppressWarnings("unused")
//    public static void setSpinnerError(Context context, Spinner spinner, String errorString, boolean isPerformClick) {
//        View selectedView = spinner.getSelectedView();
//        if (selectedView != null && selectedView instanceof TextView) {
//            spinner.requestFocus();
//            TextView selectedTextView = (TextView) selectedView;
//            selectedTextView.setError(context.getString(R.string.error));
//            selectedTextView.setTextColor(Color.RED);
//            selectedTextView.setText(errorString);
//            if (isPerformClick) {
//                spinner.performClick();
//            }
//        }
//    }

//    public static void setBadgeCount(Context context, LayerDrawable icon, int cartCount) {
//        BadgeDrawable badge;
//        // Reuse drawable if possible
//        Drawable reuse = icon.findDrawableByLayerId(R.id.ic_menu_badge);
//        if (reuse != null && reuse instanceof BadgeDrawable) {
//            badge = (BadgeDrawable) reuse;
//        } else {
//            badge = new BadgeDrawable(context);
//        }
//        badge.setCount(String.valueOf(cartCount));
//        icon.mutate();
//        icon.setDrawableByLayerId(R.id.ic_menu_badge, badge);
//    }

    public static int getScreenWidth(Context context) {
        Display display = ((AppCompatActivity) context).getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        return size.x;
    }

    public static void hideSoftKeyboard(Activity activity) {
        InputMethodManager inputMethodManager =
                (InputMethodManager) activity.getSystemService(
                        Activity.INPUT_METHOD_SERVICE);
        inputMethodManager.hideSoftInputFromWindow(
                activity.getCurrentFocus().getWindowToken(), 0);
    }

    public static void deleteWalletCartData(Context mContext) {
        AppSharedPref.setCartCount(mContext, "0");
    }

    public static void showSuccessToast(Context context, String msg) {
        Toasty.success(context, msg, Toasty.LENGTH_SHORT, true).show();
    }

    public static void showErrorToast(Context context, String msg) {
        Toasty.error(context, msg, Toasty.LENGTH_SHORT, true).show();
    }

    public static void showWarnningToast(Context context, String msg) {
        Toasty.warning(context, msg, Toasty.LENGTH_SHORT, true).show();
    }
//    public static void showSuccessToast(Context context, String msg) {
//        if (mdToastSuccess == null || mdToastSuccess.getView().getWindowVisibility() != View.VISIBLE) {
//            mdToastSuccess = MDToast.makeText(context, msg, MDToast.LENGTH_SHORT, MDToast.TYPE_SUCCESS);
//            mdToastSuccess.setGravity(Gravity.BOTTOM, 0, 100);
//            mdToastSuccess.show();
//        }
//    }

//    public static void showErrorToast(Context context, String msg) {
//        if (mdToast == null || mdToast.getView().getWindowVisibility() != View.VISIBLE) {
//            mdToast = MDToast.makeText(context, msg, MDToast.LENGTH_SHORT, MDToast.TYPE_ERROR);
//            mdToast.setGravity(Gravity.BOTTOM, 0, 100);
//            mdToast.show();
//        }
//    }
//
//    public static void showWarnningToast(Context context, String msg) {
//        if (mdToast == null || mdToast.getView().getWindowVisibility() != View.VISIBLE) {
//            mdToast = MDToast.makeText(context, msg, MDToast.LENGTH_SHORT, MDToast.TYPE_WARNING);
//            mdToast.setGravity(Gravity.BOTTOM, 0, 100);
//            mdToast.show();
//        }
//    }

    public static String formatDate(String dataFormat, int year, int month, int day) {

        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(0);
        cal.set(year, month, day);
        Date date = cal.getTime();
//        SimpleDateFormat sdf = new SimpleDateFormat("dd/MMM/yyyy");
        SimpleDateFormat sdf = new SimpleDateFormat(dataFormat, Locale.getDefault());

        return sdf.format(date);
    }

    public static String getAuthToken() {
        byte[] data = new byte[0];
        data = (ApplicationConstant.API_USER_NAME + ":" + ApplicationConstant.API_PASSWORD).getBytes(StandardCharsets.UTF_8);
        return "Basic " + Base64.encodeToString(data, Base64.NO_WRAP);
    }

    public static boolean isListEmpty(List list, int minSize) {
        return list != null && list.size() > minSize;
    }

    public static boolean isStringEmpty(String string) {
        return string == null || string.isEmpty();

    }

    public static String priceFormat(double price) {
        return (new DecimalFormat("#.0#").format(price));

    }

//    public static String getFirstName(Context context) {
//        return getFirstName(AppSharedPref.getCustomerName(context));
//    }
//
//    public static String getFirstName(String fullName) {
//        String firstName = "";
//        try {
//            if (fullName.split("\\w+").length > 1) {
//                firstName = fullName.substring(0, fullName.lastIndexOf(' '));
//            } else {
//                firstName = fullName;
//            }
//        } catch (Exception e) {
//            Log.e(ApplicationConstant.TAG, " getFirstName: " + e.getMessage());
//        }
//        return firstName;
//    }


//    public static String getLastName(Context context) {
//        return getLastName(AppSharedPref.getCustomerName(context));
//    }


//    public static String getLastName(String fullName) {
//        String lastName = "";
//        try {
//            if (fullName.split("\\w+").length > 1) {
//                lastName = fullName.substring(fullName.lastIndexOf(" ") + 1);
//            }
//        } catch (Exception e) {
//            Log.e(ApplicationConstant.TAG, " getLastName: " + e.getMessage());
//        }
//        return lastName;
//    }

//    public static void showKeyboard(View view) {
//        if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.GINGERBREAD_MR1 && view.hasFocus()) {
//            view.clearFocus();
//        }
//        view.requestFocus();
//
//        if (!isHardKeyboardAvailable(view)) {
//            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
//            inputMethodManager.showSoftInput(view, 0);
//        }
//    }
//
//    private static boolean isHardKeyboardAvailable(View view) {
//        return view.getContext().getResources().getConfiguration().keyboard != Configuration.KEYBOARD_NOKEYS;
//    }
//
//    public static boolean isVoiceAvailable(Context context) {
//        PackageManager packageManager = context.getPackageManager();
//        List<ResolveInfo> activities = packageManager.queryIntentActivities(new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH), 0);
//        return activities.size() > 0;
//    }
//
//    public static String getRandomPassword() {
//        Random random = new SecureRandom();
//        String pw = "";
//        for (int i = 0; i < 8; i++) {
//            int index = (int) (random.nextDouble() * RANDOM_PASSWORD_LETTERS.length());
//            pw += RANDOM_PASSWORD_LETTERS.substring(index, index + 1);
//        }
//        int indexA = (int) (random.nextDouble() * RANDOM_PASSWORD_NUMBERS.length());
//        pw += RANDOM_PASSWORD_NUMBERS.substring(indexA, indexA + 1);
//        int indexB = (int) (random.nextDouble() * RANDOM_PASSWORD_SPECIAL_CHARACTER.length());
//        pw += RANDOM_PASSWORD_SPECIAL_CHARACTER.substring(indexB, indexB + 1);
//        return pw;
//    }
//
//    public static boolean hasCamera(Context context) {
//        PackageManager pm = context.getPackageManager();
//        if (pm.hasSystemFeature(PackageManager.FEATURE_CAMERA)) {
//            return true;
//        }
//        return false;
//    }
//
//    public static ArrayList<String> getUploadImageOptions(Context context) {
//        ArrayList<String> alertDialogItems = new ArrayList<>();
//        alertDialogItems.add(context.getString(R.string.choose_from_library));
//        if (Helper.hasCamera(context)) {
//            alertDialogItems.add(context.getString(R.string.camera_pick));
//        }
//        alertDialogItems.add(context.getString(android.R.string.cancel));
//        return alertDialogItems;
//    }

    // create own Drawable and set its color

    public static Drawable getDrawable(Context context, int drawableId, int colorId) {
        Drawable mDrawable = context.getResources().getDrawable(drawableId);
        mDrawable.setColorFilter(new
                PorterDuffColorFilter(ContextCompat.getColor(context, colorId), PorterDuff.Mode.SRC_IN));
        return mDrawable;
    }

    public static Drawable getDrawable(Context context, Drawable drawable, int colorId) {
        DrawableCompat.setTint(drawable.mutate(), ContextCompat.getColor(context, colorId));
        return drawable;
    }

    public static void scrollToView(final View scrollView, final View view/*, boolean canScrollOnValidation*/) {
//        if (canScrollOnValidation) {
        view.requestFocus();
        final Rect scrollBounds = new Rect();
        scrollView.getHitRect(scrollBounds);
        if (!view.getLocalVisibleRect(scrollBounds)) {
            new Handler().post(new Runnable() {
                @Override
                public void run() {
                    int toScroll = getRelativeTop(view) - getRelativeTop(scrollView);
                    ((ScrollView) scrollView).smoothScrollTo(0, toScroll - 120);
                }
            });
        }
//        }
//        canScrollOnValidation = false;
    }

    public static int getRelativeTop(View myView) {
        if (myView.getParent() == myView.getRootView()) return myView.getTop();
        else return myView.getTop() + getRelativeTop((View) myView.getParent());
    }

    public static void scrollToBottomView(final NestedScrollView scrollView, final View view) {
        view.requestFocus();
        scrollView.post(new Runnable() {
            @Override
            public void run() {
                scrollView.fullScroll(NestedScrollView.FOCUS_DOWN);
            }
        });
    }

    /*generic toString() for print all the variables of a class*/
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        String newLine = System.getProperty("line.separator");

        result.append(this.getClass().getName());
        result.append(" Object {");
        result.append(newLine);

        //determine fields declared in this class only (no fields of superclass)
        Field[] fields = this.getClass().getDeclaredFields();

        //print field names paired with their values
        for (Field field : fields) {
            result.append("  ");
            try {
                result.append(field.getName());
                result.append(": ");
                //requires access to private field:
                result.append(field.get(this));
            } catch (IllegalAccessException ex) {
                ex.printStackTrace();
            }
            result.append(newLine);
        }
        result.append("}");

        return result.toString();
    }

}
