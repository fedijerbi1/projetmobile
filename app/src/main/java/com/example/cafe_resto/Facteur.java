package com.example.cafe_resto;



import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent ;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.Toast ;
import android.widget.TextView ;
public class Facteur extends AppCompatActivity {
    RadioGroup radioGroupPayment ;
TextView text ;
TextView totale ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_facteur);
        String name  = getIntent().getStringExtra("nom") ;
        String sugar = getIntent().getStringExtra("sugar") ;
        String f = getIntent().getStringExtra("facteur") ;
        text = findViewById(R.id.facteur) ;
        totale = findViewById(R.id.Total) ;
        String message =getIntent().getStringExtra("totale")+" DT";
         totale.setText(message);

        text.setText(f);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        findViewById(R.id.btnBack).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        findViewById(R.id.ParFacteur).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String receipt = buildReceipt(name, f, sugar, message);
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Facture CaféExpress");
                shareIntent.putExtra(Intent.EXTRA_TEXT, receipt);
                startActivity(Intent.createChooser(shareIntent, "Partager via"));
            }
        });
        findViewById(R.id.btnPayer).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String payment = getPayment();
                Toast.makeText(Facteur.this,
                        "Paiement confirmé par : " + payment + "\n"
                                + "Total : " + message ,
                       Toast.LENGTH_LONG).show();
            }
        });
    }
    private String buildReceipt(String nom, String facteur,
                                String sugar, String totale) {
        return  "================================\n"
                + "        CaféExpress             \n"
                + "================================\n"
                + "Client  : " + nom + "\n"
                + "--------------------------------\n"
                + facteur
                + "--------------------------------\n"
                + "Sucre   : " + sugar + "\n"
                + "--------------------------------\n"
                + "TOTAL   : " + totale + " DT\n"
                + "================================\n"
                + "Merci pour votre commande !";
    }
    private String getPayment() {
        radioGroupPayment = findViewById(R.id.radioGroupPayment);
        int id = radioGroupPayment.getCheckedRadioButtonId();
        if (id == R.id.radioCash)   return "Espèces";
        if (id == R.id.radioOnline) return "Paiement en ligne";
        return "Carte bancaire";
    }
}