package spade.apps.multi.cite;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;

import spade.apps.cited.CitedCell;
import spade.apps.database.MultiCiteDB;
import spade.apps.multi.cite.MLAFormat.MLAMultiTemplates;
import spadeapps.cited.R;

public class MultiCiteList extends AppCompatActivity  {
    ListView templateList;
    MultiCiteDB mydb;
    ArrayList arrayCitations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.multi_cite_list);

        mydb = new MultiCiteDB(this);
        arrayCitations = mydb.getAllCitations();

        templateList = (ListView) findViewById(R.id.multiList);
        CitedCell adapter = new CitedCell(MultiCiteList.this, arrayCitations);

        templateList.setAdapter(adapter);
        templateList.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> parent, View view,
                                    final int position, long id) {
                int id_To_Search = position + 1;

                Bundle dataBundle = new Bundle();
                dataBundle.putInt("id", id_To_Search);

                Intent intent = new Intent(getApplicationContext(),
                        EditMultiCite.class);
                intent.putExtras(dataBundle);
                startActivity(intent);

            }
        });
        View footerView = ((LayoutInflater) this.getSystemService(Context.LAYOUT_INFLATER_SERVICE)).inflate(R.layout.list_footer_view, null, false);
        templateList.addFooterView(footerView);

        BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(R.id.bottom_navigationMulti);
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.action_single:
                        try {

                            Class myClass = Class.forName("spade.apps.cited.MLAFormats.Templates");
                            Intent ourIntent = new Intent(MultiCiteList.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;

                    case R.id.action_multiple:

                        break;
                    case R.id.action_reference:
                        try {

                            Class myClass = Class.forName("spade.apps.reference.MLARefList");
                            Intent ourIntent = new Intent(MultiCiteList.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                }
                return true;
            }
        });
        Toolbar toolbar = (Toolbar) findViewById(R.id.topAppBarMulti);
        setSupportActionBar(toolbar);
        //ActionBar ab = getSupportActionBar();
        //ab.setDisplayHomeAsUpEnabled(true);

        AdView adView = (AdView) findViewById(R.id.adViewMultiList);
        AdRequest adRequest = new AdRequest.Builder()
                .addTestDevice(AdRequest.DEVICE_ID_EMULATOR)
                .build();
        adView.loadAd(adRequest);
    }

    @Override
    protected void onResume() {
        super.onResume();

        mydb = new MultiCiteDB(this);
        arrayCitations = mydb.getAllCitations();

        CitedCell adapter = new CitedCell(MultiCiteList.this, arrayCitations);
        templateList.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.multi_list_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {

            case (R.id.nextButton):

                Bundle dataBundle = new Bundle();
                dataBundle.putInt("id", 0);

                Intent intent = new Intent(getApplicationContext(),
                        MLAMultiTemplates.class);
                intent.putExtras(dataBundle);
                startActivity(intent);
                break;

            case (R.id.sendListButton):

                StringBuilder sb = new StringBuilder();
                for (Object obj : arrayCitations) {
                    sb.append(obj.toString());
                    sb.append("\n");
                }
                String sendString = sb.toString();

                Intent emailIntent = new Intent(android.content.Intent.ACTION_SEND);
                emailIntent.setType("text/html");
                emailIntent.putExtra(android.content.Intent.EXTRA_TEXT,
                        Html.fromHtml(sendString));
                emailIntent.putExtra(Intent.EXTRA_STREAM, Uri.parse(sendString));

                startActivity(emailIntent);

                break;
        }
        return super.onOptionsItemSelected(item);
    }
}
