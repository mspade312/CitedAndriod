package spade.apps.multi.cite.MLAFormat;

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

public class MLAMultiTemplates extends AppCompatActivity implements View.OnClickListener{

    ListView templateList;
    TextView toMLA, toAPA, toChicago;

    String[] mlaArray =
            {
                    "Book Citation - Multiple Authors",
                    "Book Citation - No Authors",
                    "Book Citation - One Author",
                    "Book Citation - Two Authors",
                    "E-Book Citation",
                    "Encyclopedia Citation",
                    "Film Citation",
                    "Magazine Article Citation (Print)",
                    "Magazine Article Citation (Web)",
                    "Newspaper Article Citation (Print)",
                    "Personal Interview Citation",
                    "Podcast Citation",
                    "Scholarly Journal Citation (Print)",
                    "Scholarly Journal Citation (Web)",
                    "Speech Citation",
                    "Webpage Citation – No Author",
                    "Webpage Citation – One Author",
                    "Website Citation – No Author",
                    "Website Citation – One Author",
                    "Work Of Art Citation",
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
        toMLA.setTypeface(typeface1);
        toAPA.setTypeface(typeface2);
        toChicago.setTypeface(typeface2);

        templateList = (ListView) findViewById(R.id.templateList);

        templateList.setAdapter(new ArrayAdapter<String>(MLAMultiTemplates.this,
                R.layout.cell_layout, mlaArray));
        templateList.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> parent, View view,
                                    final int position, long id) {
                try {

                    Class myClass = Class
                            .forName("spade.apps.multi.cite.MLAFormat.MLAMultiCreate");
                    Intent ourIntent = new Intent(MLAMultiTemplates.this, myClass);
                    ourIntent.putExtra("citeTemplate", mlaArray[position]);
                    ourIntent.putExtra("citeType", "mla");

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
                            Intent ourIntent = new Intent(MLAMultiTemplates.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;

                    case R.id.action_multiple:
                        try {

                            Class myClass = Class.forName("spade.apps.multi.cite.MultiCiteList");
                            Intent ourIntent = new Intent(MLAMultiTemplates.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                    case R.id.action_reference:
                        try {

                            Class myClass = Class.forName("spade.apps.reference.MLARefList");
                            Intent ourIntent = new Intent(MLAMultiTemplates.this, myClass);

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
        if (v == toMLA) {

        }
        else if (v == toAPA)
        {
            try {

                Class myClass = Class.forName("spade.apps.multi.cite.APAFormat.APAMultiTemplates");
                Intent ourIntent = new Intent(MLAMultiTemplates.this, myClass);

                startActivity(ourIntent);

            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        else if (v == toChicago)
        {
            try {

                Class myClass = Class
                        .forName("spade.apps.multi.cite.ChicagoFormat.ChicagoMultiTemplates");
                Intent ourIntent = new Intent(MLAMultiTemplates.this, myClass);

                startActivity(ourIntent);

            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        else
        {
        }
    }

}