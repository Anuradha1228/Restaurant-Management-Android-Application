package com.code.ashrayrest;

import android.view.View;
import android.view.ViewGroup;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Applies system-bar insets (status bar + navigation bar) so UI never hides
 * behind the device's status bar or gesture-navigation bar.
 *
 * Usage in each Activity after setContentView():
 *   WinInsets.apply(this);
 *
 * For screens with a BottomNavigationView, pass its id:
 *   WinInsets.applyWithBottomNav(this, R.id.bottomNavAdmin);
 */
public final class WinInsets {

    private WinInsets() {}

    /** Pads the root view for status bar (top) and nav bar (bottom). */
    public static void apply(androidx.appcompat.app.AppCompatActivity activity) {
        View root = activity.getWindow().getDecorView().getRootView();
        // Defer to the content view
        View content = activity.findViewById(android.R.id.content);
        if (content == null) return;
        ViewCompat.setOnApplyWindowInsetsListener(content, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
    }

    /**
     * Pads the root for status bar only (top), then pads the BottomNavigationView
     * for the navigation bar (bottom) so it sits above the gesture bar.
     */
    public static void applyWithBottomNav(androidx.appcompat.app.AppCompatActivity activity,
                                          int bottomNavId) {
        View content = activity.findViewById(android.R.id.content);
        if (content == null) return;

        ViewCompat.setOnApplyWindowInsetsListener(content, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());

            // Pad entire root for left/right/top (status bar)
            v.setPadding(bars.left, bars.top, bars.right, 0);

            // Pad only the bottom nav for the bottom gesture bar
            View nav = activity.findViewById(bottomNavId);
            if (nav != null) {
                nav.setPadding(
                        nav.getPaddingLeft(),
                        nav.getPaddingTop(),
                        nav.getPaddingRight(),
                        bars.bottom);
                // Grow its height so the tappable area stays the same
                ViewGroup.LayoutParams lp = nav.getLayoutParams();
                if (lp != null) {
                    lp.height = (int) (activity.getResources()
                            .getDimension(R.dimen.bottom_nav_height) + bars.bottom);
                    nav.setLayoutParams(lp);
                }
            } else {
                // Fallback: pad whole root bottom too
                v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            }
            return WindowInsetsCompat.CONSUMED;
        });
    }
}
