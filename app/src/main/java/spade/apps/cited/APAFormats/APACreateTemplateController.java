package spade.apps.cited.APAFormats;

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
import spade.apps.cited.MLAFormats.Templates;
import spade.apps.cited.PreviewCiteController;
import spadeapps.cited.R;

public class APACreateTemplateController extends AppCompatActivity {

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
                            Intent ourIntent = new Intent(APACreateTemplateController.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                    case R.id.action_multiple:
                        try {

                            Class myClass = Class.forName("spade.apps.multi.cite.MultiCiteList");
                            Intent ourIntent = new Intent(APACreateTemplateController.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                    case R.id.action_reference:
                        try {

                            Class myClass = Class.forName("spade.apps.reference.MLARefList");
                            Intent ourIntent = new Intent(APACreateTemplateController.this, myClass);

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
                Intent citeIntent = new Intent(this, PreviewCiteController.class);
                setupStrings();
                previewTitle = titleString.getText().toString();

                citeIntent.putExtra("finalString1", previewString1);
                citeIntent.putExtra("finalTitleString", previewTitle);

                startActivity(citeIntent);

                break;
            case android.R.id.home:

                NavUtils.navigateUpTo(this, new Intent(this, Templates.class));
                break;
        }
        return super.onOptionsItemSelected(item);
    }


    public void setupCells() {

        if (citeString.equals("E-Book Citation - Multiple Authors")) {
            label1.setText("First Authors");
            label2.setText("Last Author");
            label3.setText("Year");
            label4.setText("Title");
            label5.setText("Publisher");
            label6.setText("URL");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, F. I., Last Name, F. I.");
            feild2.setHint("Last Name, F. I.");
            feild3.setHint("Year of Publication");
            feild4.setHint("Book Title");
            feild5.setHint("Publisher Name");
            feild6.setHint("URL");
            feild7.setHint("");
            feild8.setHint("");
            feild9.setHint("");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);

            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);

            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);

            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);

            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);

            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);

            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);

            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);

            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);
        } else if (citeString.equals("E-Book Citation - One Author")) {
            label1.setText("Author");
            label2.setText("Year");
            label3.setText("Title");
            label4.setText("Publisher");
            label5.setText("URL");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year of Publication");
            feild3.setHint("Book Title");
            feild4.setHint("Publisher Name");
            feild5.setHint("URL");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);

            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);

            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);

            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);

            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);

            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);

            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);

            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);

            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);
        } else if (citeString.equals("Facebook Post Citation")) {
            label1.setText("Author");
            label2.setText("Pub. Date");
            label3.setText("Content");
            label4.setText("Name");
            label5.setText("URL");

            feild1.setHint("Last Name, F. I. or username");
            feild2.setHint("Year, Month Date");
            feild3.setHint("Content first 20 words");
            feild4.setHint("Website Name");
            feild5.setHint("URL");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Journal Citation (No DOI) - Multiple Authors")) {
            label1.setText("First Authors");
            label2.setText("Last Author");
            label3.setText("Year");
            label4.setText("Article");
            label5.setText("Journal");
            label6.setText("Volume");
            label7.setText("Issue");
            label8.setText("Pages");
            label9.setText("URL");

            feild1.setHint("Last Name, F. I., Last Name, F. I.");
            feild2.setHint("Last Name, F. I.");
            feild3.setHint("Year of Publication");
            feild4.setHint("Article Title");
            feild5.setHint("Title of Journal");
            feild6.setHint("Volume Number");
            feild7.setHint("Issue");
            feild8.setHint("Page Range");
            feild9.setHint("URL");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);


            feild7.setVisibility(View.VISIBLE);
            label7.setVisibility(View.VISIBLE);


            feild8.setVisibility(View.VISIBLE);
            label8.setVisibility(View.VISIBLE);


            feild9.setVisibility(View.VISIBLE);
            label9.setVisibility(View.VISIBLE);

        } else if (citeString.equals("Journal Citation (No DOI) - One Author")) {
            label1.setText("Author");
            label2.setText("Year");
            label3.setText("Article");
            label4.setText("Journal");
            label5.setText("Volume");
            label6.setText("Issue");
            label7.setText("Pages");
            label8.setText("URL");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year of Publication");
            feild3.setHint("Article title");
            feild4.setHint("Title of Journal");
            feild5.setHint("Volume Number");
            feild6.setHint("Issue Number");
            feild7.setHint("Page Range");
            feild8.setHint("URL");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);


            feild7.setVisibility(View.VISIBLE);
            label7.setVisibility(View.VISIBLE);


            feild8.setVisibility(View.VISIBLE);
            label8.setVisibility(View.VISIBLE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Journal Citation (With DOI) - Multiple Authors")) {
            label1.setText("First Authors");
            label2.setText("Last Author");
            label3.setText("Year");
            label4.setText("Article");
            label5.setText("Journal");
            label6.setText("Volume");
            label7.setText("Issue");
            label8.setText("Pages");
            label9.setText("DOI");

            feild1.setHint("Last Name, F. I., Last Name, F. I.");
            feild2.setHint("Last Name, F. I.");
            feild3.setHint("Year of Publication");
            feild4.setHint("Article title");
            feild5.setHint("Title of Journal");
            feild6.setHint("Volume Number");
            feild7.setHint("Issue Number");
            feild8.setHint("Page Range");
            feild9.setHint("doi: or http://dx.doi.org/");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);


            feild7.setVisibility(View.VISIBLE);
            label7.setVisibility(View.VISIBLE);


            feild8.setVisibility(View.VISIBLE);
            label8.setVisibility(View.VISIBLE);


            feild9.setVisibility(View.VISIBLE);
            label9.setVisibility(View.VISIBLE);

        } else if (citeString.equals("Journal Citation (With DOI) - One Author")) {
            label1.setText("Author");
            label2.setText("Year");
            label3.setText("Article");
            label4.setText("Journal");
            label5.setText("Volume");
            label6.setText("Issue");
            label7.setText("Pages");
            label8.setText("DOI");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year of Publication");
            feild3.setHint("Article title");
            feild4.setHint("Title of Journal");
            feild5.setHint("Volume Number");
            feild6.setHint("Issue Number");
            feild7.setHint("Page Range");
            feild8.setHint("doi: or http://dx.doi.org/");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);


            feild7.setVisibility(View.VISIBLE);
            label7.setVisibility(View.VISIBLE);


            feild8.setVisibility(View.VISIBLE);
            label8.setVisibility(View.VISIBLE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Newspaper Article Citation (Web)")) {
            label1.setText("Author");
            label2.setText("Date");
            label3.setText("Article");
            label4.setText("Periodical");
            label5.setText("URL");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year, Month Day");
            feild3.setHint("Article title");
            feild4.setHint("Title of Newspaper");
            feild5.setHint("URL");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Tweet Citation")) {
            label1.setText("Author");
            label2.setText("Pub. Date");
            label3.setText("Content");
            label4.setText("Name");
            label5.setText("URL");

            feild1.setHint("Last Name, F. I. or username");
            feild2.setHint("Year, Month Date");
            feild3.setHint("Content first 20 words");
            feild4.setHint("Website Name");
            feild5.setHint("URL");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Webpage Citation - No Author")) {
            label1.setText("Title");
            label2.setText("Pub. Date");
            label3.setText("Name");
            label4.setText("Retrieved");
            label5.setText("URL");

            feild1.setHint("Title of page");
            feild2.setHint("Month Date, Year");
            feild3.setHint("Website Name");
            feild4.setHint("Year, Month Date");
            feild5.setHint("URL");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Webpage Citation - One Author")) {
            label1.setText("Author");
            label2.setText("Pub. Date");
            label3.setText("Title");
            label4.setText("Name");
            label5.setText("URL");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year, Month Date");
            feild3.setHint("Title of page");
            feild4.setHint("Website Name");
            feild5.setHint("URL");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        }

        if (citeString.equals("Book Citation - Multiple Authors")) {
            label1.setText("First Authors");
            label2.setText("Last Author");
            label3.setText("Year");
            label4.setText("Title");
            label5.setText("Publisher");

            feild1.setHint("Last Name, F. I., Last Name, F. I.");
            feild2.setHint("Last Name, F. I.");
            feild3.setHint("Year of Publication");
            feild4.setHint("Title of work");
            feild5.setHint("Publisher Name");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Book Citation - One Author")) {
            label1.setText("Author");
            label2.setText("Year");
            label3.setText("Title");
            label4.setText("Publisher");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year of Publication");
            feild3.setHint("Title of work");
            feild4.setHint("Publisher Name");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.GONE);
            label5.setVisibility(View.GONE);


            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Dissertation Citation - Published")) {
            label1.setText("Author");
            label2.setText("Year");
            label3.setText("Title");
            label4.setText("Publication #");
            label5.setText("Institution");
            label6.setText("Database");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year of Publication");
            feild3.setHint("Title of dissertation");
            feild4.setHint("Publication Number");
            feild5.setHint("Institution Name Awarding Degree");
            feild6.setHint("Database / Archive Name");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Dissertation Citation - Unpublished")) {
            label1.setText("Author");
            label2.setText("Year");
            label3.setText("Title");
            label4.setText("Institution");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year of Publication");
            feild3.setHint("Title of dissertation");
            feild4.setHint("Name of Institution");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.GONE);
            label5.setVisibility(View.GONE);


            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Encyclopedia Citation - No Author")) {
            label1.setText("Institution");
            label2.setText("Year");
            label3.setText("Entry");
            label4.setText("Title");
            label5.setText("Edition");
            label6.setText("Pages");
            label7.setText("Publisher");

            feild1.setHint("Institution Name");
            feild2.setHint("Year of Publication");
            feild3.setHint("Title of entry");
            feild4.setHint("Title of work");
            feild5.setHint("Edition Number");
            feild6.setHint("Page Range");
            feild7.setHint("Publisher Name");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);


            feild7.setVisibility(View.VISIBLE);
            label7.setVisibility(View.VISIBLE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Encyclopedia Citation - One Author")) {
            label1.setText("Author");
            label2.setText("Year");
            label3.setText("Entry");
            label4.setText("Name");
            label5.setText("Title");
            label6.setText("Edition");
            label7.setText("Pages");
            label8.setText("Publisher");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year of Publication");
            feild3.setHint("Title of entry");
            feild4.setHint("In F. I. Last Name");
            feild5.setHint("Title of work");
            feild6.setHint("Edition Number");
            feild7.setHint("Page Range");
            feild8.setHint("Publisher Name");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);


            feild7.setVisibility(View.VISIBLE);
            label7.setVisibility(View.VISIBLE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Journal Citation (Print) - Multiple Authors")) {
            label1.setText("First Authors");
            label2.setText("Last Author");
            label3.setText("Year");
            label4.setText("Article");
            label5.setText("Journal");
            label6.setText("Volume");
            label7.setText("Issue");
            label8.setText("Pages");

            feild1.setHint("Last Name, F. I., Last Name, F. I.");
            feild2.setHint("Last Name, F. I.");
            feild3.setHint("Year of Publication");
            feild4.setHint("Article title");
            feild5.setHint("Title of Journal");
            feild6.setHint("Volume Number");
            feild7.setHint("Issue Number");
            feild8.setHint("Pages");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);


            feild7.setVisibility(View.VISIBLE);
            label7.setVisibility(View.VISIBLE);


            feild8.setVisibility(View.VISIBLE);
            label8.setVisibility(View.VISIBLE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Journal Citation (Print) - One Author")) {
            label1.setText("Author");
            label2.setText("Date");
            label3.setText("Article");
            label4.setText("Journal");
            label5.setText("Volume");
            label6.setText("Issue");
            label7.setText("Pages");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year of Publication");
            feild3.setHint("Article title");
            feild4.setHint("Title of Journal");
            feild5.setHint("Volume Number");
            feild6.setHint("Issue Number");
            feild7.setHint("Pages");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);


            feild7.setVisibility(View.VISIBLE);
            label7.setVisibility(View.VISIBLE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Magazine Article Citation (Print)")) {
            label1.setText("Author");
            label2.setText("Date");
            label3.setText("Article");
            label4.setText("Periodical");
            label5.setText("Issue");
            label6.setText("Pages");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year, Month Day");
            feild3.setHint("Article title");
            feild4.setHint("Title of Periodical");
            feild5.setHint("Issue Number");
            feild6.setHint("Pages");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Newspaper Article Citation (Multiple Pages)")) {
            label1.setText("Author");
            label2.setText("Date");
            label3.setText("Article");
            label4.setText("Periodical");
            label5.setText("Pages");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year, Month Day");
            feild3.setHint("Article title");
            feild4.setHint("Title of Periodical");
            feild5.setHint("Page, Page");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Newspaper Article Citation (Single Page)")) {
            label1.setText("Author");
            label2.setText("Date");
            label3.setText("Article");
            label4.setText("Periodical");
            label5.setText("Page");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Year, Month Day");
            feild3.setHint("Article title");
            feild4.setHint("Title of Periodical");
            feild5.setHint("Page Number");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Motion Picture Citation")) {
            label1.setText("Director");
            label2.setText("Date");
            label3.setText("Title");
            label4.setText("Production");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Date of Publication");
            feild3.setHint("Title of Motion Picture");
            feild4.setHint("Production Company");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.GONE);
            label5.setVisibility(View.GONE);


            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Podcast Citation")) {
            label1.setText("Host");
            label2.setText("Date");
            label3.setText("Episode");
            label4.setText("Name");
            label5.setText("Publisher");
            label6.setText("URL");

            feild1.setHint("Host Last Name, F. I.");
            feild2.setHint("Posted Date Year, Month Day");
            feild3.setHint("Episode Title");
            feild4.setHint("Podcast Name");
            feild5.setHint("Publisher Name");
            feild6.setHint("URL");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("Television Citation")) {
            label1.setText("Writer");
            label2.setText("Director");
            label3.setText("Date");
            label4.setText("Title");
            label5.setText("Number");
            label6.setText("Producer");
            label7.setText("Series");
            label8.setText("Production");

            feild1.setHint("Last Name, F. I.");
            feild2.setHint("Last Name, F. I.");
            feild3.setHint("Date of Episode");
            feild4.setHint("Title of Episode");
            feild5.setHint("Season #, Episode #");
            feild6.setHint("Executive Producer");
            feild7.setHint("Series Title");
            feild8.setHint("Production Company");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.VISIBLE);
            label6.setVisibility(View.VISIBLE);


            feild7.setVisibility(View.VISIBLE);
            label7.setVisibility(View.VISIBLE);


            feild8.setVisibility(View.VISIBLE);
            label8.setVisibility(View.VISIBLE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

        } else if (citeString.equals("YouTube Citation")) {
            label1.setText("Name");
            label2.setText("Date");
            label3.setText("Title");
            label4.setText("Website");
            label5.setText("URL");

            feild1.setHint("Person or Group");
            feild2.setHint("Date of Publication");
            feild3.setHint("Title of Video");
            feild4.setHint("Website Host");
            feild5.setHint("URL");

            feild1.setVisibility(View.VISIBLE);
            label1.setVisibility(View.VISIBLE);


            feild2.setVisibility(View.VISIBLE);
            label2.setVisibility(View.VISIBLE);


            feild3.setVisibility(View.VISIBLE);
            label3.setVisibility(View.VISIBLE);


            feild4.setVisibility(View.VISIBLE);
            label4.setVisibility(View.VISIBLE);


            feild5.setVisibility(View.VISIBLE);
            label5.setVisibility(View.VISIBLE);


            feild6.setVisibility(View.GONE);
            label6.setVisibility(View.GONE);


            feild7.setVisibility(View.GONE);
            label7.setVisibility(View.GONE);


            feild8.setVisibility(View.GONE);
            label8.setVisibility(View.GONE);


            feild9.setVisibility(View.GONE);
            label9.setVisibility(View.GONE);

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

        if (citeString.equals("E-Book Citation - Multiple Authors")) {

            previewString1 = s1 + ", & " + s2 + " (" + s3 + "). <i>" + s4 + ".</i> " + s5 + ". " + s6;
        } else if (citeString.equals("E-Book Citation - One Author")) {

            previewString1 = s1 + " (" + s2 + "). <i>" + s3 + ".</i> " + s4 + ". " + s5;
        } else if (citeString.equals("Journal Citation (No DOI) - Multiple Authors")) {

            previewString1 = s1 + ", & " + s2 + " (" + s3 + "). " + s4 + ". <i>" + s5 + ", " + s6 + ".</i>(" + s7 + "), " + s8 + ". " + s9;
        } else if (citeString.equals("Journal Citation (No DOI) - One Author")) {

            previewString1 = s1 + " (" + s2 + "). " + s3 + ". <i>" + s4 + ", " + s5 + ".</i>(" + s6 + "), " + s7 + ". " + s8;
        } else if (citeString.equals("Journal Citation (With DOI) - Multiple Authors")) {

            previewString1 = s1 + ", & " + s2 + " (" + s3 + "). " + s4 + ". <i>" + s5 + ", " + s6 + ".</i>(" + s7 + "), " + s8 + ". " + s9;
        } else if (citeString.equals("Journal Citation (With DOI) - One Author")) {

            previewString1 = s1 + " (" + s2 + "). " + s3 + ". <i>" + s4 + ", " + s5 + ".</i>(" + s6 + "), " + s7 + ". " + s8;
        } else if (citeString.equals("Newspaper Article Citation (Web)")) {

            previewString1 = s1 + " (" + s2 + "). " + s3 + ". <i>" + s4 + ". </i> " + s5;
        } else if (citeString.equals("Webpage Citation - No Author")) {

            previewString1 = "<i>" + s1 + ". </i>(" + s2 + "). " + s3 + ". Retrieved " + s4 + ", from " + s5;
        } else if (citeString.equals("Webpage Citation - One Author")) {

            previewString1 = s1 + " (" + s2 + "). <i>" + s3 + ".</i> " + s4 + ". " + s5;
        } else if (citeString.equals("Tweet Citation")) {

            previewString1 = s1 + ". (" + s2 + "). <i>" + s3 + "</i>[Tweet]. " + s4 + ". " + s5;
        } else if (citeString.equals("Facebook Post Citation")) {

            previewString1 = s1 + ". (" + s2 + "). <i>" + s3 + "</i>[Facebook Post]. " + s4 + ". " + s5;
        } else if (citeString.equals("Book Citation - Multiple Authors")) {

            previewString1 = s1 + ", & " + s2 + " (" + s3 + "). <i>" + s4 + ".</i> " + s5 + ".";
        } else if (citeString.equals("Book Citation - One Author")) {

            previewString1 = s1 + " (" + s2 + "). <i>" + s3 + ".</i> " + s4 + ".";
        } else if (citeString.equals("Dissertation Citation - Published")) {

            previewString1 = s1 + " (" + s2 + "). <i>" + s3 + " </i>(" + s4 + ") [Doctoral dissertation, " + s5 + "]. " + s6 + ".";
        } else if (citeString.equals("Dissertation Citation - Unpublished")) {

            previewString1 = s1 + " (" + s2 + "). <i>" + s3 + " </i>[Unpublished doctoral dissertation]. " + s4 + ".";
        } else if (citeString.equals("Encyclopedia Citation - No Author")) {

            previewString1 = s1 + ". (" + s2 + "). " + s3 + ". In <i>" + s4 + "</i> (" + s5 + ", pp. " + s6 + "). " + s7 + ".";
        } else if (citeString.equals("Encyclopedia Citation - One Author")) {

            previewString1 = s1 + " (" + s2 + "). " + s3 + ". In <i>" + s4 + "(ed.),</i> (" + s5 + ", pp. " + s6 + "). " + s7 + ".";
        } else if (citeString.equals("Journal Citation (Print) - Multiple Authors")) {

            previewString1 = s1 + ", & " + s2 + " (" + s3 + "). " + s4 + ". <i>" + s5 + ", " + s6 + "</i>(" + s7 + "), " + s8 + ".";
        } else if (citeString.equals("Journal Citation (Print) - One Author")) {

            previewString1 = s1 + " (" + s2 + "). " + s3 + ". <i>" + s4 + ", " + s5 + "</i>(" + s6 + "), " + s7 + ".";
        } else if (citeString.equals("Magazine Article Citation (Print)")) {

            previewString1 = s1 + " (" + s2 + "). " + s3 + ". <i>" + s4 + ", " + s5 + ",</i> " + s6 + ".";
        } else if (citeString.equals("Newspaper Article Citation (Single Page)")) {

            previewString1 = s1 + " (" + s2 + "). " + s3 + ". <i>" + s4 + ", </i>" + s5 + ".";
        } else if (citeString.equals("Newspaper Article Citation (Multiple Pages)")) {

            previewString1 = s1 + " (" + s2 + "). " + s3 + ". <i>" + s4 + ", </i>" + s5 + ".";
        } else if (citeString.equals("Motion Picture Citation")) {

            previewString1 = s1 + " (Director). (" + s2 + "). <i>" + s3 + "</i> [Film]. " + s4 + ".";
        } else if (citeString.equals("Podcast Citation")) {

            previewString1 = s1 + " (Host). (" + s2 + "). " + s3 + " [Audio podcast episode]. In <i>" + s4 + ".</i> " + s5 + ". " + s6;
        } else if (citeString.equals("Television Citation")) {

            previewString1 = s1 + " (Writer), & " + s2 + " (Director). (" + s3 + "). " + s4 + " (" + s5 + ", " + s6 + ") [Tv series episode]. in " + s7 + " (Executive Producer), <i>" + s8 + ".</i> " + s9 + ".";
        } else if (citeString.equals("YouTube Citation")) {

            previewString1 = s1 + ". (" + s2 + "). <i>" + s3 + "</i> [Video]. " + s4 + ". " + s5;
        } else {
        }
    }


}