package com.example.electricitybillestimator;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "ElectricityBills.db";
    public static final String TABLE_NAME = "bills_table";
    public static final String COL_1 = "ID";
    public static final String COL_2 = "MONTH";
    public static final String COL_3 = "UNITS";
    public static final String COL_4 = "REBATE";
    public static final String COL_5 = "TOTAL_CHARGES";
    public static final String COL_6 = "FINAL_COST";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_NAME + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, MONTH TEXT, UNITS INTEGER, REBATE INTEGER, TOTAL_CHARGES REAL, FINAL_COST REAL)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public boolean insertData(String month, int units, int rebate, double total, double finalCost) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_2, month);
        contentValues.put(COL_3, units);
        contentValues.put(COL_4, rebate);
        contentValues.put(COL_5, total);
        contentValues.put(COL_6, finalCost);
        return db.insert(TABLE_NAME, null, contentValues) != -1;
    }

    public Cursor getAllData() {
        return this.getWritableDatabase().rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }

    public Cursor getDataById(String id) {
        return this.getWritableDatabase().rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE ID = ?", new String[]{id});
    }

    public Integer deleteData(String id) {
        return this.getWritableDatabase().delete(TABLE_NAME, "ID = ?", new String[]{id});
    }
}