package spade.apps.multi.cite.MLAFormat;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.NavUtils;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import spade.apps.cited.MLAFormats.CreateTemplateController;
import spade.apps.multi.cite.MultiCiteList;
import spade.apps.multi.cite.MultiPreviewCite;
import spadeapps.cited.R;

public class MLAMultiCreate extends AppCompatActivity {

    String citeString, typeString, previewString1, previewString2,
            previewString3, previewTitle;
    TextView label1, label2, label3, label4, label5, label6, label7, label8,
            label9, titleLabel;
    EditText feild1, feild2, feild3, feild4, feild5, feild6, feild7, feild8,
            feild9, titleString;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.create_template_controller);

        AdView adView = (AdView) findViewById(R.id.adViewCreate);
        AdRequest adRequest = new AdRequest.Builder()
                .addTestDevice(AdRequest.DEVICE_ID_EMULATOR)
                .build();
        adView.loadAd(adRequest);

        Bundle extras = getIntent().getExtras();
        citeString = extras.getString("citeTemplate");
        typeString = extras.getString("citeType");

        titleString = (EditText) findViewById(R.id.titleText);
        label1 = (TextView) findViewById(R.id.label1);
        label2 = (TextView) findViewById(R.id.label2);
        label3 = (TextView) findViewById(R.id.label3);
        label4 = (TextView) findViewById(R.id.label4);
        label5 = (TextView) findViewById(R.id.label5);
        label6 = (TextView) findViewById(R.id.label6);
        label7 = (TextView) findViewById(R.id.label7);
        label8 = (TextView) findViewById(R.id.label8);
        label9 = (TextView) findViewById(R.id.label9);
        titleLabel = (TextView) findViewById(R.id.createTitleLabel);
        titleLabel.setText(citeString);

        feild1 = (EditText) findViewById(R.id.feild1);
        feild2 = (EditText) findViewById(R.id.feild2);
        feild3 = (EditText) findViewById(R.id.feild3);
        feild4 = (EditText) findViewById(R.id.feild4);
        feild5 = (EditText) findViewById(R.id.feild5);
        feild6 = (EditText) findViewById(R.id.feild6);
        feild7 = (EditText) findViewById(R.id.feild7);
        feild8 = (EditText) findViewById(R.id.feild8);
        feild9 = (EditText) findViewById(R.id.feild9);

        BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(R.id.bottom_navigationCreate);
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.action_single:
                        try {

                            Class myClass = Class.forName("spade.apps.cited.MLAFormats.Templates");
                            Intent ourIntent = new Intent(MLAMultiCreate.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                    case R.id.action_multiple:
                        try {

                            Class myClass = Class.forName("spade.apps.multi.cite.MultiCiteList");
                            Intent ourIntent = new Intent(MLAMultiCreate.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                    case R.id.action_reference:
                        try {

                            Class myClass = Class.forName("spade.apps.reference.MLARefList");
                            Intent ourIntent = new Intent(MLAMultiCreate.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                }
                return true;
            }
        });
        Toolbar toolbar = (Toolbar) findViewById(R.id.topAppBarCreate);
        setSupportActionBar(toolbar);
        ActionBar ab = getSupportActionBar();
        ab.setDisplayHomeAsUpEnabled(true);
        setupCells();

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.create_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case (R.id.nextButton):
                Intent citeIntent = new Intent(this, MultiPreviewCite.class);
                setupStrings();
                previewTitle = titleString.getText().toString();

                citeIntent.putExtra("finalString1", previewString1);
                citeIntent.putExtra("finalTitleString", previewTitle);

                startActivity(citeIntent);

                break;
            case android.R.id.home:

                NavUtils.navigateUpTo(this, new Intent(this, MultiCiteList.class));
                break;
        }
        return super.onOptionsItemSelected(item);
    }


    public void setupCells() {

        if (citeString.equals("E-Book Citation")) {
            label1.setText("Author");
            label2.setText("Title");
            label3.setText("Publisher");
            label4.setText("Date");
            label5.setText("");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Book Title");
            feild3.setHint("Publisher Name");
            feild4.setHint("Year of Publication");
            feild5.setHint("");
            feild6.setHint("");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.GONE);
            feild5.setVisibility(View.GONE);

            label6.setVisibility(View.GONE);
            feild6.setVisibility(View.GONE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Magazine Article Citation (Web)")) {
            label1.setText("Author");
            label2.setText("Article");
            label3.setText("Magazine");
            label4.setText("Creation");
            label5.setText("URL");
            label6.setText("Access");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Article Title");
            feild3.setHint("Magazine Name");
            feild4.setHint("Day Mon. Year");
            feild5.setHint("URL (No http://)");
            feild6.setHint("Day Mon. Year");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.VISIBLE);
            feild6.setVisibility(View.VISIBLE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Scholarly Journal Citation (Web)")) {
            label1.setText("Author");
            label2.setText("Article");
            label3.setText("Journal");
            label4.setText("Volume");
            label5.setText("Issue");
            label6.setText("Year");
            label7.setText("Pages");
            label8.setText("URL");
            label9.setText("Access");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Article Title");
            feild3.setHint("Journal Title");
            feild4.setHint("Volume Number");
            feild5.setHint("Issue Number");
            feild6.setHint("Year of Publication");
            feild7.setHint("Page Range");
            feild8.setHint("URL (No http://)");
            feild9.setHint("Day Mon. Year");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.VISIBLE);
            feild6.setVisibility(View.VISIBLE);

            label7.setVisibility(View.VISIBLE);
            feild7.setVisibility(View.VISIBLE);

            label8.setVisibility(View.VISIBLE);
            feild8.setVisibility(View.VISIBLE);

            label9.setVisibility(View.VISIBLE);
            feild9.setVisibility(View.VISIBLE);
        } else if (citeString.equals("Webpage Citation – No Author")) {
            label1.setText("Title");
            label2.setText("Web Name");
            label3.setText("Publisher");
            label4.setText("Creation Date");
            label5.setText("URL");
            label6.setText("Access Date");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Page or Article Title");
            feild2.setHint("Name of Site");
            feild3.setHint("Publisher Name");
            feild4.setHint("Day Mon. Year");
            feild5.setHint("URL (No http://)");
            feild6.setHint("Day Mon. Year");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.VISIBLE);
            feild6.setVisibility(View.VISIBLE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Webpage Citation – One Author")) {
            label1.setText("Author");
            label2.setText("Title");
            label3.setText("Web Name");
            label4.setText("Publisher");
            label5.setText("Creation Date");
            label6.setText("URL");
            label7.setText("Access Date");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Page or Article Title");
            feild3.setHint("Name of Site");
            feild4.setHint("Publisher Name");
            feild5.setHint("Day Mon. Year");
            feild6.setHint("URL (No http://)");
            feild7.setHint("Day Mon. Year");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.VISIBLE);
            feild6.setVisibility(View.VISIBLE);

            label7.setVisibility(View.VISIBLE);
            feild7.setVisibility(View.VISIBLE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Website Citation – No Author")) {
            label1.setText("Web Name");
            label2.setText("Publisher");
            label3.setText("Creation Date");
            label4.setText("URL");
            label5.setText("Access Date");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Name of Site");
            feild2.setHint("Publisher Name");
            feild3.setHint("Day Mon. Year");
            feild4.setHint("URL (No http://)");
            feild5.setHint("Day Mon. Year");
            feild6.setHint("");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.GONE);
            feild6.setVisibility(View.GONE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Website Citation – One Author")) {
            label1.setText("Author");
            label2.setText("Web Name");
            label3.setText("Publisher");
            label4.setText("Creation Date");
            label5.setText("URL");
            label6.setText("Access Date");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Name of Site");
            feild3.setHint("Publisher Name");
            feild4.setHint("Day Mon. Year");
            feild5.setHint("URL (No http://)");
            feild6.setHint("Day Mon. Year");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.VISIBLE);
            feild6.setVisibility(View.VISIBLE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Book Citation - Multiple Authors")) {
            label1.setText("First Author");
            label2.setText("Title");
            label3.setText("Publisher");
            label4.setText("Year");
            label5.setText("");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Book Title");
            feild3.setHint("Publisher Name");
            feild4.setHint("Year of Publication");
            feild5.setHint("");
            feild6.setHint("");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.GONE);
            feild5.setVisibility(View.GONE);

            label6.setVisibility(View.GONE);
            feild6.setVisibility(View.GONE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Book Citation - No Authors")) {
            label1.setText("Title");
            label2.setText("Publisher");
            label3.setText("Date");
            label4.setText("");
            label5.setText("");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Book Title");
            feild2.setHint("Publisher Name");
            feild3.setHint("Year of Publication");
            feild4.setHint("");
            feild5.setHint("");
            feild6.setHint("");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.GONE);
            feild4.setVisibility(View.GONE);

            label5.setVisibility(View.GONE);
            feild5.setVisibility(View.GONE);

            label6.setVisibility(View.GONE);
            feild6.setVisibility(View.GONE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Book Citation - One Author")) {
            label1.setText("Author");
            label2.setText("Title");
            label3.setText("Publisher");
            label4.setText("Date");
            label5.setText("");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Book Title");
            feild3.setHint("Publisher Name");
            feild4.setHint("Year of Publication");
            feild5.setHint("");
            feild6.setHint("");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.GONE);
            feild5.setVisibility(View.GONE);

            label6.setVisibility(View.GONE);
            feild6.setVisibility(View.GONE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Book Citation - Two Authors")) {
            label1.setText("Author");
            label2.setText("Author");
            label3.setText("Title");
            label4.setText("Publisher");
            label5.setText("Year");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("First Name Last Name");
            feild3.setHint("Book Title");
            feild4.setHint("Publisher Name");
            feild5.setHint("Year of Publication");
            feild6.setHint("");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.GONE);
            feild6.setVisibility(View.GONE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Encyclopedia Citation")) {
            label1.setText("Author");
            label2.setText("Title");
            label3.setText("Encyclopedia");
            label4.setText("Editor");
            label5.setText("Volume");
            label6.setText("Publisher");
            label7.setText("Year");
            label8.setText("Pages");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Entry Title");
            feild3.setHint("Encyclopedia Title");
            feild4.setHint("First Name Last Name");
            feild5.setHint("Volume Number");
            feild6.setHint("Publisher Name");
            feild7.setHint("Year of Publication");
            feild8.setHint("Page Range");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.VISIBLE);
            feild6.setVisibility(View.VISIBLE);

            label7.setVisibility(View.VISIBLE);
            feild7.setVisibility(View.VISIBLE);

            label8.setVisibility(View.VISIBLE);
            feild8.setVisibility(View.VISIBLE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Magazine Article Citation (Print)")) {
            label1.setText("Author");
            label2.setText("Article");
            label3.setText("Periodical");
            label4.setText("Date");
            label5.setText("Pages");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Article Title");
            feild3.setHint("Periodical Title");
            feild4.setHint("Day Mon. Year");
            feild5.setHint("Page Range");
            feild6.setHint("");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.GONE);
            feild6.setVisibility(View.GONE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Newspaper Article Citation (Print)")) {
            label1.setText("Author");
            label2.setText("Article");
            label3.setText("Periodical");
            label4.setText("Date");
            label5.setText("Page");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Article Title");
            feild3.setHint("Periodical Title");
            feild4.setHint("Day Mon. Year");
            feild5.setHint("Page");
            feild6.setHint("");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.GONE);
            feild6.setVisibility(View.GONE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Scholarly Journal Citation (Print)")) {
            label1.setText("Authors");
            label2.setText("Article");
            label3.setText("Journal");
            label4.setText("Volume");
            label5.setText("Issue");
            label6.setText("Year");
            label7.setText("Pages");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Article Title");
            feild3.setHint("Journal Title");
            feild4.setHint("Volume Number");
            feild5.setHint("Issue Number");
            feild6.setHint("Year of Publication");
            feild7.setHint("Page Range");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.VISIBLE);
            feild6.setVisibility(View.VISIBLE);

            label7.setVisibility(View.VISIBLE);
            feild7.setVisibility(View.VISIBLE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Film Citation")) {
            label1.setText("Title");
            label2.setText("Director");
            label3.setText("Performers");
            label4.setText("Distributor");
            label5.setText("Year");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Film Title");
            feild2.setHint("First Name Last Name");
            feild3.setHint("FN LN, FN LN, ...");
            feild4.setHint("Distributor Name");
            feild5.setHint("Release Year");
            feild6.setHint("");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.GONE);
            feild6.setVisibility(View.GONE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Speech Citation")) {
            label1.setText("Speaker’s Name");
            label2.setText("Speech");
            label3.setText("Title");
            label4.setText("Organization Name");
            label5.setText("Date");
            label6.setText("Venue");
            label7.setText("Location");
            label8.setText("Type");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Speech Title");
            feild3.setHint("Conference/Meeting Title");
            feild4.setHint("Organization Name");
            feild5.setHint("Day Mon. Year");
            feild6.setHint("Venue");
            feild7.setHint("City, ST");
            feild8.setHint("Presentation Type");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.VISIBLE);
            feild6.setVisibility(View.VISIBLE);

            label7.setVisibility(View.VISIBLE);
            feild7.setVisibility(View.VISIBLE);

            label8.setVisibility(View.VISIBLE);
            feild8.setVisibility(View.VISIBLE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Personal Interview Citation")) {
            label1.setText("Interviewee");
            label2.setText("Type");
            label3.setText("Date");
            label4.setText("");
            label5.setText("");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Interviewee");
            feild2.setHint("Personal Interview");
            feild3.setHint("Day Mon. Year");
            feild4.setHint("");
            feild5.setHint("");
            feild6.setHint("");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.GONE);
            feild4.setVisibility(View.GONE);

            label5.setVisibility(View.GONE);
            feild5.setVisibility(View.GONE);

            label6.setVisibility(View.GONE);
            feild6.setVisibility(View.GONE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Podcast Citation")) {
            label1.setText("Episode");
            label2.setText("Podcast");
            label3.setText("Publisher");
            label4.setText("Date Posted");
            label5.setText("URL");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Title of Episode");
            feild2.setHint("Podcast Name");
            feild3.setHint("Publisher Name");
            feild4.setHint("Day Mon. Year");
            feild5.setHint("URL");
            feild6.setHint("");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.GONE);
            feild6.setVisibility(View.GONE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        } else if (citeString.equals("Work Of Art Citation")) {
            label1.setText("Artist");
            label2.setText("Title");
            label3.setText("Date");
            label4.setText("Institution");
            label5.setText("Location");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Title of Artwork");
            feild3.setHint("Date of Composition");
            feild4.setHint("Housing Institution");
            feild5.setHint("Housing Location");
            feild6.setHint("");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            label1.setVisibility(View.VISIBLE);
            feild1.setVisibility(View.VISIBLE);

            label2.setVisibility(View.VISIBLE);
            feild2.setVisibility(View.VISIBLE);

            label3.setVisibility(View.VISIBLE);
            feild3.setVisibility(View.VISIBLE);

            label4.setVisibility(View.VISIBLE);
            feild4.setVisibility(View.VISIBLE);

            label5.setVisibility(View.VISIBLE);
            feild5.setVisibility(View.VISIBLE);

            label6.setVisibility(View.GONE);
            feild6.setVisibility(View.GONE);

            label7.setVisibility(View.GONE);
            feild7.setVisibility(View.GONE);

            label8.setVisibility(View.GONE);
            feild8.setVisibility(View.GONE);

            label9.setVisibility(View.GONE);
            feild9.setVisibility(View.GONE);
        }

    }

    public void setupStrings() {
        String s1 = feild1.getText().toString();
        String s2 = feild2.getText().toString();
        String s3 = feild3.getText().toString();
        String s4 = feild4.getText().toString();
        String s5 = feild5.getText().toString();
        String s6 = feild6.getText().toString();
        String s7 = feild7.getText().toString();
        String s8 = feild8.getText().toString();
        String s9 = feild9.getText().toString();

        if (citeString.equals("E-Book Citation")) {

            previewString1 = s1 + ". " + "<i>" + s2 + ",</i>" + " e-book, " + s3 + ", " + s4 + ".";
        } else if (citeString.equals("Magazine Article Citation (Web)")) {

            previewString1 = s1 + ". \"" + s2 + ".\" " + "<i>" + s3 + ", " + "</i>" + s4 + ", " + s5
                    + ". Accessed " + s6 + ".";
        } else if (citeString.equals("Scholarly Journal Citation (Web)")) {

            previewString1 = s1 + ". \"" + s2 + ".\" " + "<i>" + s3 + ", " + "</i>vol. " +
                    s4 + ", no. " + s5 + ", " + s6 + ", pp. " + s7 + ", " + s8 + ". Accessed " +
                    s9 + ".";
        } else if (citeString.equals("Webpage Citation – No Author")) {

            previewString1 = "\"" + s1 + ".\" " + "<i>" + s2 + ".</i> " + s3 + ", " + s4 + ", " + s5
                    + ". " + s6 + ".";
        } else if (citeString.equals("Webpage Citation – One Author")) {

            previewString1 = s1 + ". \"" + s2 + ".\" " + "<i>" + s3 + ".</i> " + s4 + ", " + s5
                    + ", " + s6 + ". " + s7 + ".";
        } else if (citeString.equals("Website Citation – No Author")) {

            previewString1 = "<i>" + s1 + ".</i> " + s2 + ", " + s3 + ", " + s4 + ". " + s5 + ".";
        } else if (citeString.equals("Website Citation – One Author")) {

            previewString1 = s1 + ". " + "<i>" + s2 + ". </i>" + s3 + ", " + s4 + ", " + s5
                    + ". Accessed " + s6 + ".";
        } else if (citeString.equals("Book Citation - Multiple Authors")) {

            previewString1 = s1 + ", et al. " + "<i>" + s2 + ". </i>" + s3 + ", " + s4 + ".";
        } else if (citeString.equals("Book Citation - No Authors")) {

            previewString1 = "<i>" + s1 + ". </i>" + s2 + ", " + s3 + ".";
        } else if (citeString.equals("Book Citation - One Author")) {

            previewString1 = s1 + ". " + "<i>" + s2 + ". </i>" + s3 + ", " + s4 + ".";
        } else if (citeString.equals("Book Citation - Two Authors")) {

            previewString1 = s1 + ", and " + s2 + ". <i>" + s3 + ". </i>" + s4 + ", " + s5 + ".";
        } else if (citeString.equals("Encyclopedia Citation")) {

            previewString1 = s1 + ". \"" + s2 + ".\" <i>" + s3 + ",</i> edited by " + s4 + ", vol. "
                    + s5 + ", " + s6 + ", " + s7 + ", pp. " + s8 + ".";
        } else if (citeString.equals("Magazine Article Citation (Print)")) {

            previewString1 = s1 + ". \"" + s2 + ".\" <i>" + s3 + ", </i>" + s4 + ", pp. " + s5 + ".";
        } else if (citeString.equals("Newspaper Article Citation (Print)")) {

            previewString1 = s1 + ". \"" + s2 + ".\" <i>" + s3 + ", </i>" + s4 + ", p. " + s5 + ".";
        } else if (citeString.equals("Scholarly Journal Citation (Print)")) {

            previewString1 = s1 + ". \"" + s2 + ".\" <i>" + s3 + ", </i>vol. " + s4 + ", no. " + s5
                    + ", " + s6 + ", pp. " + s7 + ".";
        } else if (citeString.equals("Film Citation")) {

            previewString1 = "<i>" + s1 + "</i>. Directed by " + s2 + ", performances by " + s3 + ", "
                    + s4 + ", " + s5 + ".";
        } else if (citeString.equals("Speech Citation")) {

            previewString1 = s1 + ". \"" + s2 + ".\" " + s3 + ", " + s4 + ", " + s5 + ", " + s6
                    + ", " + s7 + ". " + s8 + ".";
        } else if (citeString.equals("Personal Interview Citation")) {

            previewString1 = s1 + ". " + s2 + ". " + s3 + ".";
        } else if (citeString.equals("Podcast Citation")) {

            previewString1 = "\"" + s1 + ".\" <i>" + s2 + ",</i> " + s3 + ", " + s4 + ", " + s5 + ".";
        } else if (citeString.equals("Work Of Art Citation")) {

            previewString1 = s1 + ". <i>" + s2 + ". </i>" + s3 + ". " + s4 + ", " + s5 + ".";
        }
        else
        {
        }
    }
}

