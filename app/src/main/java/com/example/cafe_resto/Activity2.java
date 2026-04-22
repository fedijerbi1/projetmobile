package com.example.cafe_resto;
import android.widget.Toast ;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Button ;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.RadioGroup ;
import android.widget.Toast;
import android.content.Context;


public class Activity2 extends AppCompatActivity {

    int[] quantities = {0, 0, 0, 0, 0, 0, 0, 0};
    String[] Names = {"Express","Cappuccino","Latte","ColdBrew","Mocha","Croissant","Muffin","Sandwich"} ;

    // Prix de chaque item
    RadioGroup sugar ;
    double[] prices = {2.500, 3.000, 3.200, 3.500, 3.800, 2.000, 1.800, 3.500};
    private TextView text2 ;
    private Button button ;
private TextView text ;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_2);
        // ===== HEADER =====
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

// ===== DRINKS =====

// Espresso
       TextView qtyViews [] = new TextView[]{
                findViewById(R.id.tvEspressoQty),
                findViewById(R.id.tvCappuccinoQty),
                findViewById(R.id.tvLatteQty),
                findViewById(R.id.tvColdBrewQty),
                findViewById(R.id.tvMochaQty),
                findViewById(R.id.tvCroissantQty),
                findViewById(R.id.tvMuffinQty),
                findViewById(R.id.tvSandwichQty)
        };

        // ===== TABLEAU des boutons MINUS =====
        int[] minusIds = {
                R.id.btnEspressoMinus,
                R.id.btnCappuccinoMinus,
                R.id.btnLatteMinus,
                R.id.btnColdBrewMinus,
                R.id.btnMochaMinus,
                R.id.btnCroissantMinus,
                R.id.btnMuffinMinus,
                R.id.btnSandwichMinus
        };

        // ===== TABLEAU des boutons PLUS =====
        int[] plusIds = {
                R.id.btnEspressoPlus,
                R.id.btnCappuccinoPlus,
                R.id.btnLattePlus,
                R.id.btnColdBrewPlus,
                R.id.btnMochaPlus,
                R.id.btnCroissantPlus,
                R.id.btnMuffinPlus,
                R.id.btnSandwichPlus
        };


      RadioGroup radioGroupSugar = findViewById(R.id.radioGroupSugar);

        // UNE SEULE BOUCLE pour tous les boutons
        for (int i = 0; i < minusIds.length; i++) {
            final int index = i; //final erreur sinon Le boucle va tourne une seul fois a la creation

            // Bouton MINUS
            findViewById(minusIds[i]).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    quantities[index] = minus(quantities[index]) ;
                    qtyViews[index].setText(String.valueOf(quantities[index]));
                }
            });

            // Bouton PLUS
            findViewById(plusIds[i]).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    quantities[index] = quantities[index] + 1;
                    qtyViews[index].setText(String.valueOf(quantities[index]));
                }
            });
        }
button = findViewById(R.id.btnConfirm);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (totale(quantities,prices)==0){
                    Toast.makeText(Activity2.this,"Selection ou moins un seul objet ", Toast.LENGTH_LONG).show();
                    return ;
                }

                Intent i2 = new Intent(Activity2.this,Facteur.class );
                double t = totale(quantities,prices) ;
                i2.putExtra("totale",String.valueOf(t));
                i2.putExtra("nom",getIntent().getStringExtra("nom")) ;
                i2.putExtra("facteur",facteur(Names,quantities,prices) ) ;

                i2.putExtra("sugar",GetSugar()) ;
                startActivity(i2);

            }
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
    public int  minus (int Q) {
        if (Q!=0) {
            Q --;
        }
        return Q ; }
    public String facteur(String[] N, int[] Q, double[] P) {

    StringBuilder f = new StringBuilder();

    for (int i = 0; i < Q.length; i++) {
        if (Q[i] != 0) {
            f.append(String.format(
                    "%-12s %2d x %.3f = %.3f DT\n",
                    N[i],       // nom aligné à gauche
                    Q[i],       // quantité
                    P[i],       // prix unitaire
                    Q[i] * P[i] // sous-total
            ));
        }
    }

    return f.toString();

}
public double totale (int[] Q , double[] p) {
        double t = 0  ;
        for (int i=0 ;i<Q.length ; i++) {
            if (Q[i]!=0){
                t += p[i]*Q[i] ;
            }
        }
        return t;

}
private String GetSugar () {
        sugar = findViewById(R.id.radioGroupSugar);
        int id = sugar.getCheckedRadioButtonId() ;
        if (id == R.id.radioNoSugar) return "No Sugar" ;
        else if  (id == R.id.radioExtraSugar) return "Extra Sugar" ;
        else return "Extra Sugar ";
}
}