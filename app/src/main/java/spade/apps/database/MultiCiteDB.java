package spade.apps.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.HashMap;

public class MultiCiteDB extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "CitationDatabase.db";
    public static final String GUIDE_TABLE_NAME = "citationTable";
    public static final String GUIDE_COL_ID = "id";
    public static final String GUIDE_COL_DATE = "date";
    public static final String GUIDE_COL_NAME = "name";
    public static final String GUIDE_COL_TEXT = "text";

    Context context;

    public static final String[] FIELDS = {GUIDE_COL_ID,
            GUIDE_COL_DATE, GUIDE_COL_NAME, GUIDE_COL_TEXT};

    public static final String CREATE_TABLE = "CREATE TABLE "
            + GUIDE_TABLE_NAME + "(" + GUIDE_COL_ID
            + " INTEGER PRIMARY KEY," + GUIDE_COL_DATE
            + " TEXT NOT NULL DEFAULT ''," + GUIDE_COL_NAME
            + " TEXT NOT NULL DEFAULT ''," + GUIDE_COL_TEXT
            + " TEXT NOT NULL DEFAULT ''" + ")";

    private HashMap hp;

    public MultiCiteDB(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // TODO Auto-generated method stub
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // TODO Auto-generated method stub
        db.execSQL("DROP TABLE IF EXISTS citationTable");
        onCreate(db);
    }

    public boolean insertCitation(String date, String name, String text) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("date", date);
        contentValues.put("name", name);
        contentValues.put("text", text);

        db.insert("citationTable", null, contentValues);
        return true;
    }

    public Cursor getData(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor res = db.rawQuery("select * from citationTable where id=" + id + "",
                null);
        return res;
    }

    public int numberOfRows() {
        SQLiteDatabase db = this.getReadableDatabase();
        int numRows = (int) DatabaseUtils.queryNumEntries(db, GUIDE_TABLE_NAME);
        return numRows;
    }

    public boolean updateCitation(Integer id, String date, String name, String text) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("date", date);
        contentValues.put("name", name);
        contentValues.put("text", text);
        db.update("citationTable", contentValues, "id = ? ",
                new String[]{Integer.toString(id)});
        return true;
    }
    public Integer deleteCitation(Integer id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("citationTable", "id = ? ",
                new String[] { Integer.toString(id) });
    }
    public ArrayList<String> getAllCitations() {
        ArrayList<String> array_list = new ArrayList<String>();

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor res = db.rawQuery("select * from citationTable", null);
        res.moveToFirst();

        while (res.isAfterLast() == false) {
            array_list
                    .add(res.getString(res.getColumnIndex(GUIDE_COL_TEXT)));
            res.moveToNext();
        }
        return array_list;
    }

}
