
package com.actasexpress;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import android.content.Intent;
import android.net.Uri;
import java.net.URLEncoder;

public class MainActivity extends Activity {

    private EditText curpInput;
    private Spinner tipoActa;
    private static final String WHATSAPP = "524771268049";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout principal = new LinearLayout(this);
        principal.setOrientation(LinearLayout.VERTICAL);
        principal.setPadding(35, 45, 35, 35);
        principal.setBackgroundColor(Color.rgb(241, 245, 249));

        ScrollView scroll = new ScrollView(this);
        scroll.addView(principal);

        LinearLayout encabezado = new LinearLayout(this);
        encabezado.setOrientation(LinearLayout.VERTICAL);
        encabezado.setPadding(25, 30, 25, 30);
        encabezado.setBackgroundColor(Color.rgb(18, 54, 91));

        TextView titulo = new TextView(this);
        titulo.setText("▣  ACTAS EXPRESS");
        titulo.setTextSize(25);
        titulo.setTypeface(null, Typeface.BOLD);
        titulo.setTextColor(Color.WHITE);
        encabezado.addView(titulo);

        TextView mensaje = new TextView(this);
        mensaje.setText("Tus documentos, más fácil.");
        mensaje.setTextSize(22);
        mensaje.setTypeface(null, Typeface.BOLD);
        mensaje.setTextColor(Color.WHITE);
        mensaje.setPadding(0, 30, 0, 8);
        encabezado.addView(mensaje);

        TextView descripcion = new TextView(this);
        descripcion.setText("Solicita tu acta de manera sencilla y rápida.");
        descripcion.setTextSize(15);
        descripcion.setTextColor(Color.WHITE);
        encabezado.addView(descripcion);

        principal.addView(encabezado);

        LinearLayout tarjeta = new LinearLayout(this);
        tarjeta.setOrientation(LinearLayout.VERTICAL);
        tarjeta.setPadding(25, 30, 25, 30);
        tarjeta.setBackgroundColor(Color.WHITE);

        TextView solicitud = new TextView(this);
        solicitud.setText("Solicitar un acta");
        solicitud.setTextSize(21);
        solicitud.setTypeface(null, Typeface.BOLD);
        solicitud.setTextColor(Color.rgb(18, 54, 91));
        tarjeta.addView(solicitud);

        TextView instruccion = new TextView(this);
        instruccion.setText("Selecciona el documento que necesitas.");
        instruccion.setTextSize(15);
        instruccion.setTextColor(Color.DKGRAY);
        instruccion.setPadding(0, 12, 0, 15);
        tarjeta.addView(instruccion);

        TextView etiquetaTipo = new TextView(this);
        etiquetaTipo.setText("Tipo de acta:");
        etiquetaTipo.setTextSize(16);
        etiquetaTipo.setTextColor(Color.rgb(18, 54, 91));
        tarjeta.addView(etiquetaTipo);

        tipoActa = new Spinner(this);

        String[] opciones = {
            "Selecciona un tipo de acta",
            "Acta de nacimiento",
            "Acta de matrimonio",
            "Acta de defunción",
            "Acta de divorcio"
        };

        ArrayAdapter<String> adaptador = new ArrayAdapter<>(
            this,
            android.R.layout.simple_spinner_item,
            opciones
        );

        adaptador.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        );

        tipoActa.setAdapter(adaptador);
        tarjeta.addView(tipoActa);

        TextView etiquetaCurp = new TextView(this);
        etiquetaCurp.setText("Ingresa tu CURP:");
        etiquetaCurp.setTextSize(16);
        etiquetaCurp.setTextColor(Color.rgb(18, 54, 91));
        etiquetaCurp.setPadding(0, 20, 0, 5);
        tarjeta.addView(etiquetaCurp);

        curpInput = new EditText(this);
        curpInput.setHint("Escribe tu CURP");
        curpInput.setSingleLine(true);
        curpInput.setTextSize(16);
        curpInput.setInputType(4096);
        curpInput.setFilters(new android.text.InputFilter[]{
            new android.text.InputFilter.LengthFilter(18)
        });
        tarjeta.addView(curpInput);

        Button enviar = new Button(this);
        enviar.setText("ENVIAR SOLICITUD");
        enviar.setTextColor(Color.WHITE);
        enviar.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(
                Color.rgb(22, 131, 74)
            )
        );

        LinearLayout.LayoutParams parametros =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );

        parametros.topMargin = 25;
        tarjeta.addView(enviar, parametros);

        enviar.setOnClickListener(v -> enviarWhatsApp());

        TextView privacidad = new TextView(this);
        privacidad.setText(
            "Tu solicitud se prepara para enviarse por WhatsApp."
        );
        privacidad.setTextSize(12);
        privacidad.setTextColor(Color.GRAY);
        privacidad.setPadding(0, 20, 0, 0);
        tarjeta.addView(privacidad);

        LinearLayout.LayoutParams tarjetaParams =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );

        tarjetaParams.topMargin = 25;
        principal.addView(tarjeta, tarjetaParams);

        TextView pie = new TextView(this);
        pie.setText("ACTAS EXPRESS · Atención personalizada");
        pie.setTextColor(Color.GRAY);
        pie.setGravity(Gravity.CENTER);
        pie.setTextSize(12);
        pie.setPadding(0, 30, 0, 0);
        principal.addView(pie);

        setContentView(scroll);
    }

    private void enviarWhatsApp() {

        String curp = curpInput.getText().toString()
            .trim().toUpperCase();

        if (tipoActa.getSelectedItemPosition() == 0) {
            Toast.makeText(this,
                "Selecciona el tipo de acta",
                Toast.LENGTH_LONG).show();
            return;
        }

        if (!curp.matches("[A-Z0-9]{18}")) {
            Toast.makeText(this,
                "Verifica que tu CURP tenga 18 caracteres",
                Toast.LENGTH_LONG).show();
            return;
        }

        try {
            String documento =
                tipoActa.getSelectedItem().toString();

            String mensaje =
                "Hola, solicito el siguiente documento: "
                + documento
                + ". Mi CURP es: "
                + curp;

            String url = "https://wa.me/" + WHATSAPP
                + "?text=" + URLEncoder.encode(mensaje, "UTF-8");

            Intent intent = new Intent(
                Intent.ACTION_VIEW,
                Uri.parse(url)
            );

            startActivity(intent);

        } catch (Exception e) {
            Toast.makeText(this,
                "No se pudo abrir WhatsApp",
                Toast.LENGTH_LONG).show();
        }
    }
}
