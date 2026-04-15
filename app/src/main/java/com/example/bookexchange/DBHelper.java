package com.example.bookexchange;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "BookDB", null, 4); // 🔥 version updated
    }

    @Override
    public void onCreate(SQLiteDatabase db) {


        db.execSQL("CREATE TABLE users(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "email TEXT UNIQUE, " +
                "password TEXT)");


        db.execSQL("CREATE TABLE books(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT, " +
                "price TEXT, " +
                "condition TEXT, " +
                "image INTEGER, " +
                "userId TEXT)");


        db.execSQL("CREATE TABLE cart(" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT, " +
                "price TEXT, " +
                "condition TEXT, " +
                "image INTEGER, " +
                "userId TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS books");
        db.execSQL("DROP TABLE IF EXISTS cart");
        onCreate(db);
    }


    public boolean insertUser(String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("email", email);
        values.put("password", password);

        long result = db.insert("users", null, values);
        db.close();

        return result != -1;
    }


    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM users WHERE email=? AND password=?",
                new String[]{email, password}
        );

        boolean exists = cursor.getCount() > 0;

        cursor.close();
        db.close();

        return exists;
    }


    public boolean updatePasswordByEmail(String email, String newPassword) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("password", newPassword);

        int rows = db.update(
                "users",
                values,
                "email=?",
                new String[]{email}
        );

        db.close();

        return rows > 0;
    }


    public void insertBook(Book book) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("title", book.getTitle());
        values.put("price", book.getPrice());
        values.put("condition", book.getCondition());
        values.put("image", book.getImage());
        values.put("userId", book.getUserId());

        db.insert("books", null, values);
        db.close();
    }

    public List<Book> getAllBooks() {

        List<Book> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM books", null);

        if (cursor.moveToFirst()) {
            do {
                list.add(new Book(
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getInt(4),
                        cursor.getString(5)
                ));
            } while (cursor.moveToNext());

            cursor.close();
        }

        db.close();
        return list;
    }

    public void deleteBook(String title, String userId) {

        SQLiteDatabase db = this.getWritableDatabase();

        db.delete("books",
                "title=? AND userId=?",
                new String[]{title, userId});

        db.close();
    }



    public void insertCart(Book book, String userId) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("title", book.getTitle());
        values.put("price", book.getPrice());
        values.put("condition", book.getCondition());
        values.put("image", book.getImage());
        values.put("userId", userId);

        db.insert("cart", null, values);
        db.close();
    }

    public List<Book> getCartItems(String userId) {

        List<Book> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM cart WHERE userId=?",
                new String[]{userId}
        );

        if (cursor.moveToFirst()) {
            do {
                list.add(new Book(
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getInt(4),
                        cursor.getString(5)
                ));
            } while (cursor.moveToNext());

            cursor.close();
        }

        db.close();
        return list;
    }
}