package com.gp.customer.databasehandler;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

//import com.gp.customer.BuildConfig;
import com.gp.customer.helper.Helper;
import com.pnikosis.materialishprogress.BuildConfig;

//import android.support.compat.BuildConfig;

/**
 * Created by ashwini.gupta on 14/8/17.
 */

public class OfflineDataBaseHandler extends SQLiteOpenHelper {

    // Database Version
    private static final int DATABASE_VERSION = 2;

    // Database Name
    private static final String DATABASE_NAME = BuildConfig.APPLICATION_ID;

    // Contacts table name
    private static final String TABLE_OFFLINE_DATA = "OFFLINE";

    private static final String TABLE_OFFLINE_CART_DATA = "OFFLINECART";
    final int MAX_OFFLINE_CART_SAVE = 10;
    private Context mContext;

    public OfflineDataBaseHandler(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        mContext = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_OFFLINE_DATA_TABLE = "CREATE TABLE " + TABLE_OFFLINE_DATA + "(id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, methodname VARCHAR, responsedata VARCHAR, productid VARCHAR, categoryid VARCHAR, profileurlorpageidentifier VARCHAR , orderid VARCHAR)";
        db.execSQL(CREATE_OFFLINE_DATA_TABLE);

        String CREATE_OFFLINE_CART_DATA_TABLE = "CREATE TABLE " + TABLE_OFFLINE_CART_DATA + " (ID INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, customerId VARCHAR, productId VARCHAR, productName VARCHAR, extra VARCHAR, productOption VARCHAR, amount INTEGER)";
        db.execSQL(CREATE_OFFLINE_CART_DATA_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop older table if existed
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OFFLINE_DATA);
        // Create tables again
        onCreate(db);
    }

    public void deleteDataBase() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("delete from " + TABLE_OFFLINE_DATA);
        db.close();
    }

    public int getAllRecards() {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor;
        int count = 0;
        try {
            cursor = db.rawQuery("SELECT * FROM " + TABLE_OFFLINE_DATA, null);
            count = cursor.getCount();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return count;
        }

    }

    //    Methods for Offline mode

    public void updateIntoOfflineDB(String methodName, String responseData, String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor;
        try {
            switch (methodName) {
                case "getHomepage":
                    cursor = db.rawQuery("SELECT responsedata FROM " + TABLE_OFFLINE_DATA + " WHERE methodname = '" + methodName + "'", null);
                    if (cursor.getCount() != 0) {
                        cursor.moveToFirst();
                        if (cursor.getString(0).equals(responseData)) {
                            Log.d("", "updateIntoOfflineDB: DATA IS SAME");
                        } else {
                            ContentValues values = new ContentValues();
                            values.put("responsedata", responseData);

                            String selection = "methodname" + " LIKE ?";
                            String[] selectionArgs = {methodName};

                            int count = db.update(TABLE_OFFLINE_DATA, values, selection, selectionArgs);
                            Log.d("DataBase", "updateIntoOfflineDB: DATA UPDATED : " + count);
                        }
                    } else {
                        ContentValues values = new ContentValues();
                        values.put("methodname", methodName);
                        values.put("responsedata", responseData);
                        long newRowId = db.insert(TABLE_OFFLINE_DATA, null, values);
                        Log.d("DataBase", "updateIntoOfflineDB: DATA INSERTED AT ROW NUMBER : " + newRowId);
                    }
                    cursor.close();
                    break;

                case DataBaseConstant.GETHOMEPAGEPRODUCT:
                    Log.d("", "updateIntoOfflineDB: " + responseData);
                    cursor = db.rawQuery("SELECT responsedata FROM " + TABLE_OFFLINE_DATA + " WHERE categoryid = '" + id + "' and methodname = '" + methodName + "'", null);
                    if (cursor.getCount() != 0) {
                        cursor.moveToFirst();
                        if (cursor.getString(0).equals(responseData)) {
                            Log.d("", "updateIntoOfflineDB: DATA IS SAME");
                        } else {
                            ContentValues values = new ContentValues();
                            values.put("responsedata", responseData);

                            String selection = "categoryid" + " LIKE ?";
                            String[] selectionArgs = {id};

                            int count = db.update(TABLE_OFFLINE_DATA, values, selection, selectionArgs);
                            Log.d("", "updateIntoOfflineDB: DATA UPDATED : " + count);
                        }
                    } else {
                        ContentValues values = new ContentValues();
                        values.put("methodname", methodName);
                        values.put("responsedata", responseData);
                        values.put("categoryid", id);
                        long newRowId = db.insert(TABLE_OFFLINE_DATA, null, values);
                        Log.d("DataBase", "updateIntoOfflineDB: DATA INSERTED AT ROW NUMBER : " + newRowId);
                    }
                    cursor.close();
                    break;

//                case "productSearch":
                case "manufacturerInfo":
//                case "customCollection":
                case "productCategory":
                    Log.d("", "updateIntoOfflineDB: " + responseData);
                    cursor = db.rawQuery("SELECT responsedata FROM " + TABLE_OFFLINE_DATA + " WHERE categoryid = '" + id + "' and methodname = '" + methodName + "'", null);
                    if (cursor.getCount() != 0) {
                        cursor.moveToFirst();
                        if (cursor.getString(0).equals(responseData)) {
                            Log.d("", "updateIntoOfflineDB: DATA IS SAME");
                        } else {
                            ContentValues values = new ContentValues();
                            values.put("responsedata", responseData);

                            String selection = "categoryid" + " LIKE ?";
                            String[] selectionArgs = {id};

                            int count = db.update(TABLE_OFFLINE_DATA, values, selection, selectionArgs);
                            Log.d("", "updateIntoOfflineDB: DATA UPDATED : " + count);
                        }
                    } else {
                        ContentValues values = new ContentValues();
                        values.put("methodname", methodName);
                        values.put("responsedata", responseData);
                        values.put("categoryid", id);
                        long newRowId = db.insert(TABLE_OFFLINE_DATA, null, values);
                        Log.d("DataBase", "updateIntoOfflineDB: DATA INSERTED AT ROW NUMBER : " + newRowId);
                    }
                    cursor.close();
                    break;
                // use for getting category by id
                case "categoryById":

                    Log.d("", "updateIntoOfflineDB: " + responseData);

                    cursor = db.rawQuery("SELECT responsedata FROM " + TABLE_OFFLINE_DATA + " WHERE categoryid = '" + id + "' and methodname = '" + methodName + "'", null);
                    if (cursor.getCount() != 0) {
                        cursor.moveToFirst();
                        if (cursor.getString(0).equals(responseData)) {
                            Log.d("", "updateIntoOfflineDB: DATA IS SAME");
                        } else {
                            ContentValues values = new ContentValues();
                            values.put("responsedata", responseData);

                            String selection = "categoryid" + " LIKE ?";
                            String[] selectionArgs = {id};

                            int count = db.update(TABLE_OFFLINE_DATA, values, selection, selectionArgs);
                            Log.d("", "updateIntoOfflineDB: DATA UPDATED : " + count);
                        }
                    } else {
                        ContentValues values = new ContentValues();
                        values.put("methodname", methodName);
                        values.put("responsedata", responseData);
                        values.put("categoryid", id);
                        long newRowId = db.insert(TABLE_OFFLINE_DATA, null, values);
                        Log.d("DataBase", "updateIntoOfflineDB: DATA INSERTED AT ROW NUMBER : " + newRowId);
                    }
                    cursor.close();
                    break;

                case "getProduct":
                    Log.d("DataBase", "updateIntoOfflineDB: " + responseData);
                    cursor = db.rawQuery("SELECT responsedata FROM " + TABLE_OFFLINE_DATA + " WHERE productid = '" + id + "' and methodname = '" + methodName + "'", null);
                    if (cursor.getCount() != 0) {
                        cursor.moveToFirst();
                        if (cursor.getString(0).equals(responseData)) {
                            Log.d("DataBase", "updateIntoOfflineDB: DATA IS SAME");
                        } else {
                            ContentValues values = new ContentValues();
                            values.put("responsedata", responseData);

                            String selection = "productid" + " LIKE ?";
                            String[] selectionArgs = {id};

                            int count = db.update(TABLE_OFFLINE_DATA, values, selection, selectionArgs);
                            Log.d("DataBase", "updateIntoOfflineDB: DATA UPDATED : " + count);
                        }
                    } else {
                        ContentValues values = new ContentValues();
                        values.put("methodname", methodName);
                        values.put("responsedata", responseData);
                        values.put("productid", id);
                        long newRowId = db.insert(TABLE_OFFLINE_DATA, null, values);
                        Log.d("DataBase", "updateIntoOfflineDB: DATA INSERTED AT ROW NUMBER : " + newRowId);
                    }
                    cursor.close();
                    break;

                case "VendorStores":
                    Log.d("DataBase", "updateIntoOfflineDB: " + responseData);
                    cursor = db.rawQuery("SELECT responsedata FROM " + TABLE_OFFLINE_DATA + " WHERE categoryid = '" + id + "' and methodname = '" + methodName + "'", null);
                    if (cursor.getCount() != 0) {
                        cursor.moveToFirst();
                        if (cursor.getString(0).equals(responseData)) {
                            Log.d("DataBase", "updateIntoOfflineDB: DATA IS SAME");
                        } else {
                            ContentValues values = new ContentValues();
                            values.put("responsedata", responseData);

                            String selection = "categoryid" + " LIKE ?";
                            String[] selectionArgs = {id};

                            int count = db.update(TABLE_OFFLINE_DATA, values, selection, selectionArgs);
                            Log.d("DataBase", "updateIntoOfflineDB: DATA UPDATED : " + count);
                        }
                    } else {
                        ContentValues values = new ContentValues();
                        values.put("methodname", methodName);
                        values.put("responsedata", responseData);
                        values.put("categoryid", id);
                        long newRowId = db.insert(TABLE_OFFLINE_DATA, null, values);
                        Log.d("DataBase", "updateIntoOfflineDB: DATA INSERTED AT ROW NUMBER : " + newRowId);
                    }
                    cursor.close();
                    break;

                case "productBrand":
                    Log.d("DataBase", "updateIntoOfflineDB: " + responseData);
                    cursor = db.rawQuery("SELECT responsedata FROM " + TABLE_OFFLINE_DATA + " WHERE categoryid = '" + id + "' and methodname = '" + methodName + "'", null);
                    if (cursor.getCount() != 0) {
                        cursor.moveToFirst();
                        if (cursor.getString(0).equals(responseData)) {
                            Log.d("DataBase", "updateIntoOfflineDB: DATA IS SAME");
                        } else {
                            ContentValues values = new ContentValues();
                            values.put("responsedata", responseData);

                            String selection = "categoryid" + " LIKE ?";
                            String[] selectionArgs = {id};

                            int count = db.update(TABLE_OFFLINE_DATA, values, selection, selectionArgs);
                            Log.d("DataBase", "updateIntoOfflineDB: DATA UPDATED : " + count);
                        }
                    } else {
                        ContentValues values = new ContentValues();
                        values.put("methodname", methodName);
                        values.put("responsedata", responseData);
                        values.put("categoryid", id);
                        long newRowId = db.insert(TABLE_OFFLINE_DATA, null, values);
                        Log.d("DataBase", "updateIntoOfflineDB: DATA INSERTED AT ROW NUMBER : " + newRowId);
                    }
                    cursor.close();
                    break;
            }
            db.close();

        } catch (Exception e) {
            db.close();
            e.printStackTrace();
        }
    }

    public Cursor selectFromOfflineDB(String methodName, String id) {
        SQLiteDatabase db = this.getWritableDatabase();
        Log.d("DataBase", "selectFromOfflineDB: No internet connection");
        switch (methodName) {
            case "getHomepage":
                return db.rawQuery("SELECT responsedata, methodname FROM " + TABLE_OFFLINE_DATA + " WHERE methodname = '" + methodName + "'", null);
//            case "productSearch":
            case "manufacturerInfo":
//            case "customCollection":
            case DataBaseConstant.GETHOMEPAGEPRODUCT:
                return db.rawQuery("SELECT responsedata, methodname FROM " + TABLE_OFFLINE_DATA + " WHERE categoryid = '" + id + "' and methodname = '" + methodName + "'", null);
            case "productCategory":
                return db.rawQuery("SELECT responsedata, methodname FROM " + TABLE_OFFLINE_DATA + " WHERE categoryid = '" + id + "' and methodname = '" + methodName + "'", null);

            case "getProduct":
                return db.rawQuery("SELECT responsedata, methodname FROM " + TABLE_OFFLINE_DATA + " WHERE productid = '" + id + "' and methodname = '" + methodName + "'", null);

            case "VendorStores":
                return db.rawQuery("SELECT responsedata, methodname FROM " + TABLE_OFFLINE_DATA + " WHERE categoryid = '" + id + "' and methodname = '" + methodName + "'", null);

            case "productBrand":
                return db.rawQuery("SELECT responsedata, methodname FROM " + TABLE_OFFLINE_DATA + " WHERE categoryid = '" + id + "' and methodname = '" + methodName + "'", null);
            case "categoryById":
                return db.rawQuery("SELECT responsedata, methodname FROM " + TABLE_OFFLINE_DATA + " WHERE categoryid = '" + id + "' and methodname = '" + methodName + "'", null);

            default:
                return null;
        }
    }

    public void updateOfflineCartDB(String customerId, String productId, String productName, String extra, String productOption, int amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = selectFromOfflineCartDB(customerId);
        if (cursor != null && cursor.getCount() <= MAX_OFFLINE_CART_SAVE) {
            cursor.close();
            Log.d("DataBase", "updateIntoOfflineCartDB: " + amount + " into " + productId);
            cursor = db.rawQuery("SELECT amount FROM " + TABLE_OFFLINE_CART_DATA + " WHERE productId = '" + productId + "' and customerId = '" + customerId + "'", null);
            if (cursor.getCount() != 0) {
                cursor.moveToFirst();
                amount = amount + cursor.getInt(0);
                ContentValues values = new ContentValues();
                values.put("amount", amount);

                String selection = "productId" + " LIKE ? " + " and customerId" + " LIKE ?";
                String[] selectionArgs = {productId, customerId};

                int count = db.update(TABLE_OFFLINE_CART_DATA, values, selection, selectionArgs);
                Log.d("DataBase", "updateIntoOfflineCartDB: DATA UPDATED : " + count);

            } else {
                ContentValues values = new ContentValues();
                values.put("productId", productId);
                values.put("customerId", customerId);
                values.put("extra", extra);
                values.put("productOption", productOption);
                values.put("amount", amount);
                values.put("productName", productName);
                long newRowId = db.insert(TABLE_OFFLINE_CART_DATA, null, values);
                Log.d("DataBase", "updateIntoOfflineDB: DATA INSERTED AT ROW NUMBER : " + newRowId);
            }
            cursor.close();
        } else {
            Helper.showErrorToast(mContext, "Sorry, Enough Product save in Cart");
        }
    }

    public Cursor selectFromOfflineCartDB(String customerId) {
        SQLiteDatabase db = this.getWritableDatabase();
        Log.d("DataBase", "selectFromOfflineDB: No internet connection");
        return db.rawQuery("SELECT * FROM " + TABLE_OFFLINE_CART_DATA + " WHERE customerId = '" + customerId + "'", null);
    }

    public void deleteCartData(String customerId) {
        SQLiteDatabase db = this.getWritableDatabase();

        db.delete(TABLE_OFFLINE_CART_DATA, " customerId = ?",
                new String[]{customerId});
        db.close();
    }
}
