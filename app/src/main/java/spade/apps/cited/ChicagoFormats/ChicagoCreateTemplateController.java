package spade.apps.cited.ChicagoFormats;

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

public class ChicagoCreateTemplateController extends AppCompatActivity {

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
                            Intent ourIntent = new Intent(ChicagoCreateTemplateController.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                    case R.id.action_multiple:
                        try {

                            Class myClass = Class.forName("spade.apps.multi.cite.MultiCiteList");
                            Intent ourIntent = new Intent(ChicagoCreateTemplateController.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                    case R.id.action_reference:
                        try {

                            Class myClass = Class.forName("spade.apps.reference.MLARefList");
                            Intent ourIntent = new Intent(ChicagoCreateTemplateController.this, myClass);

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
        if (citeString.equals("Book Citation - One Author")) {
            label1.setText("Author");
            label2.setText("Title");
            label3.setText("Place");
            label4.setText("Publisher");
            label5.setText("Year");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Book Title");
            feild3.setHint("Place of Publication");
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
        } else if (citeString.equals("Book Citation - Multiple Authors")) {
            label1.setText("Authors");
            label2.setText("Title");
            label3.setText("Place");
            label4.setText("Publisher");
            label5.setText("Year");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("LN, FN and FN LN");
            feild2.setHint("Book Title");
            feild3.setHint("Place of Publication");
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
        } else if (citeString.equals("Book Citation - Author & Editor")) {
            label1.setText("Author");
            label2.setText("Title");
            label3.setText("Editor");
            label4.setText("Place");
            label5.setText("Publisher");
            label6.setText("Year");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Book Title");
            feild3.setHint("First Name Last Name");
            feild4.setHint("Place of Publication");
            feild5.setHint("Publisher Name");
            feild6.setHint("Year of Publication");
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
        } else if (citeString.equals("Article, Chapter, Essay Citation")) {
            label1.setText("Author");
            label2.setText("Article");
            label3.setText("Collection");
            label4.setText("Editor");
            label5.setText("Pages");
            label6.setText("Location");
            label7.setText("Publisher");
            label8.setText("Year");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Article Title");
            feild3.setHint("Collection Title");
            feild4.setHint("First Name Last Name");
            feild5.setHint("Page Range");
            feild6.setHint("Place of Publication");
            feild7.setHint("Publisher Name");
            feild8.setHint("Year of Publication");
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
        } else if (citeString.equals("Journal Citation (Print)")) {
            label1.setText("Author");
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
            feild6.setHint("Year");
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
        } else if (citeString.equals("Journal Citation (Web)")) {
            label1.setText("Author");
            label2.setText("Article");
            label3.setText("Journal");
            label4.setText("Volume");
            label5.setText("Issue");
            label6.setText("Year");
            label7.setText("Pages");
            label8.setText("Accessed Date");
            label9.setText("URL");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Article Title");
            feild3.setHint("Journal Title");
            feild4.setHint("Volume Number");
            feild5.setHint("Issue Number");
            feild6.setHint("Year");
            feild7.setHint("Page Range");
            feild8.setHint("March 12, 2016");
            feild9.setHint("URL");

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
        } else if (citeString.equals("Magazine Citation (Print)")) {
            label1.setText("Author");
            label2.setText("Article");
            label3.setText("Magazine");
            label4.setText("Date");
            label5.setText("");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Article Title");
            feild3.setHint("Magaine Title");
            feild4.setHint("March 12, 2016");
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
        } else if (citeString.equals("Magazine Citation (Web)")) {
            label1.setText("Author");
            label2.setText("Article");
            label3.setText("Magazine");
            label4.setText("Date");
            label5.setText("URL");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Article Title");
            feild3.setHint("Magaine Title");
            feild4.setHint("March 12, 2016");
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
        } else if (citeString.equals("Newspaper Citation (Print)")) {
            label1.setText("Author");
            label2.setText("Article Title");
            label3.setText("Newspaper Title");
            label4.setText("Location");
            label5.setText("Date");
            label6.setText("");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Article Title");
            feild3.setHint("Newspaper Title (Omit The)");
            feild4.setHint("Orlando, FL");
            feild5.setHint("Feb. 14, 2016");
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
        } else if (citeString.equals("Newspaper Citation (Web)")) {
            label1.setText("Author");
            label2.setText("Article");
            label3.setText("Newspaper");
            label4.setText("Location");
            label5.setText("Date");
            label6.setText("URL");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Article Title");
            feild3.setHint("Newspaper Title (Omit The)");
            feild4.setHint("Orlando, FL");
            feild5.setHint("Feb. 14, 2016");
            feild6.setHint("URL");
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
        } else if (citeString.equals("Webpage Citation")) {
            label1.setText("Author");
            label2.setText("Title");
            label3.setText("Publisher");
            label4.setText("Date");
            label5.setText("Access");
            label6.setText("URL");
            label7.setText("");
            label8.setText("");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Title of Webpage");
            feild3.setHint("Publishing Org. or Website Name");
            feild4.setHint("Publication Date");
            feild5.setHint("Access Date");
            feild6.setHint("URL");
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
        } else if (citeString.equals("Film / TV Citation")) {
            label1.setText("Author");
            label2.setText("Title");
            label3.setText("Director");
            label4.setText("Original");
            label5.setText("City");
            label6.setText("Distributor");
            label7.setText("Video");
            label8.setText("Medium");
            label9.setText("");

            feild1.setHint("Last Name, First Name");
            feild2.setHint("Title of Work");
            feild3.setHint("First Name Last Name");
            feild4.setHint("Original Release Year");
            feild5.setHint("Orlando, FL");
            feild6.setHint("Studio/Distributor");
            feild7.setHint("Video release year");
            feild8.setHint("Medium");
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

        if (citeString.equals("Book Citation - One Author"))
        {
            previewString1 = s1 + ". " + "<i>" + s2 + ". " + "</i>" +s3 + "; " + s4 + ", " + s5 + ".";
        }
        else if (citeString.equals("Book Citation - Multiple Authors"))
        {
            previewString1 = s1 + ". " + "<i>" + s2 + ". " + "</i>" + s3 + "; " + s4 + ", " + s5 + ".";
        }
        else if (citeString.equals("Book Citation - Author & Editor"))
        {
            previewString1 = s1 + ". " + "<i>" + s2 + ", " + "</i>" + "Edited by " + s3 + ". " + s4 + ": " + s5
                    + ", " + s6 + ".";
        }
        else if (citeString.equals("Article, Chapter, Essay Citation"))
        {
            previewString1 = s1 + ". \"" + s2 + ".\" In " + "<i>" + s3 + ", " + "</i>" + "edited by "
                    + s4 + ", " + s5 + ". " + s6 + ": " + s7 + ", " + s8 + ".";
        }
        else if (citeString.equals("Journal Citation (Print)"))
        {
            previewString1 = s1 + ". \"" + s2 + ".\" " + "<i>" + s3 + " " + "</i>" + s4 + ", no. "
                    + s5 + " (" + s6 + "): " + s7 + ".";
        }
        else if (citeString.equals("Journal Citation (Web)"))
        {
            previewString1 = s1 + ". \"" + s2 + ".\" " + "<i>" + s3 + " " + "</i>" + s4 + ", no. "
                    + s5 + " (" + s6 + "): " + s7 + ". " + s8 + ". " + s9 + ".";
        }
        else if (citeString.equals("Magazine Citation (Print)"))
        {
            previewString1 = s1 + ". \"" + s2 + ".\" " + "<i>" + s3 + ", " + "</i>" + s4 + ".";
        }
        else if (citeString.equals("Magazine Citation (Web)"))
        {
            previewString1 = s1 + ". \"" + s2 + ".\" " + "<i>" + s3 + ", " + "</i>" + s4 + ". " + s5 + ".";
        }
        else if (citeString.equals("Newspaper Citation (Print)"))
        {
            previewString1 = s1 + ". \"" + s2 + ".\" "+ "<i>" + s3 + " " + "</i>" + "(" + s4 + "), "
                    + s5 + ".";
        }
        else if (citeString.equals("Newspaper Citation (Web)"))
        {
            previewString1 = s1 + ". \"" + s2 + ".\" " + "<i>" + s3 + " " + "</i>" + "(" + s4 + "), "
                    + s5 + ". " + s6 + ".";
        }
        else if (citeString.equals("Webpage Citation"))
        {
            previewString1 = s1 + ". \"" + s2 + ".\" " + "<i>" + s3 + ". " + "</i>" + s4 + ". " + s5
                    + ". " + s6 + ". ";
        }
        else if (citeString.equals("Film / TV Citation"))
        {
            previewString1 = s1 + ". " + "<i>" + s2 + ". " + "</i>" + "Directed by " + s3 + ". "
                    + s4 + ". " + s5 + ": " + s6 + ", " + s7 + ". " + s8 + ".";
        }
        else
        {
        }
    }

}
