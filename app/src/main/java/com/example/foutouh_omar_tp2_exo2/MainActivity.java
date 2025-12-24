package com.example.foutouh_omar_tp2_exo2;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText name;
    Button submit;

    RadioGroup Radiogr;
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
        name= (EditText) findViewById(R.id.Name);


        Radiogr=findViewById(R.id.radio_group_options);
        submit=(Button) findViewById(R.id.button_submit);

        submit.setOnClickListener(onSubmit);

    }
    View.OnClickListener onSubmit=new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            int selectedId= Radiogr.getCheckedRadioButtonId();
            String nom=name.getText().toString().trim();

            if (nom.isEmpty()){
                name.setBackgroundColor(Color.parseColor("#b00707"));

                Toast.makeText(MainActivity.this,"Nom requis", Toast.LENGTH_LONG).show();

            }
            else{
                if (selectedId!=-1){
                    RadioButton checked=findViewById(selectedId);
                    String selectedMode=checked.getText().toString();

                    Intent intent=new Intent(MainActivity.this, RsvpActivity.class);
                    intent.putExtra("name",nom);
                    intent.putExtra("selectedMode",selectedMode);
                    startActivity(intent);
                }
                else{
                    Toast.makeText(MainActivity.this,"Selectionner un mode est oblegatoire", Toast.LENGTH_LONG).show();

                }


            }
        }
    };
}