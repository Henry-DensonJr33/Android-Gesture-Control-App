package com.project.smarthome;



import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    String[] gestures = {
            "Select", "LightOn", "LightOff", "FanOn", "FanOff", "IncreaseFanSpeed", "DecreaseFanSpeed", "SetThermo", "Num0", "Num1", "Num2", "Num3", "Num4", "Num5", "Num6", "Num7", "Num8", "Num9"
    };
    private boolean userIsInteracting = false;

    @Override
    public void onUserInteraction() {
        super.onUserInteraction();
        userIsInteracting = true;
        Log.d("YourActivity", "User interaction detected");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final Spinner gestureSpinner = findViewById(R.id.gestureSpinner);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, gestures);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        gestureSpinner.setAdapter(adapter);

        gestureSpinner.setOnTouchListener(new View.OnTouchListener() {
            @SuppressLint("ClickableViewAccessibility")
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == MotionEvent.ACTION_DOWN) {
                    userIsInteracting = true;
                    Log.d("MainActivity", "Spinner touched, userIsInteracting set to true");
                }
                return false;
            }
        });

        gestureSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (!userIsInteracting) {
                    return;
                }
                String selectedGesture = parent.getItemAtPosition(position).toString();
                Log.d("MainActivity", "Selected gesture from spinner: " + selectedGesture);
                int resourceId = getVideoResourceId(selectedGesture);
                Log.d("MainActivity", "Selected video resource ID: " + resourceId);

                if (resourceId != 1) {
                    Intent intent = new Intent(MainActivity.this, GestureActivity.class);
                    intent.putExtra("videoResourceId", resourceId);
                    startActivity(intent);
                } else {
                    Toast.makeText(MainActivity.this, "Video resource not found for the gesture", Toast.LENGTH_SHORT).show();
                }
                userIsInteracting = false;
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
    }
    private int getVideoResourceId(String selectedGesture) {
        int resourceId;
        switch (selectedGesture) {
            case "LightOn":
                resourceId = R.raw.light_on_practice_3_denson_jr;
                break;
            case "LightOff":
                resourceId = R.raw.light_off_practice_2_denson_jr;
                break;
            case "FanOn":
                resourceId = R.raw.fan_on_practice_1_denson_jr;
                break;
            case "FanOff":
                resourceId = R.raw.fan_off_practice_2_denson_jr;
                break;
            case "IncreaseFanSpeed":
                resourceId = R.raw.increase_fan_speed_practice_2_denson_jr;
                break;
            case "DecreaseFanSpeed":
                resourceId = R.raw.decrease_fan_speed_practice_1_denson_jr;
                break;
            case "SetThermo":
                resourceId = R.raw.set_thermo_practice_1_denson_jr;
                break;
            case "Num0":
                resourceId = R.raw.num0_practice_2_denson_jr;
                break;
            case "Num1":
                resourceId = R.raw.num1_practice_1_denson_jr;
                break;
            case "Num2":
                resourceId = R.raw.num2_practice_3_denson_jr;
                break;
            case "Num3":
                resourceId = R.raw.num3_practice_3_denson_jr;
                break;
            case "Num4":
                resourceId = R.raw.num4_practice_1_denson_jr;
                break;
            case "Num5":
                resourceId = R.raw.num5_practice_2_denson_jr;
                break;
            case "Num6":
                resourceId = R.raw.num6_practice_3_denson_jr;
                break;
            case "Num7":
                resourceId = R.raw.num7_practice_3_denson_jr;
                break;
            case "Num8":
                resourceId = R.raw.num8_practice_2_denson_jr;
                break;
            case "Num9":
                resourceId = R.raw.num9_practice_1_denson_jr;
                break;
            default:
                Log.e("MainActivity", "No video resource found for gesture: " + selectedGesture);
                resourceId = -1;
                break;
        }
        Log.d("MainActivity", "Gesture: " + selectedGesture + ", Resource ID: " + resourceId);
        return resourceId;
    }
}