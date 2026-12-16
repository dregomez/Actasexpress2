
package com.actasexpress;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.text.InputFilter;
import java.net.URLEncoder;

public class MainActivity extends Activity {

    private EditText curpInput;
    private Spinner tipoActa;

    private static final String WHATSAPP = "524771268049";

    private static final int AZUL = Color.rgb(15, 39, 68);
    private static final int DORADO = Color.rgb(207, 166, 75);
    private static final int VERDE = Color.rgb(22, 131, 74);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);

        LinearLayout principal = new LinearLayout(this);
        principal.setOrientation(LinearLayout.VERTICAL);
        principal.setPadding(22, 28, 22, 25);
        principal.setBackgroundColor(Color.rgb(241, 245, 249));

        scroll.addView(principal);

        // ENCABEZADO
        LinearLayout encabezado = new LinearLayout(this);
        encabezado.setOrientation(LinearLayout.VERTICAL);
        encabezado.setGravity(Gravity.CENTER);
        encabezado.setPadding(20, 28, 20, 30);
        encabezado.setBackground(rounded(AZUL, 22));

        SunEmblem emblema = new SunEmblem(this);
        encabezado.addView(emblema,
            new LinearLayout.LayoutParams(dp(125), dp(125)));

        TextView titulo = new TextView(this);
        titulo.setText("ACTAS EXPRESS");
        titulo.setTextSize(27);
        titulo.setTypeface(null, Typeface.BOLD);
        titulo.setTextColor(DORADO);
        titulo.setGravity(Gravity.CENTER);
        titulo.setPadding(0, 16, 0, 5);
        encabezado.addView(titulo);

        TextView subtitulo = new TextView(this);
        subtitulo.setText("Tus documentos, más fácil.");
        subtitulo.setTextSize(18);
        subtitulo.setTextColor(Color.WHITE);
        subtitulo.setGravity(Gravity.CENTER);
        encabezado.addView(subtitulo);

        TextView descripcion = new TextView(this);
        descripcion.setText(
            "Solicita tu acta de manera sencilla y rápida."
        );
        descripcion.setTextSize(14);
        descripcion.setTextColor(Color.LTGRAY);
        descripcion.setGravity(Gravity.CENTER);
        descripcion.setPadding(0, 12, 0, 0);
        encabezado.addView(descripcion);

        principal.addView(encabezado);

        // TARJETA DE SOLICITUD
        LinearLayout tarjeta = new LinearLayout(this);
        tarjeta.setOrientation(LinearLayout.VERTICAL);
        tarjeta.setPadding(22, 25, 22, 25);
        tarjeta.setBackground(rounded(Color.WHITE, 18));

        LinearLayout.LayoutParams tarjetaParams =
            new LinearLayout.LayoutParams(
                -1, -2
            );
        tarjetaParams.topMargin = dp(22);

        principal.addView(tarjeta, tarjetaParams);

        TextView solicitud = new TextView(this);
        solicitud.setText("Solicitar un acta");
        solicitud.setTextSize(22);
        solicitud.setTypeface(null, Typeface.BOLD);
        solicitud.setTextColor(AZUL);
        tarjeta.addView(solicitud);

        TextView instruccion = new TextView(this);
        instruccion.setText(
            "Selecciona el documento que necesitas."
        );
        instruccion.setTextSize(14);
        instruccion.setTextColor(Color.DKGRAY);
        instruccion.setPadding(0, 10, 0, 20);
        tarjeta.addView(instruccion);

        TextView etiquetaTipo = new TextView(this);
        etiquetaTipo.setText("Tipo de acta:");
        etiquetaTipo.setTextSize(16);
        etiquetaTipo.setTypeface(null, Typeface.BOLD);
        etiquetaTipo.setTextColor(AZUL);
        tarjeta.addView(etiquetaTipo);

        tipoActa = new Spinner(this);

        String[] opciones = {
            "Selecciona un tipo de acta",
            "Acta de nacimiento",
            "Acta de matrimonio",
            "Acta de defunción",
            "Acta de divorcio"
        };

        ArrayAdapter<String> adaptador =
            new ArrayAdapter<>(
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
        etiquetaCurp.setTypeface(null, Typeface.BOLD);
        etiquetaCurp.setTextColor(AZUL);
        etiquetaCurp.setPadding(0, 22, 0, 8);
        tarjeta.addView(etiquetaCurp);

        curpInput = new EditText(this);
        curpInput.setHint("Escribe tu CURP");
        curpInput.setSingleLine(true);
        curpInput.setTextSize(16);
        curpInput.setInputType(
            android.text.InputType.TYPE_CLASS_TEXT |
            android.text.InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS |
            android.text.InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
        );

        curpInput.setFilters(new InputFilter[]{
            new InputFilter.LengthFilter(18)
        });

        curpInput.setPadding(dp(12), dp(12), dp(12), dp(12));
        curpInput.setBackground(rounded(
            Color.rgb(245, 247, 250), 10
        ));

        tarjeta.addView(curpInput);

        Button enviar = new Button(this);
        enviar.setText("ENVIAR SOLICITUD");
        enviar.setTextColor(Color.WHITE);
        enviar.setTextSize(15);
        enviar.setTypeface(null, Typeface.BOLD);
        enviar.setAllCaps(false);
        enviar.setBackgroundTintList(
            ColorStateList.valueOf(VERDE)
        );

        LinearLayout.LayoutParams botonParams =
            new LinearLayout.LayoutParams(-1, dp(55));

        botonParams.topMargin = dp(25);
        tarjeta.addView(enviar, botonParams);

        enviar.setOnClickListener(v -> enviarWhatsApp());

        TextView privacidad = new TextView(this);
        privacidad.setText(
            "Tu solicitud se prepara para enviarse por WhatsApp."
        );
        privacidad.setTextSize(12);
        privacidad.setTextColor(Color.GRAY);
        privacidad.setGravity(Gravity.CENTER);
        privacidad.setPadding(0, 18, 0, 0);
        tarjeta.addView(privacidad);

        TextView pie = new TextView(this);
        pie.setText(
            "ACTAS EXPRESS\nAtención personalizada"
        );
        pie.setTextColor(Color.GRAY);
        pie.setGravity(Gravity.CENTER);
        pie.setTextSize(12);
        pie.setPadding(0, 25, 0, 0);
        principal.addView(pie);

        setContentView(scroll);
    }

    private void enviarWhatsApp() {

        String curp = curpInput.getText()
            .toString().trim().toUpperCase();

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

    getSharedPreferences("ActasExpress", MODE_PRIVATE)
        .edit()
        .putString("documento_pendiente", documento)
        .apply();

    String url = "https://wa.me/" + WHATSAPP
        + "?text=" + URLEncoder.encode(curp, "UTF-8");

    Intent intent = new Intent(
        Intent.ACTION_VIEW,
        Uri.parse(url)
    );

    startActivity(intent);

} catch (Exception e) {
    getSharedPreferences("ActasExpress", MODE_PRIVATE)
        .edit()
        .remove("documento_pendiente")
        .apply();

    Toast.makeText(this,
        "No se pudo abrir WhatsApp",
        Toast.LENGTH_LONG).show();
}
}


@Override
protected void onResume() {
    super.onResume();

    android.content.SharedPreferences prefs =
        getSharedPreferences("ActasExpress", MODE_PRIVATE);

    String documento =
        prefs.getString("documento_pendiente", null);

    if (documento != null) {

        prefs.edit()
            .remove("documento_pendiente")
            .apply();

        try {
            String url = "https://wa.me/" + WHATSAPP
                + "?text=" + URLEncoder.encode(documento, "UTF-8");

            Intent intent = new Intent(
                Intent.ACTION_VIEW,
                Uri.parse(url)
            );

            startActivity(intent);

        } catch (Exception e) {
            Toast.makeText(this,
                "No se pudo abrir el segundo mensaje",
                Toast.LENGTH_LONG).show();
        }
    }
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

    private GradientDrawable rounded(int color, int radio) {
        GradientDrawable fondo = new GradientDrawable();
        fondo.setColor(color);
        fondo.setCornerRadius(dp(radio));
        return fondo;
    }

    private int dp(int valor) {
        return (int) (valor *
            getResources().getDisplayMetrics().density + 0.5f);
    }

    // EMBLEMA GEOMETRICO ORIGINAL
    public class SunEmblem extends View {

        private Paint pincel = new Paint(Paint.ANTI_ALIAS_FLAG);

        public SunEmblem(Activity context) {
            super(context);
            setContentDescription(
                "Emblema geométrico mexicano de inspiración solar"
            );
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            float cx = getWidth() / 2f;
            float cy = getHeight() / 2f;
            float r = Math.min(getWidth(), getHeight()) * 0.44f;

            pincel.setStyle(Paint.Style.STROKE);
            pincel.setStrokeWidth(3);
            pincel.setColor(DORADO);

            canvas.drawCircle(cx, cy, r, pincel);
            canvas.drawCircle(cx, cy, r * 0.82f, pincel);
            canvas.drawCircle(cx, cy, r * 0.48f, pincel);

            pincel.setStyle(Paint.Style.FILL);

            for (int i = 0; i < 16; i++) {
                canvas.save();
                canvas.rotate(i * 22.5f, cx, cy);

                Path rayo = new Path();
                rayo.moveTo(cx, cy - r * 0.58f);
                rayo.lineTo(cx - r * 0.09f, cy - r * 0.79f);
                rayo.lineTo(cx + r * 0.09f, cy - r * 0.79f);
                rayo.close();

                pincel.setColor(DORADO);
                canvas.drawPath(rayo, pincel);
                canvas.restore();
            }

            Path centro = new Path();
            centro.moveTo(cx, cy - r * 0.39f);
            centro.lineTo(cx + r * 0.28f, cy);
            centro.lineTo(cx, cy + r * 0.39f);
            centro.lineTo(cx - r * 0.28f, cy);
            centro.close();

            pincel.setColor(DORADO);
            canvas.drawPath(centro, pincel);

            pincel.setColor(AZUL);
            canvas.drawCircle(cx, cy, r * 0.13f, pincel);

            pincel.setStyle(Paint.Style.STROKE);
            pincel.setStrokeWidth(2);
            pincel.setColor(DORADO);
            canvas.drawCircle(cx, cy, r * 0.13f, pincel);
            pincel.setStyle(Paint.Style.FILL);
        }
    }
}
