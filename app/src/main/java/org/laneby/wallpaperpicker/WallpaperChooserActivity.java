package org.laneby.wallpaperpicker;

import android.app.DialogFragment;
import android.app.Fragment;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import org.laneby.wallpaperpicker.databinding.WallpaperChooserBinding;

public class WallpaperChooserActivity extends AppCompatActivity {

    private static final String TAG = "wallpaperpicker.WallpaperChooserActivity";
    @Override
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WindowCompat.setDecorFitsSystemWindows(getWindow(), true);

        WallpaperChooserBinding binding = WallpaperChooserBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Fragment fragmentView =
                getFragmentManager().findFragmentById(R.id.wallpaper_chooser_fragment);
        // TODO: The following code is currently not exercised. Leaving it here in case it
        // needs to be revived again.
        if (fragmentView == null) {
            /* When the screen is XLarge, the fragment is not included in the layout, so show it
             * as a dialog
             */
            DialogFragment fragment = WallpaperChooserDialogFragment.newInstance();
            fragment.show(getFragmentManager(), "dialog");
        }
    }
}