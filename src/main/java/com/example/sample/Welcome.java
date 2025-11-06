package com.example.sample;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.tabs.TabLayout;

public class Welcome extends AppCompatActivity {
    FrameLayout frameLayout;
    TabLayout tabLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        frameLayout = findViewById(R.id.framelayout);
        tabLayout = findViewById(R.id.tablayout);

        // Replace all three tabs with custom image views
        int[] tabIcons = {
                R.drawable.foodbackground,  // For tab 0
                R.drawable.burger,     // For tab 1
                R.drawable.bone         // For tab 2
        };

        for (int i = 0; i < tabIcons.length; i++) {
            TabLayout.Tab tab = tabLayout.getTabAt(i);
            if (tab != null) {
                ImageView imageView = new ImageView(this);
                imageView.setImageResource(tabIcons[i]);
                int sizeInDp = 40;
                float scale = getResources().getDisplayMetrics().density;
                int sizeInPx = (int) (sizeInDp * scale + 0.5f);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(sizeInPx, sizeInPx));
                tab.setCustomView(imageView);
            }
        }

        // Load the first fragment by default
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.framelayout, new FirstFragment())
                .addToBackStack(null)
                .commit();

        // Handle tab selection
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                Fragment fragment = null;
                switch (tab.getPosition()) {
                    case 0:
                        fragment = new FirstFragment();
                        break;
                    case 1:
                        fragment = new SecondFragment();
                        break;
                    case 2:
                        fragment = new ThirdFragment();
                        break;
                }

                if (fragment != null) {
                    FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                    transaction.replace(R.id.framelayout, fragment);
                    transaction.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
                    transaction.commit();
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                // Optional
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                // Optional
            }
        });
    }
}
