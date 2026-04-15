package com.example.bookexchange;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.content.Intent;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    BookAdapter adapter;
    List<Book> bookList;
    EditText searchBook;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // 🔹 MENU
        LinearLayout profileMenu = findViewById(R.id.profileMenu);
        LinearLayout homeMenu = findViewById(R.id.homeMenu);
        LinearLayout searchMenu = findViewById(R.id.searchMenu);
        LinearLayout cartMenu = findViewById(R.id.cartMenu);
        LinearLayout sellMenu = findViewById(R.id.sellMenu);

        profileMenu.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, ProfileActivity.class)));

        homeMenu.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, HomeActivity.class)));

        searchMenu.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, SearchActivity.class)));

        cartMenu.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, CartActivity.class)));

        sellMenu.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, SellActivity.class)));

        // 🔹 INIT
        recyclerView = findViewById(R.id.recyclerBooks);
        searchBook = findViewById(R.id.searchBook);

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        dbHelper = new DBHelper(this);

        loadBooks();

        // 🔍 SEARCH
        searchBook.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (adapter != null) {
                    adapter.getFilter().filter(s.toString()); // 🔥 FIXED
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadBooks() {

        // 🔥 ALWAYS CREATE NEW LIST (IMPORTANT)
        bookList = new ArrayList<>();

        // 🔥 LOAD ALL BOOKS FROM DATABASE (ALL USERS)
        List<Book> dbBooks = dbHelper.getAllBooks();
        if (dbBooks != null) {
            bookList.addAll(dbBooks);
        }

        // 📚 STATIC BOOKS
        bookList.add(new Book("THE HOBBIT","₹300","Good", R.drawable.book1,"admin"));
        bookList.add(new Book("LORD OF THE FLIES","₹220","Fair", R.drawable.book2,"admin"));
        bookList.add(new Book("THE ODYSSEY","₹280","Good", R.drawable.book3,"admin"));
        bookList.add(new Book("WAR AND PEACE","₹600","New", R.drawable.book4,"admin"));
        bookList.add(new Book("ANIMAL FARM","₹180","Good", R.drawable.book5,"admin"));
        bookList.add(new Book("BRAVE NEW WORLD","₹250","New", R.drawable.book6,"admin"));
        bookList.add(new Book("THE SHINING","₹350","Good", R.drawable.book7,"admin"));
        bookList.add(new Book("DRACULA","₹200","Fair", R.drawable.book8,"admin"));
        bookList.add(new Book("FRANKENSTEIN","₹210","Good", R.drawable.book9,"admin"));
        bookList.add(new Book("THE HUNGER GAMES","₹300","New", R.drawable.book10,"admin"));
        bookList.add(new Book("CATCH-22","₹260","Good", R.drawable.book11,"admin"));
        bookList.add(new Book("THE ROAD","₹240","Fair", R.drawable.book12,"admin"));
        bookList.add(new Book("DUNE","₹500","New", R.drawable.book13,"admin"));
        bookList.add(new Book("THE MARTIAN","₹350","Good", R.drawable.book14,"admin"));
        bookList.add(new Book("READY PLAYER ONE","₹320","New", R.drawable.book15,"admin"));
        bookList.add(new Book("THE SILENT PATIENT","₹270","Good", R.drawable.book16,"admin"));


        adapter = new BookAdapter(this, bookList);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadBooks(); // 🔄 REFRESH EVERY TIME
    }
}