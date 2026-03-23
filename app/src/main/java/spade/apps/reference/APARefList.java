package spade.apps.reference;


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
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.res.ResourcesCompat;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import spade.apps.cited.MLAFormats.Templates;
import spadeapps.cited.R;

public class APARefList extends AppCompatActivity implements View.OnClickListener {
    ListView templateList;

    String[] myArray = { "Page Format", "Page Header Format",
            "Title Page Format", "Abstract Page Format", "Short Quotations",
            "Long Quotations", "Reference List" };

    TextView toMLA, toAPA, toChicago;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // TODO Auto-generated method stub
        super.onCreate(savedInstanceState);
        setContentView(R.layout.reference_select_background);

        toMLA = (TextView) findViewById(R.id.mlaReferences);
        toMLA.setOnClickListener(this);
        toAPA = (TextView) findViewById(R.id.apaReferences);
        toAPA.setOnClickListener(this);
        toChicago = (TextView) findViewById(R.id.chicagoReferences);
        toChicago.setOnClickListener(this);

        Typeface typeface1 = ResourcesCompat.getFont(this, R.font.avenir_next_bold);
        Typeface typeface2 = ResourcesCompat.getFont(this, R.font.avenir_next_regular);
        toMLA.setTypeface(typeface2);
        toAPA.setTypeface(typeface1);
        toChicago.setTypeface(typeface2);

        templateList = (ListView) findViewById(R.id.refList);

        templateList.setAdapter(new ArrayAdapter<String>(APARefList.this,
                R.layout.cell_layout, myArray));
        templateList.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> parent, View view,
                                    final int position, long id) {
                try {
                    if (position == 0) {
                        Class myClass = Class
                                .forName("spade.apps.reference.APARef1");
                        Intent ourIntent = new Intent(APARefList.this, myClass);
                        startActivity(ourIntent);
                    } else if (position == 1) {
                        Class myClass = Class
                                .forName("spade.apps.reference.APARef2");
                        Intent ourIntent = new Intent(APARefList.this, myClass);
                        startActivity(ourIntent);
                    } else if (position == 2) {
                        Class myClass = Class
                                .forName("spade.apps.reference.APARef3");
                        Intent ourIntent = new Intent(APARefList.this, myClass);
                        startActivity(ourIntent);
                    } else if (position == 3) {
                        Class myClass = Class
                                .forName("spade.apps.reference.APARef4");
                        Intent ourIntent = new Intent(APARefList.this, myClass);
                        startActivity(ourIntent);
                    } else if (position == 4) {
                        Class myClass = Class
                                .forName("spade.apps.reference.APARef5");
                        Intent ourIntent = new Intent(APARefList.this, myClass);
                        startActivity(ourIntent);
                    } else if (position == 5) {
                        Class myClass = Class
                                .forName("spade.apps.reference.APARef6");
                        Intent ourIntent = new Intent(APARefList.this, myClass);
                        startActivity(ourIntent);
                    } else if (position == 6) {
                        Class myClass = Class
                                .forName("spade.apps.reference.APARef7");
                        Intent ourIntent = new Intent(APARefList.this, myClass);
                        startActivity(ourIntent);
                    }

                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }

            }
        });
        View footerView =  ((LayoutInflater)this.getSystemService(Context.LAYOUT_INFLATER_SERVICE)).inflate(R.layout.list_footer_view, null, false);
        templateList.addFooterView(footerView);

        BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(R.id.bottom_navigationRef);
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.action_single:
                        try {

                            Class myClass = Class.forName("spade.apps.cited.MLAFormats.Templates");
                            Intent ourIntent = new Intent(APARefList.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;

                    case R.id.action_multiple:
                        try {

                            Class myClass = Class.forName("spade.apps.multi.cite.MultiCiteList");
                            Intent ourIntent = new Intent(APARefList.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                    case R.id.action_reference:

                        break;
                }
                return true;
            }
        });
        Toolbar toolbar = (Toolbar) findViewById(R.id.topAppBarRef);
        setSupportActionBar(toolbar);
        //ActionBar ab = getSupportActionBar();
        //ab.setDisplayHomeAsUpEnabled(true);

        AdView adView = (AdView)findViewById(R.id.adViewRefList);
        AdRequest adRequest = new AdRequest.Builder()
                .addTestDevice(AdRequest.DEVICE_ID_EMULATOR)
                .build();
        adView.loadAd(adRequest);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.mla_ref_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {

        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void onClick(View v) {
        if (v == toMLA) {
            try {

                Class myClass = Class.forName("spade.apps.reference.MLARefList");
                Intent ourIntent = new Intent(APARefList.this, myClass);

                startActivity(ourIntent);

            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        else if (v == toAPA)
        {

        }
        else if (v == toChicago)
        {
            try {

                Class myClass = Class
                        .forName("spade.apps.reference.ChicagoRefList");
                Intent ourIntent = new Intent(APARefList.this, myClass);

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