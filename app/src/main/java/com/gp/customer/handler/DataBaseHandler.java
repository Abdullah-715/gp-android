package com.gp.customer.handler;

/**
 * Created by shubham.agarwal on 1/3/16.
 */

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by shubham.agarwal on 29/2/16.
 */
public class DataBaseHandler extends SQLiteOpenHelper {


    // Database Version
    private static final int DATABASE_VERSION = 1;

    // Database Name
    private static final String DATABASE_NAME = "notification_database";

    // Contacts table name
    private static final String TABLE_NOTIFICATION_DATA = "NOTIFICATION";
    private static final String TABLE_SHARED_DATA = "SHARED";

    // Contacts Table Columns names
    private static final String KEY_NOTIFICATION_ID = "id";
    private static final String KEY_STORE_ID = "id";

    public DataBaseHandler(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_NOTIFICATION_DATA_TABLE = "CREATE TABLE " + TABLE_NOTIFICATION_DATA + "(" + KEY_NOTIFICATION_ID + " INTEGER PRIMARY KEY" + ")";
        db.execSQL(CREATE_NOTIFICATION_DATA_TABLE);

        String CREATE_SHARED_DATA_TABLE = "CREATE TABLE " + TABLE_SHARED_DATA + "(" + KEY_STORE_ID + " INTEGER" + ")";
        db.execSQL(CREATE_SHARED_DATA_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop older table if existed
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NOTIFICATION_DATA);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SHARED_DATA);
        // Create tables again
        onCreate(db);
    }

    /**
     * All CRUD(Create, Read, Update, Delete) Operations
     */

    public void addStoreId(String storeId) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(KEY_STORE_ID, storeId); // ADD NOTIFICATION ID

        // Inserting Row
        db.insert(TABLE_SHARED_DATA, null, values);
        db.close(); // Closing database connection
    }


    public void addNotificationID(String notificatioId) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(KEY_NOTIFICATION_ID, notificatioId); // ADD NOTIFICATION ID

        // Inserting Row
        db.insert(TABLE_NOTIFICATION_DATA, null, values);
        db.close(); // Closing database connection
    }

    // Getting single contact
//    Contact getContact(int id) {
//        SQLiteDatabase db = this.getReadableDatabase();
//
//        Cursor cursor = db.query(TABLE_CONTACTS, new String[] { KEY_ID,
//                        KEY_NAME, KEY_PH_NO }, KEY_ID + "=?",
//                new String[] { String.valueOf(id) }, null, null, null, null);
//        if (cursor != null)
//            cursor.moveToFirst();
//
//        Contact contact = new Contact(Integer.parseInt(cursor.getString(0)),
//                cursor.getString(1), cursor.getString(2));
//        // return contact
//        return contact;
//    }

    // Getting All Contacts
    public List<String> getAllNotification() {
        List<String> notificationList = new ArrayList<String>();
        // Select All Query
        String selectQuery = "SELECT  * FROM " + TABLE_NOTIFICATION_DATA;
        try {
            SQLiteDatabase db = this.getWritableDatabase();
            Cursor cursor = db.rawQuery(selectQuery, null);

            // looping through all rows and adding to list
            if (cursor.moveToFirst()) {
                do {

                    notificationList.add(cursor.getString(0));
//                Contact contact = new Contact();
//                contact.setID(Integer.parseInt(cursor.getString(0)));
//                contact.setName(cursor.getString(1));
//                contact.setPhoneNumber(cursor.getString(2));
                    // Adding contact to list
//                contactList.add(contact);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        // return contact list
        return notificationList;
    }

    public int updateStoreId(String storeId) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(KEY_STORE_ID, storeId);

        // updating row
        return db.update(TABLE_SHARED_DATA, values, null, null);
    }

    // Updating single contact
//    public int updateContact(Contact contact) {
//        SQLiteDatabase db = this.getWritableDatabase();
//
//        ContentValues values = new ContentValues();
//        values.put(KEY_NAME, contact.getName());
//        values.put(KEY_PH_NO, contact.getPhoneNumber());
//
//        // updating row
//        return db.update(TABLE_CONTACTS, values, KEY_ID + " = ?",
//                new String[] { String.valueOf(contact.getID()) });
//    }

    // Deleting single contact
    public void deleteNotification(String notificationID) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_NOTIFICATION_DATA, KEY_NOTIFICATION_ID + " = ?",
                new String[]{notificationID});
        db.close();
    }


    // Getting contacts Count
//    public int getContactsCount() {
//        String countQuery = "SELECT  * FROM " + TABLE_CONTACTS;
//        SQLiteDatabase db = this.getReadableDatabase();
//        Cursor cursor = db.rawQuery(countQuery, null);
//        cursor.close();
//
//        // return count
//        return cursor.getCount();
//    }


}
