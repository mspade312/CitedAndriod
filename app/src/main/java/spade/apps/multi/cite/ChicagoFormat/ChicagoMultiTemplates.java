package spade.apps.multi.cite.ChicagoFormat;

import android.app.ListActivity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.NavUtils;
import androidx.core.content.res.ResourcesCompat;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import spade.apps.cited.MLAFormats.Templates;
import spade.apps.multi.cite.MultiCiteList;
import spadeapps.cited.R;

public class ChicagoMultiTemplates extends AppCompatActivity implements View.OnClickListener{

    ListView templateList;
    TextView toMLA, toAPA, toChicago;

    String[] chicagoArray = {
            "Article, Chapter, Essay Citation",
            "Book Citation - One Author",
            "Book Citation - Multiple Authors",
            "Book Citation - Author & Editor",
            "Film / TV Citation",
            "Journal Citation (Print)",
            "Journal Citation (Web)",
            "Magazine Citation (Print)",
            "Magazine Citation (Web)",
            "Newspaper Citation (Print)",
            "Newspaper Citation (Web)",
            "Webpage Citation"
    };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.templates);

        toMLA = (TextView) findViewById(R.id.mlaTemplates);
        toMLA.setOnClickListener(this);
        toAPA = (TextView) findViewById(R.id.apaTemplates);
        toAPA.setOnClickListener(this);
        toChicago = (TextView) findViewById(R.id.chicagoTemplates);
        toChicago.setOnClickListener(this);

        Typeface typeface1 = ResourcesCompat.getFont(this, R.font.avenir_next_bold);
        Typeface typeface2 = ResourcesCompat.getFont(this, R.font.avenir_next_regular);
        toMLA.setTypeface(typeface2);
        toAPA.setTypeface(typeface2);
        toChicago.setTypeface(typeface1);

        templateList = (ListView) findViewById(R.id.templateList);

        templateList.setAdapter(new ArrayAdapter<String>(ChicagoMultiTemplates.this,
                R.layout.cell_layout, chicagoArray));
        templateList.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> parent, View view,
                                    final int position, long id) {
                try {

                    Class myClass = Class
                            .forName("spade.apps.multi.cite.ChicagoFormat.ChicagoMultiCreate");
                    Intent ourIntent = new Intent(ChicagoMultiTemplates.this, myClass);
                    ourIntent.putExtra("citeTemplate", chicagoArray[position]);
                    ourIntent.putExtra("citeType", "chicago");

                    startActivity(ourIntent);

                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }

            }
        });
        View footerView =  ((LayoutInflater)this.getSystemService(Context.LAYOUT_INFLATER_SERVICE)).inflate(R.layout.list_footer_view, null, false);
        templateList.addFooterView(footerView);

        BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(R.id.bottom_navigationTemplates);
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.action_single:
                        try {

                            Class myClass = Class.forName("spade.apps.cited.MLAFormats.Templates");
                            Intent ourIntent = new Intent(ChicagoMultiTemplates.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;

                    case R.id.action_multiple:
                        try {

                            Class myClass = Class.forName("spade.apps.multi.cite.MultiCiteList");
                            Intent ourIntent = new Intent(ChicagoMultiTemplates.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                    case R.id.action_reference:
                        try {

                            Class myClass = Class.forName("spade.apps.reference.MLARefList");
                            Intent ourIntent = new Intent(ChicagoMultiTemplates.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                }
                return true;
            }
        });
        Toolbar toolbar = (Toolbar) findViewById(R.id.topAppBarTemplates);
        setSupportActionBar(toolbar);
        ActionBar ab = getSupportActionBar();
        ab.setDisplayHomeAsUpEnabled(true);

        AdView adView = (AdView) findViewById(R.id.adViewTemplates);
        AdRequest adRequest = new AdRequest.Builder()
                .addTestDevice(AdRequest.DEVICE_ID_EMULATOR)
                .build();
        adView.loadAd(adRequest);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.email_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                NavUtils.navigateUpTo(this, new Intent(this, MultiCiteList.class));
                break;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onClick(View v) {
        if (v == toMLA)
        {
            try {

                Class myClass = Class
                        .forName("spade.apps.multi.cite.MLAFormat.MLAMultiTemplates");
                Intent ourIntent = new Intent(ChicagoMultiTemplates.this, myClass);

                startActivity(ourIntent);

            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        else if (v == toAPA)
        {
            try {

                Class myClass = Class.forName("spade.apps.multi.cite.APAFormat.APAMultiTemplates");
                Intent ourIntent = new Intent(ChicagoMultiTemplates.this, myClass);

                startActivity(ourIntent);

            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        else if (v == toChicago)
        {

        }

        else
        {
        }
    }

}