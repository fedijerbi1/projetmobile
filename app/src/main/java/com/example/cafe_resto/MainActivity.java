package com.example.cafe_resto;
import androidx.appcompat.app.AlertDialog ;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.net.Uri;
import android.widget.Button;
import android.widget.EditText;
import android.widget.AdapterView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout ;
public class MainActivity extends AppCompatActivity {
    String[] names = {
            "Espresso", "Cappuccino", "Latte","Americano",
            "Cold Brew", "Mocha",
            "Croissant",  "Sandwich"
    };

    String[] emojis = {
            "☕", "🍵", "🥛","🫖",
            "🧋", "🍫",
            "🥐", "🧁", "🥪"
    };
    String[] prices = {
            "2.500 DT", "3.000 DT", "3.200 DT","2800 DT",
            "3.500 DT", "3.800 DT",
            "2.000 DT", "3.500 DT"
    };
    String[] descriptions = {
            "Café italien fort préparé en forçant de l'eau chaude à travers du café finement moulu. Goût riche et intense.",
            "Espresso surmonté de mousse de lait chaud. Parfaitement équilibré entre fort et crémeux.",
            "Espresso avec beaucoup de lait chaud. Doux et crémeux — parfait pour les débutants.",
            "Espresso allongé avec de l'eau chaude. Plus doux que l'espresso, moins fort que le café filtre. Idéal pour ceux qui aiment un café long.",
            "Café infusé dans de l'eau froide pendant 12 heures. Goût lisse avec une faible acidité.",
            "Espresso mélangé avec du sirop de chocolat et du lait chaud. Doux et gourmand.",
            "Viennoiserie beurrée fraîchement cuite. Croustillante dehors, moelleuse dedans. Parfaite avec un café.",

            "Sandwich frais avec garniture au choix. Préparé avec du pain artisanal."
    };
    String[] Names = {"Tout", "Boissons Chaudes", "Boissons Froides", "Nourriture"};
    private String name ;
    private Button button;
    private TextView Text ;


    private Spinner sp;
    LinearLayout cardEspresso, cardCappuccino, cardLatte,
            cardAmericano, cardColdBrew, cardMocha, cardCroissant,cardSandwitch;
    private ArrayAdapter<String> adapter;
    private String message ;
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
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                Names
        );
        sp = findViewById(R.id.spinnerCategory);
        int[] cardIds = {
                R.id.cardEspresso,
                R.id.cardCappuccino,
                R.id.cardLatte,
                R.id.cardAmericano,
                R.id.cardColdBrew,
                R.id.cardMocha,
                R.id.cardCroissant,
                R.id.cardSandwitch

        };
        for (int i = 0; i < cardIds.length; i++) {
           final int index = i ; // Boucle Une seul fois On creation (onCreate Bundle () )
            findViewById(cardIds[index]).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    alert(descriptions[index],emojis[index],names[index], prices[index]);

                }
            });
        }

        cardEspresso = findViewById(R.id.cardEspresso);
        cardCappuccino = findViewById(R.id.cardCappuccino);
        cardLatte = findViewById(R.id.cardLatte);
        cardAmericano = findViewById(R.id.cardAmericano);
        cardColdBrew = findViewById(R.id.cardColdBrew);
        cardMocha = findViewById(R.id.cardMocha);
        cardCroissant = findViewById(R.id.cardCroissant);
        cardSandwitch = findViewById(R.id.cardSandwitch) ;
        sp.setAdapter(adapter);
        sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            //Categorie Class par Cat
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                String selected = Names[i];
                switch (selected) {
                    case "Boissons Chaudes":
                        cardEspresso.setVisibility(android.view.View.VISIBLE);
                        cardCappuccino.setVisibility(android.view.View.VISIBLE);
                        cardLatte.setVisibility(android.view.View.VISIBLE);
                        cardAmericano.setVisibility(android.view.View.VISIBLE);
                        cardMocha.setVisibility(android.view.View.VISIBLE);
                        cardColdBrew.setVisibility(android.view.View.GONE);
                        cardCroissant.setVisibility(android.view.View.GONE);
                        cardSandwitch.setVisibility(android.view.View.GONE);

                        break;

                    case "Boissons Froides":
                        cardColdBrew.setVisibility(android.view.View.VISIBLE);
                        cardEspresso.setVisibility(android.view.View.GONE);
                        cardCappuccino.setVisibility(android.view.View.GONE);
                        cardLatte.setVisibility(android.view.View.GONE);
                        cardAmericano.setVisibility(android.view.View.GONE);
                        cardMocha.setVisibility(android.view.View.GONE);
                        cardCroissant.setVisibility(android.view.View.GONE);
                        cardSandwitch.setVisibility(android.view.View.GONE);

                        break;

                    case "Nourriture":
                        cardCroissant.setVisibility(android.view.View.VISIBLE);
                        cardSandwitch.setVisibility(android.view.View.VISIBLE);

                        cardEspresso.setVisibility(android.view.View.GONE);
                        cardCappuccino.setVisibility(android.view.View.GONE);
                        cardLatte.setVisibility(android.view.View.GONE);
                        cardAmericano.setVisibility(android.view.View.GONE);
                        cardColdBrew.setVisibility(android.view.View.GONE);
                        cardMocha.setVisibility(android.view.View.GONE);

                        break;

                    default: // "All"
                        cardEspresso.setVisibility(android.view.View.VISIBLE);
                        cardCappuccino.setVisibility(android.view.View.VISIBLE);
                        cardLatte.setVisibility(android.view.View.VISIBLE);
                        cardAmericano.setVisibility(android.view.View.VISIBLE);
                        cardColdBrew.setVisibility(android.view.View.VISIBLE);
                        cardMocha.setVisibility(android.view.View.VISIBLE);
                        cardCroissant.setVisibility(android.view.View.VISIBLE);
                        cardSandwitch.setVisibility(android.view.View.VISIBLE);
                        break;


                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        button = findViewById(R.id.OrderNow);
        Text = findViewById(R.id.textView12);
        name = getIntent().getStringExtra("nom");
        message = Text.getText() + " " + name;
        Text.setText(message);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity.this, Activity2.class);
                i.putExtra("nom", name);
                startActivity(i);

            }
        });
        findViewById(R.id.Location).setOnClickListener(v -> {
            Uri uri = Uri.parse("geo:36.8190,10.1658?q=CaféExpress+Tunis");
            Intent intent = new Intent(Intent.ACTION_VIEW, uri);
            startActivity(intent);
        });



    }
    public void alert (String description, String emoji, String name, String price ){

        new AlertDialog.Builder(this)
                .setTitle(emoji + "  " + name)
                .setMessage(description + "\n\nPrix : " + price)
                .setCancelable(true)
                .show();

    }

}
