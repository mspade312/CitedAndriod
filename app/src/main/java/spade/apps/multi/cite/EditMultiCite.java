package spade.apps.multi.cite;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.NavUtils;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.InterstitialAd;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.text.SimpleDateFormat;
import java.util.Date;

import spade.apps.database.MultiCiteDB;
import spadeapps.cited.R;

public class EditMultiCite extends AppCompatActivity {

    int from_Where_I_Am_Coming = 0;
    private MultiCiteDB mydb;

    String citeString1, titleString;
    EditText titleText, citeText;
    private InterstitialAd mInterstitialAd;

    int id_To_Update = 0;
    View view;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.preview_cite_controller);

        AdView adView = (AdView) findViewById(R.id.adViewPreview);
        AdRequest adRequest = new AdRequest.Builder()
                .addTestDevice(AdRequest.DEVICE_ID_EMULATOR)
                .build();
        adView.loadAd(adRequest);


        mInterstitialAd = new InterstitialAd(this);
        mInterstitialAd.setAdUnitId("ca-app-pub-2206256185891076/3707743123");
        mInterstitialAd.loadAd(new AdRequest.Builder()
                .addTestDevice(AdRequest.DEVICE_ID_EMULATOR)
                .build());
        mInterstitialAd.setAdListener(new AdListener() {
            @Override
            public void onAdClosed() {
                closeView();
            }
        });


        titleText = (EditText) findViewById(R.id.citeTitle);
        citeText = (EditText) findViewById(R.id.citeTextView);

        mydb = new MultiCiteDB(this);

        Bundle extras = getIntent().getExtras();
        int Value = extras.getInt("id");

        Cursor rs = mydb.getData(Value);
        id_To_Update = Value;
        rs.moveToFirst();

        String question = rs.getString(rs
                .getColumnIndex(MultiCiteDB.GUIDE_COL_NAME));
        String answer = rs.getString(rs
                .getColumnIndex(MultiCiteDB.GUIDE_COL_TEXT));

        if (!rs.isClosed()) {
            rs.close();
        }

        titleText.setText((CharSequence) question);

        citeText.setText(Html.fromHtml(answer));

        BottomNavigationView bottomNavigationView = (BottomNavigationView) findViewById(R.id.bottom_navigationPreview);
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.action_single:
                        try {

                            Class myClass = Class.forName("spade.apps.cited.MLAFormats.Templates");
                            Intent ourIntent = new Intent(EditMultiCite.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;

                    case R.id.action_multiple:
                        try {

                            Class myClass = Class.forName("spade.apps.multi.cite.MultiCiteList");
                            Intent ourIntent = new Intent(EditMultiCite.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                    case R.id.action_reference:
                        try {

                            Class myClass = Class.forName("spade.apps.reference.MLARefList");
                            Intent ourIntent = new Intent(EditMultiCite.this, myClass);

                            startActivity(ourIntent);

                        } catch (ClassNotFoundException e) {
                            e.printStackTrace();
                        }
                        break;
                }
                return true;
            }
        });
        Toolbar toolbar = (Toolbar) findViewById(R.id.topAppBarPreview);
        setSupportActionBar(toolbar);
        ActionBar ab = getSupportActionBar();
        ab.setDisplayHomeAsUpEnabled(true);
    }

    public void closeView() {
        NavUtils.navigateUpTo(this, new Intent(this, EditMultiCite.class));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.multi_edit_menu, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        super.onOptionsItemSelected(item);
        switch (item.getItemId()) {
            case android.R.id.home:
                if (mInterstitialAd.isLoaded()) {
                    mInterstitialAd.show();
                } else {
                    onBackPressed();
                }
                return true;

            case R.id.saveButton:
                run(view);
                return true;

            case (R.id.sendButton):
                String subjectString = titleText.getText().toString();
                String messageString = Html.toHtml((Spanned) citeText.getText());

                Intent emailIntent = new Intent(android.content.Intent.ACTION_SEND);
                emailIntent.setType("text/html");
                emailIntent.putExtra(android.content.Intent.EXTRA_SUBJECT,
                        subjectString);
                emailIntent.putExtra(android.content.Intent.EXTRA_TEXT,
                        Html.fromHtml(messageString));
                emailIntent.putExtra(Intent.EXTRA_STREAM, Uri.parse(messageString));

                startActivity(emailIntent);
                return true;

            case R.id.deleteButton:

                AlertDialog.Builder builder = new AlertDialog.Builder(this);
                builder.setMessage("Delete Citation?")
                        .setPositiveButton("YES",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog,
                                                        int id) {
                                        mydb.deleteCitation(id_To_Update);
                                        Toast.makeText(getApplicationContext(),
                                                "Deleted Successfully",
                                                Toast.LENGTH_SHORT).show();
                                        onBackPressed();

                                    }
                                })
                        .setNegativeButton("NO",
                                new DialogInterface.OnClickListener() {
                                    public void onClick(DialogInterface dialog,
                                                        int id) {
                                        // User cancelled the dialog
                                    }
                                });
                AlertDialog d = builder.create();
                d.setTitle("Are you sure");
                d.show();

                return true;
            default:
                return super.onOptionsItemSelected(item);

        }
    }

    public void run(View view) {

        SimpleDateFormat date = new SimpleDateFormat("MM-dd-yyyy");
        String currentDate = date.format(new Date());

        String finalCiteString = Html.toHtml((Spanned) citeText.getText());

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            int Value = extras.getInt("id");
            if (Value > 0) {
                if (mydb.updateCitation(id_To_Update, currentDate,
                        titleText.getText().toString(), finalCiteString)) {
                    Toast.makeText(getApplicationContext(), "Cite Updated",
                            Toast.LENGTH_SHORT).show();
                    onBackPressed();

                } else {
                    Toast.makeText(getApplicationContext(), "not Updated",
                            Toast.LENGTH_SHORT).show();
                }
            } else {
                if (mydb.insertCitation(currentDate,
                        titleText.getText().toString(), finalCiteString)) {
                    Toast.makeText(getApplicationContext(), "Cite Created",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getApplicationContext(), "not done",
                            Toast.LENGTH_SHORT).show();
                }
                onBackPressed();

            }
        }
    }
}



