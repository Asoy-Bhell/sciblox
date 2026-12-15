package com.sciblox.learning;

import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Color;
import android.view.View;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name="GameScreen")
public class GameScreenPlugin extends Plugin {
    private void applySystemBars(boolean immersive) {
        View decor = getActivity().getWindow().getDecorView();
        if (immersive) {
            getActivity().getWindow().setStatusBarColor(Color.TRANSPARENT);
            getActivity().getWindow().setNavigationBarColor(Color.TRANSPARENT);
            decor.setSystemUiVisibility(View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                    | View.SYSTEM_UI_FLAG_FULLSCREEN
                    | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                    | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                    | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                    | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        } else {
            decor.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
            getActivity().getWindow().setStatusBarColor(Color.WHITE);
            getActivity().getWindow().setNavigationBarColor(Color.BLACK);
        }
    }

    @PluginMethod public void orient(PluginCall call) {
        boolean landscape="landscape".equals(call.getString("mode","portrait"));
        getActivity().runOnUiThread(()->{
            getActivity().setRequestedOrientation(landscape?ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE:ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
            applySystemBars(landscape);
            call.resolve(new JSObject().put("requested",landscape?"landscape":"portrait"));
        });
    }
    @PluginMethod public void status(PluginCall call) {
        call.resolve(new JSObject().put("requested",getActivity().getRequestedOrientation()).put("landscape",getContext().getResources().getConfiguration().orientation==Configuration.ORIENTATION_LANDSCAPE));
    }
}
