package com.example.metasapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    CheckBox cbMeta1, cbMeta2, cbMeta3;
    ProgressBar progressBar;
    TextView tvProgresso;
    Button btnResetar;

    int totalMetas = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cbMeta1 = findViewById(R.id.cbMeta1);
        cbMeta2 = findViewById(R.id.cbMeta2);
        cbMeta3 = findViewById(R.id.cbMeta3);
        progressBar = findViewById(R.id.progressBar);
        tvProgresso = findViewById(R.id.tvProgresso);
        btnResetar = findViewById(R.id.btnResetar);

        cbMeta1.setOnCheckedChangeListener((buttonView, isChecked) -> atualizarProgresso());
        cbMeta2.setOnCheckedChangeListener((buttonView, isChecked) -> atualizarProgresso());
        cbMeta3.setOnCheckedChangeListener((buttonView, isChecked) -> atualizarProgresso());

        // Botão resetar
        btnResetar.setOnClickListener(v -> {
            cbMeta1.setChecked(false);
            cbMeta2.setChecked(false);
            cbMeta3.setChecked(false);
            atualizarProgresso();
        });
    }

    private void atualizarProgresso() {
        int concluido = 0;
        if (cbMeta1.isChecked()) concluido++;
        if (cbMeta2.isChecked()) concluido++;
        if (cbMeta3.isChecked()) concluido++;

        progressBar.setProgress(concluido);
        int percentual =  (concluido * 100)/totalMetas;
        tvProgresso.setText("Progresso: " + percentual + "%");
    }
}
