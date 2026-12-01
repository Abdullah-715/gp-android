package com.gp.customer.helper;

import android.app.Activity;
import android.app.Application;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.gp.customer.R;

/**
 * Android 15+ forces edge-to-edge for apps targeting SDK 35+, so content is drawn behind the
 * status bar and the navigation bar (gesture handle or 3-button bar).
 * <p>
 * This handler applies to every activity in the app: it pads the window's root view by the
 * real system-bar / cutout / keyboard insets reported by the device, and paints the areas
 * behind the bars with the app colors so the screens look like they did before.
 */
public class SystemBarsInsetsHandler implements Application.ActivityLifecycleCallbacks {

    private static final int TAG_KEY = R.id.system_bars_insets_applied;

    public static void register(Application application) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            application.registerActivityLifecycleCallbacks(new SystemBarsInsetsHandler());
        }
    }

    @Override
    public void onActivityPostCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {
        apply(activity);
    }

    @Override
    public void onActivityStarted(@NonNull Activity activity) {
        // In case the activity set its content view after onCreate.
        apply(activity);
    }

    private void apply(Activity activity) {
        Window window = activity.getWindow();
        if (window == null || window.isFloating()) {
            return; // dialogs are not drawn edge-to-edge
        }
        ViewGroup decor = (ViewGroup) window.getDecorView();
        if (decor.getChildCount() == 0) {
            return;
        }
        // Root of the window content (includes the action bar if the theme has one).
        View root = decor.getChildAt(0);
        if (Boolean.TRUE.equals(root.getTag(TAG_KEY))) {
            return;
        }
        root.setTag(TAG_KEY, true);

        int topColor = resolveStatusBarColor(activity);
        int bottomColor = ContextCompat.getColor(activity, R.color.browser_actions_bg_grey);

        final BarsBackgroundDrawable bars = new BarsBackgroundDrawable(topColor, bottomColor);
        Drawable existing = root.getBackground();
        root.setBackground(existing == null ? bars : new LayerDrawable(new Drawable[]{existing, bars}));

        window.setNavigationBarContrastEnforced(false);
        WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(window, decor);
        controller.setAppearanceLightStatusBars(isLight(topColor));
        controller.setAppearanceLightNavigationBars(isLight(bottomColor));

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars1 = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            Insets ime = insets.getInsets(WindowInsetsCompat.Type.ime());
            int bottom = Math.max(bars1.bottom, ime.bottom);
            v.setPadding(bars1.left, bars1.top, bars1.right, bottom);
            bars.setInsets(bars1.top, bars1.bottom);
            // Consume so layouts with fitsSystemWindows="true" don't add the padding again.
            return WindowInsetsCompat.CONSUMED;
        });
        ViewCompat.requestApplyInsets(root);
    }

    private static int resolveStatusBarColor(Activity activity) {
        int color = Color.TRANSPARENT;
        TypedArray a = activity.getTheme().obtainStyledAttributes(new int[]{
                android.R.attr.statusBarColor, androidx.appcompat.R.attr.colorPrimaryDark});
        try {
            color = a.getColor(0, Color.TRANSPARENT);
            if (Color.alpha(color) == 0) {
                color = a.getColor(1, Color.TRANSPARENT);
            }
        } finally {
            a.recycle();
        }
        if (Color.alpha(color) == 0) {
            color = ContextCompat.getColor(activity, R.color.colorPrimary);
        }
        return color;
    }

    private static boolean isLight(int color) {
        double luminance = (0.299 * Color.red(color) + 0.587 * Color.green(color)
                + 0.114 * Color.blue(color)) / 255;
        return luminance > 0.6;
    }

    /** Paints only the strip behind the status bar and the strip behind the navigation bar. */
    private static class BarsBackgroundDrawable extends Drawable {
        private final Paint topPaint = new Paint();
        private final Paint bottomPaint = new Paint();
        private int top;
        private int bottom;

        BarsBackgroundDrawable(int topColor, int bottomColor) {
            topPaint.setColor(topColor);
            bottomPaint.setColor(bottomColor);
        }

        void setInsets(int top, int bottom) {
            if (this.top != top || this.bottom != bottom) {
                this.top = top;
                this.bottom = bottom;
                invalidateSelf();
            }
        }

        @Override
        public void draw(@NonNull Canvas canvas) {
            Rect b = getBounds();
            if (top > 0) {
                canvas.drawRect(b.left, b.top, b.right, b.top + top, topPaint);
            }
            if (bottom > 0) {
                canvas.drawRect(b.left, b.bottom - bottom, b.right, b.bottom, bottomPaint);
            }
        }

        @Override
        public void setAlpha(int alpha) {
        }

        @Override
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }

        @Override
        public int getOpacity() {
            return PixelFormat.TRANSLUCENT;
        }
    }

    @Override
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {
    }

    @Override
    public void onActivityResumed(@NonNull Activity activity) {
    }

    @Override
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override
    public void onActivityStopped(@NonNull Activity activity) {
    }

    @Override
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {
    }

    @Override
    public void onActivityDestroyed(@NonNull Activity activity) {
    }
}
