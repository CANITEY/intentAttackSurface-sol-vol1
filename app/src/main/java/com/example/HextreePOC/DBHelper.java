package com.example.HextreePOC;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "poc.db";
    public static final String CREATE_TABLE = "CREATE TABLE IF NOT EXISTS poc(_display_name TEXT, _size INTEGER);";
    public static final String SOLVER_QUERY = "INSERT INTO poc VALUES('../flag37.txt', 1337);";


    public DBHelper(Context context){
        super(context, DB_NAME, (SQLiteDatabase.CursorFactory) null, 1);

    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        Log.i("FLAG37", "DB CREATED");
        db.execSQL(CREATE_TABLE);
        db.execSQL(SOLVER_QUERY);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }
}
