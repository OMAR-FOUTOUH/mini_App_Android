package com.example.foutouh_omar_tp2_exo2;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class RsvpActivity extends AppCompatActivity {

    TextView textDisp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rsvp);



        textDisp=(TextView) findViewById(R.id.Name);

        String name= getIntent().getStringExtra("name");

        String Mode= getIntent().getStringExtra("selectedMode");
        String Texto= "Merci " +name+" vous participerez "+Mode;

        textDisp.setText(Texto);
    }


}