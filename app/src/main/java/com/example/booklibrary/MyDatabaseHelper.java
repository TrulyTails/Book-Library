package com.example.booklibrary;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class MyDatabaseHelper extends SQLiteOpenHelper {

    private Context context;

    // name the database and set a version
    private static final String DATABASE_NAME = "Book Library";
    private static final int DATABASE_VERSION = 1;

    // name the table (this is inside the database presumably)
    private static final String TABLE_NAME = "my_library";

    //

    //create java vars for each column and name them.
    //"FINAL" conventions are capital var names but the video shows lowercase for actual string.
    private static final String COL_ID = "_id";
    private static final String COL_TITLE = "book_title";
    private static final String COL_AUTHOR = "book_author";
    private static final String COL_PAGES = "book_pages";

    public MyDatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context;
    }
///     @Override
///     public void onCreate(SQLiteDatabase db) {
///         String query = String.format(
///         "CREATE TABLE %s (%s INTEGER PRIMARY KEY AUTOINCREMENT, %s TEXT, %s TEXT, %s INTEGER);",
///         TABLE_NAME, COL_ID, COL_TITLE, COL_AUTHOR, COL_PAGES
///         );
///     db.execSQL(query);
///
///     }
    @Override
    public void onCreate(SQLiteDatabase db) {
    String query = "CREATE TABLE  " + TABLE_NAME +
            " (" + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_TITLE + " TEXT, " +
            COL_AUTHOR + " TEXT, " +
            COL_PAGES + " INTEGER);";
    db.execSQL(query);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
    onCreate(db);
    }


    boolean addBook(String title, String author, int pages){
    /*TODO #null handling
       Currently null entries crash the app.
        We should handle that to reprompt the user to enter the details
     */
        // should handle if anything is null, or if pages are 0 or less
        if(title == null || author == null || pages < 1) {
            Toast.makeText(context,"Please complete all fields",Toast.LENGTH_SHORT).show();
            return false;
           // throw new RuntimeException();

        } // does not work yet

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COL_TITLE, title);
        cv.put(COL_AUTHOR, author);
        cv.put(COL_PAGES, pages);

       long result =  db.insert(TABLE_NAME, null,cv);
       if(result == -1){
           Toast.makeText(context,"Failed",Toast.LENGTH_SHORT).show();
       }else{
           Toast.makeText(context,"Added Successfully",Toast.LENGTH_SHORT).show();
       }
       return true;
    }


    Cursor readAllData(){
    String query = "SELECT * FROM " + TABLE_NAME;
    SQLiteDatabase db = this.getReadableDatabase();

    Cursor cursor = null;

    if(db != null ){
    cursor = db.rawQuery(query, null);

    }
    return cursor;
    }
}
