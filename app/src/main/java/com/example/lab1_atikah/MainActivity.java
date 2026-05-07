package com.example.lab1_atikah;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView tvMessage;
    Button submitButton;
    EditText etname;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvMessage = (TextView) findViewsById(R.id.textView);
        submitButton = (Button) findViewsById(R.id.button);
        etname = (EditText) findViewById(R.id.editText);

    }

    public void displayText (View view){
        tvMessage.setText("welcome");

        Toast toast = Toast.makeText(context: this, text: "WELCOME", Toast.LENGTH_SHORT);
        toast.show();
    }
}