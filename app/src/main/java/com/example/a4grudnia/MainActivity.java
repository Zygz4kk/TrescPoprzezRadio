package com.example.a4grudnia;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private Button dalej;
    RadioGroup radioGroup;
    private TextView textView;
    RadioButton radioButtonA, radioButtonB, radioButtonC, radioButtonD;
    ArrayList<Pytanie> pytania;
    int aktualnePytanie = 0;
    RadioButton[] radioButton;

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
        radioButtonA = findViewById(R.id.radioButton2);
        radioButtonB = findViewById(R.id.radioButton);
        radioButtonC = findViewById(R.id.radioButton3);
        radioButtonD = findViewById(R.id.radioButton4);
        dalej = findViewById(R.id.button);
        textView = findViewById(R.id.textView);
        radioGroup = findViewById(R.id.grupa);
        radioButton = new RadioButton[]{
                radioButtonA,radioButtonB,radioButtonC,radioButtonD

        };
        pytania = new ArrayList<>();
        pytania.add(
                new Pytanie("Na jakim systemie operacyjnym jest zbudowany Android",
                        "Windows","Linux","Mac","od zera", 1)
                );
        pytania.add(
                new Pytanie("Które wersje systemu android były reklamowane najczęściej", "Warzywem", "Owocem", "Ciasteczkiem", "Pluszakiem", 2)
                );
        pytania.add(
                new Pytanie("System android nie może być pisany w języku ", "Cotlin", "Java", "Flutter", "Swift", 3)
        );
        wypelnijWidokPytania(0);
        dalej.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        sprawdzOdpowiedz2();
                        if(aktualnePytanie == pytania.size()-1)
                        {
                            return;
                        }
                        aktualnePytanie++;
                        wypelnijWidokPytania(aktualnePytanie);
                        radioGroup.clearCheck();
                    }
                }
        );
        }
        private void sprawdzOdpowiedz2(){
            Toast.makeText(this, "" +radioGroup.getCheckedRadioButtonId()+""+radioButtonA.getId()+"\n"+R.id.radioButton2, Toast.LENGTH_SHORT).show();
        }
        private void sprawdzOdpowiedz1(){
            int wybranaOdpowiedzId = radioGroup.getCheckedRadioButtonId();
            if (wybranaOdpowiedzId == R.id.radioButton2){
                pytania.get(aktualnePytanie).setIndexUdzielonejOdpowiedzi(0);
            }
            else if (wybranaOdpowiedzId == R.id.radioButton){
                pytania.get(aktualnePytanie).setIndexUdzielonejOdpowiedzi(1);
            }
            else if (wybranaOdpowiedzId == R.id.radioButton3){
                pytania.get(aktualnePytanie).setIndexUdzielonejOdpowiedzi(2);
            }
            else if (wybranaOdpowiedzId == R.id.radioButton4){
                pytania.get(aktualnePytanie).setIndexUdzielonejOdpowiedzi(3);
            }
        }

        private int policzPunkty(){
        int punkty = 0;
            for (Pytanie pytanie:pytania
                 ) {
                if (pytanie.getIndexPoprawnejOdpowiedzi() == pytanie.getIndexUdzielonejOdpowiedzi()){
                    punkty ++;
                }
            }
        return punkty;
        }
        private void wypelnijWidokPytania(int ktorePytanie){
        Pytanie pytanie = pytania.get(ktorePytanie);
        textView.setText(pytanie.getTrescPytania());
        radioButtonA.setText(pytanie.getOdpowiedzi()[0]);
        radioButtonB.setText(pytanie.getOdpowiedzi()[1]);
        radioButtonC.setText(pytanie.getOdpowiedzi()[2]);
        radioButtonD.setText(pytanie.getOdpowiedzi()[3]);
        }
}