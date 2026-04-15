package com.example.bookexchange;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.widget.Filter;
import android.widget.Filterable;

import java.util.ArrayList;
import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.BookViewHolder> implements Filterable {

    Context context;
    List<Book> bookList;
    List<Book> bookListFull;

    public BookAdapter(Context context, List<Book> bookList) {
        this.context = context;
        this.bookList = bookList;
        this.bookListFull = new ArrayList<>(bookList);
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.book_item, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {

        Book book = bookList.get(position);

        // ✅ SET DATA
        holder.bookImage.setImageResource(book.getImage());
        holder.bookName.setText(book.getTitle());
        holder.bookPrice.setText(book.getPrice());
        holder.bookCondition.setText(book.getCondition());

        // ✅ CURRENT USER
        SharedPreferences prefs = context.getSharedPreferences("user", Context.MODE_PRIVATE);
        String currentUser = prefs.getString("userId", "");

        // ✅ SHOW EDIT/DELETE ONLY FOR OWNER
        if (book.getUserId().equals(currentUser)) {
            holder.btnEdit.setVisibility(View.VISIBLE);
            holder.btnDelete.setVisibility(View.VISIBLE);
        } else {
            holder.btnEdit.setVisibility(View.GONE);
            holder.btnDelete.setVisibility(View.GONE);
        }

        // ============================
        // 🗑 DELETE BOOK
        // ============================
        holder.btnDelete.setOnClickListener(v -> {

            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            DBHelper dbHelper = new DBHelper(context);
            dbHelper.deleteBook(book.getTitle(), currentUser);

            bookList.remove(pos);
            notifyItemRemoved(pos);

            Toast.makeText(context, "Book Deleted", Toast.LENGTH_SHORT).show();
        });

        // ============================
        // ✏ EDIT BOOK
        // ============================
        holder.btnEdit.setOnClickListener(v -> {

            Intent intent = new Intent(context, SellActivity.class);

            intent.putExtra("title", book.getTitle());
            intent.putExtra("price", book.getPrice());
            intent.putExtra("condition", book.getCondition());
            intent.putExtra("image", book.getImage());

            context.startActivity(intent);
        });

        // ============================
        // 🛒 BUY BOOK (FIXED ✅)
        // ============================
        holder.btnBuy.setOnClickListener(v -> {

            // 🔥 ADD TO CART (MAIN FIX)
            CartManager.addToCart(book);

            // ✅ DEBUG (optional)
            // int size = CartManager.getCartItems().size();

            Toast.makeText(context, "Added to Cart!", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return bookList.size();
    }

    // ============================
    // 🔍 FILTER
    // ============================
    @Override
    public Filter getFilter() {
        return bookFilter;
    }

    private Filter bookFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {

            List<Book> filteredList = new ArrayList<>();

            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(bookListFull);
            } else {
                String pattern = constraint.toString().toLowerCase().trim();

                for (Book item : bookListFull) {
                    if (item.getTitle().toLowerCase().contains(pattern)) {
                        filteredList.add(item);
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            bookList.clear();
            bookList.addAll((List<Book>) results.values);
            notifyDataSetChanged();
        }
    };

    // ============================
    // 🔹 VIEW HOLDER
    // ============================
    public static class BookViewHolder extends RecyclerView.ViewHolder {

        ImageView bookImage;
        TextView bookName, bookPrice, bookCondition;
        Button btnBuy, btnDelete, btnEdit;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);

            bookImage = itemView.findViewById(R.id.bookImage);
            bookName = itemView.findViewById(R.id.bookName);
            bookPrice = itemView.findViewById(R.id.bookPrice);
            bookCondition = itemView.findViewById(R.id.bookCondition);

            btnBuy = itemView.findViewById(R.id.buyButton);
            btnDelete = itemView.findViewById(R.id.deleteButton);
            btnEdit = itemView.findViewById(R.id.editButton);
        }
    }
}