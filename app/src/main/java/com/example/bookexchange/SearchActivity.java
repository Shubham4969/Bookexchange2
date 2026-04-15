package com.example.bookexchange;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SearchActivity extends AppCompatActivity {

    EditText searchInput;
    RecyclerView recyclerView;
    BookAdapter adapter;

    ArrayList<Book> bookList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        searchInput = findViewById(R.id.searchInput);
        recyclerView = findViewById(R.id.searchRecycler);

        // ✅ Sample Data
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
        bookList.add(new Book("IT ENDS WITH US","₹300","Good", R.drawable.book2,"admin"));
        bookList.add(new Book("IT STARTS WITH US","₹320","New", R.drawable.book3,"admin"));
        bookList.add(new Book("THE MIDNIGHT LIBRARY","₹290","Good", R.drawable.book4,"admin"));
        bookList.add(new Book("THE ALCHEMIST SPECIAL","₹350","New", R.drawable.book5,"admin"));
        bookList.add(new Book("THE POWER OF NOW","₹250","Good", R.drawable.book6,"admin"));
        bookList.add(new Book("THINK AND GROW RICH","₹220","Fair", R.drawable.book7,"admin"));
        bookList.add(new Book("RICH DAD POOR DAD","₹260","Good", R.drawable.book8,"admin"));
        bookList.add(new Book("THE PSYCHOLOGY OF MONEY","₹300","New", R.drawable.book9,"admin"));


        adapter = new BookAdapter(this, bookList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // 🔍 Search using adapter filter
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }
}