package com.example.uriya_hofesh_1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    TextView tv;
    Button btn;
    Random random;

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
        ArrayList<String> inspirationalSentences = new ArrayList<>();
        inspirationalSentences.add("Believe in yourself and all that you are.");
        inspirationalSentences.add("Success is not final, failure is not fatal: It is the courage to continue that counts.");
        inspirationalSentences.add("Don't watch the clock; do what it does. Keep going.");
        inspirationalSentences.add("Hardships often prepare ordinary people for an extraordinary destiny.");
        inspirationalSentences.add("Start where you are. Use what you have. Do what you can.");
        random = new Random();
        tv = findViewById(R.id.textView);
        btn = findViewById(R.id.button);
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int index = random.nextInt(inspirationalSentences.size());
                String randomQuote = inspirationalSentences.get(index);
                tv.setText(randomQuote);
            }
        });
    }
}