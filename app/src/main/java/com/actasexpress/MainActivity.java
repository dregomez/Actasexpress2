
package com.actasexpress;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.content.Intent;
import android.net.Uri;
import java.net.URLEncoder;

public class MainActivity extends Activity {

    private EditText curpInput;

    private static final String WHATSAPP = "524771268049";
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(35, 60, 35, 35);
        layout.setGravity(Gravity.CENTER_HORIZONTAL);
        layout.setBackgroundColor(Color.WHITE);

        TextView titulo = new TextView(this);
        titulo.setText("ACTAS EXPRESS");
        titulo.setTextSize(28);
        titulo.setTextColor(Color.rgb(20, 65, 110));
        titulo.setGravity(Gravity.CENTER);
        layout.addView(titulo);

        TextView subtitulo = new TextView(this);
        subtitulo.setText("Solicita tus documentos fácilmente");
        subtitulo.setTextSize(16);
        subtitulo.setPadding(0, 20, 0, 30);
        layout.addView(subtitulo);

        TextView etiqueta = new TextView(this);
        etiqueta.setText("Ingresa tu CURP:");
        etiqueta.setTextSize(17);
        layout.addView(etiqueta);

        curpInput = new EditText(this);
        curpInput.setHint("Escribe tu CURP");
        curpInput.setSingleLine(true);
        curpInput.setInputType(4096);
        curpInput.setFilters(new android.text.InputFilter[]{
            new android.text.InputFilter.LengthFilter(18)
        });
        layout.addView(curpInput);

        Button enviar = new Button(this);
        enviar.setText("ENVIAR SOLICITUD");
        layout.addView(enviar);

        enviar.setOnClickListener(v -> enviarWhatsApp());

        setContentView(layout);
    }

    private void enviarWhatsApp() {
        String curp = curpInput.getText().toString()
                .trim().toUpperCase();

        if (!curp.matches("[A-Z0-9]{18}")) {
            Toast.makeText(this,
                    "Verifica que tu CURP tenga 18 caracteres",
                    Toast.LENGTH_LONG).show();
            return;
        }

        if (WHATSAPP.contains("AQUI")) {
            Toast.makeText(this,
                    "Falta configurar el WhatsApp",
                    Toast.LENGTH_LONG).show();
            return;
        }

        try {
            String mensaje = "Hola, solicito un acta. Mi CURP es: " + curp;
            String url = "https://wa.me/" + WHATSAPP
                    + "?text=" + URLEncoder.encode(mensaje, "UTF-8");

            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse(url));
            startActivity(intent);

        } catch (Exception e) {
            Toast.makeText(this,
                    "No se pudo abrir WhatsApp",
                    Toast.LENGTH_LONG).show();
        }
    }
}
