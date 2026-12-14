package com.example.finallexam.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.finallexam.model.Product;
import com.example.finallexam.model.User;
import com.example.finallexam.model.WishlistItem;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "final_exam_shop.db";
    private static final int DATABASE_VERSION = 1;

    // Table Names
    private static final String TABLE_USERS = "users";
    private static final String TABLE_PRODUCTS = "products";
    private static final String TABLE_WISHLIST = "wishlist";

    // Users Table Columns
    private static final String KEY_USER_ID = "id";
    private static final String KEY_USER_USERNAME = "username";
    private static final String KEY_USER_EMAIL = "email";
    private static final String KEY_USER_PASSWORD = "password";
    private static final String KEY_USER_FULL_NAME = "full_name";

    // Products Table Columns
    private static final String KEY_PRODUCT_ID = "id";
    private static final String KEY_PRODUCT_NAME = "name";
    private static final String KEY_PRODUCT_TYPE = "type";
    private static final String KEY_PRODUCT_PRICE = "price";
    private static final String KEY_PRODUCT_DESCRIPTION = "description";
    private static final String KEY_PRODUCT_IMAGE = "image_name";

    // Wishlist Table Columns
    private static final String KEY_WISHLIST_ID = "id";
    private static final String KEY_WISHLIST_USER_ID = "user_id";
    private static final String KEY_WISHLIST_PRODUCT_ID = "product_id";
    private static final String KEY_WISHLIST_CREATED_AT = "created_at";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create Users Table
        String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
                + KEY_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + KEY_USER_USERNAME + " TEXT UNIQUE NOT NULL, "
                + KEY_USER_EMAIL + " TEXT, "
                + KEY_USER_PASSWORD + " TEXT NOT NULL, "
                + KEY_USER_FULL_NAME + " TEXT" + ")";
        db.execSQL(CREATE_USERS_TABLE);

        // Create Products Table
        String CREATE_PRODUCTS_TABLE = "CREATE TABLE " + TABLE_PRODUCTS + "("
                + KEY_PRODUCT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + KEY_PRODUCT_NAME + " TEXT NOT NULL, "
                + KEY_PRODUCT_TYPE + " TEXT NOT NULL, "
                + KEY_PRODUCT_PRICE + " REAL NOT NULL, "
                + KEY_PRODUCT_DESCRIPTION + " TEXT, "
                + KEY_PRODUCT_IMAGE + " TEXT" + ")";
        db.execSQL(CREATE_PRODUCTS_TABLE);

        // Create Wishlist Table
        String CREATE_WISHLIST_TABLE = "CREATE TABLE " + TABLE_WISHLIST + "("
                + KEY_WISHLIST_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + KEY_WISHLIST_USER_ID + " INTEGER NOT NULL, "
                + KEY_WISHLIST_PRODUCT_ID + " INTEGER NOT NULL, "
                + KEY_WISHLIST_CREATED_AT + " DATETIME DEFAULT CURRENT_TIMESTAMP, "
                + "UNIQUE(" + KEY_WISHLIST_USER_ID + ", " + KEY_WISHLIST_PRODUCT_ID + ")" + ")";
        db.execSQL(CREATE_WISHLIST_TABLE);

        // Seed initial product catalog
        seedProducts(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_WISHLIST);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    private void seedProducts(SQLiteDatabase db) {
        insertProductSeed(db, "Smartphone Pro Max", "Gadget", 8500.00, "Flagship smartphone with OLED display and triple camera system", "ic_gadget");
        insertProductSeed(db, "Smart Watch Active", "Gadget", 2500.00, "Fitness smartwatch with heart rate and GPS tracking", "ic_gadget");
        insertProductSeed(db, "Wireless Earbuds", "Gadget", 950.00, "True wireless earbuds with active noise cancellation", "ic_gadget");
        insertProductSeed(db, "Tablet Air 11", "Gadget", 6800.00, "Lightweight tablet for productivity and entertainment", "ic_gadget");
        insertProductSeed(db, "Gaming Handheld Console", "Gadget", 12000.00, "Portable gaming console with high-performance graphics", "ic_gadget");

        insertProductSeed(db, "Bluetooth Speaker Portable", "Electronics", 800.00, "Waterproof Bluetooth speaker with deep bass output", "ic_electronics");
        insertProductSeed(db, "4K Ultra HD Monitor", "Electronics", 15000.00, "32-inch 4K HDR monitor with IPS color accuracy", "ic_electronics");
        insertProductSeed(db, "Noise Cancelling Headphones", "Electronics", 3500.00, "Over-ear wireless headphones with 30-hour battery life", "ic_electronics");
        insertProductSeed(db, "Mechanical Keyboard RGB", "Electronics", 1200.00, "Tactile mechanical keyboard with custom RGB backlighting", "ic_electronics");
        insertProductSeed(db, "HD Web Camera 1080p", "Electronics", 650.00, "Full HD webcam with dual microphones for streaming", "ic_electronics");

        insertProductSeed(db, "Leather Jacket Classic", "Fashion", 4500.00, "Genuine leather jacket with sleek modern fit", "ic_fashion");
        insertProductSeed(db, "Running Sneakers Pro", "Fashion", 1800.00, "Breathable and cushioned running shoes for sports", "ic_fashion");
        insertProductSeed(db, "Classic Wristwatch Gold", "Fashion", 5500.00, "Elegant quartz watch with stainless steel gold strap", "ic_fashion");
        insertProductSeed(db, "Canvas Travel Backpack", "Fashion", 750.00, "Durable water-resistant canvas backpack for everyday use", "ic_fashion");

        insertProductSeed(db, "Smart LED Desk Lamp", "Home", 450.00, "Dimmable LED desk lamp with wireless smartphone charging pad", "ic_home");
        insertProductSeed(db, "Robotic Vacuum Cleaner", "Home", 9800.00, "Smart robot vacuum with app scheduling and auto charging", "ic_home");
        insertProductSeed(db, "Air Purifier HEPA", "Home", 3200.00, "Quiet air purifier with HEPA filter for clean indoor air", "ic_home");
        insertProductSeed(db, "Electric Coffee Maker", "Home", 1400.00, "Automatic drip coffee maker with thermal carafe", "ic_home");
    }

    private void insertProductSeed(SQLiteDatabase db, String name, String type, double price, String description, String imageName) {
        ContentValues values = new ContentValues();
        values.put(KEY_PRODUCT_NAME, name);
        values.put(KEY_PRODUCT_TYPE, type);
        values.put(KEY_PRODUCT_PRICE, price);
        values.put(KEY_PRODUCT_DESCRIPTION, description);
        values.put(KEY_PRODUCT_IMAGE, imageName);
        db.insert(TABLE_PRODUCTS, null, values);
    }

    // --- User Operations ---

    public long registerUser(User user) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_USER_USERNAME, user.getUsername().trim());
        values.put(KEY_USER_EMAIL, user.getEmail().trim());
        values.put(KEY_USER_PASSWORD, user.getPassword());
        values.put(KEY_USER_FULL_NAME, user.getFullName().trim());

        long userId = db.insert(TABLE_USERS, null, values);
        return userId;
    }

    public User checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        User user = null;
        String selection = "(" + KEY_USER_USERNAME + "=? OR " + KEY_USER_EMAIL + "=?) AND " + KEY_USER_PASSWORD + "=?";
        String[] selectionArgs = new String[]{username.trim(), username.trim(), password};

        Cursor cursor = db.query(TABLE_USERS, null, selection, selectionArgs, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            user = new User(
                    cursor.getLong(cursor.getColumnIndexOrThrow(KEY_USER_ID)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_USER_USERNAME)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_USER_EMAIL)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_USER_PASSWORD)),
                    cursor.getString(cursor.getColumnIndexOrThrow(KEY_USER_FULL_NAME))
            );
            cursor.close();
        }
        return user;
    }

    public boolean isUsernameExists(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = KEY_USER_USERNAME + "=?";
        String[] selectionArgs = new String[]{username.trim()};
        Cursor cursor = db.query(TABLE_USERS, new String[]{KEY_USER_ID}, selection, selectionArgs, null, null, null);
        boolean exists = (cursor != null && cursor.getCount() > 0);
        if (cursor != null) {
            cursor.close();
        }
        return exists;
    }

    // --- Product Search & Filtering ---

    public List<Product> searchProducts(long userId, String query, String typeFilter, Double minPrice, Double maxPrice) {
        List<Product> productList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        StringBuilder selection = new StringBuilder("1=1");
        List<String> selectionArgs = new ArrayList<>();

        if (query != null && !query.trim().isEmpty()) {
            selection.append(" AND (").append(KEY_PRODUCT_NAME).append(" LIKE ? OR ").append(KEY_PRODUCT_DESCRIPTION).append(" LIKE ?)");
            String wildcardQuery = "%" + query.trim() + "%";
            selectionArgs.add(wildcardQuery);
            selectionArgs.add(wildcardQuery);
        }

        if (typeFilter != null && !typeFilter.trim().isEmpty() && !typeFilter.equalsIgnoreCase("All")) {
            selection.append(" AND ").append(KEY_PRODUCT_TYPE).append(" = ?");
            selectionArgs.add(typeFilter.trim());
        }

        if (minPrice != null && minPrice >= 0) {
            selection.append(" AND ").append(KEY_PRODUCT_PRICE).append(" >= ?");
            selectionArgs.add(String.valueOf(minPrice));
        }

        if (maxPrice != null && maxPrice > 0) {
            selection.append(" AND ").append(KEY_PRODUCT_PRICE).append(" <= ?");
            selectionArgs.add(String.valueOf(maxPrice));
        }

        Cursor cursor = db.query(TABLE_PRODUCTS, null, selection.toString(),
                selectionArgs.toArray(new String[0]), null, null, KEY_PRODUCT_NAME + " ASC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                long productId = cursor.getLong(cursor.getColumnIndexOrThrow(KEY_PRODUCT_ID));
                Product product = new Product(
                        productId,
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_PRODUCT_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_PRODUCT_TYPE)),
                        cursor.getDouble(cursor.getColumnIndexOrThrow(KEY_PRODUCT_PRICE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_PRODUCT_DESCRIPTION)),
                        cursor.getString(cursor.getColumnIndexOrThrow(KEY_PRODUCT_IMAGE))
                );

                if (userId > 0) {
                    product.setInWishlist(isInWishlist(userId, productId));
                }
                productList.add(product);
            } while (cursor.moveToNext());
            cursor.close();
        }

        return productList;
    }

    // --- Wishlist Operations ---

    public boolean addToWishlist(long userId, long productId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_WISHLIST_USER_ID, userId);
        values.put(KEY_WISHLIST_PRODUCT_ID, productId);

        long result = db.insertWithOnConflict(TABLE_WISHLIST, null, values, SQLiteDatabase.CONFLICT_IGNORE);
        return result != -1;
    }

    public boolean removeFromWishlist(long userId, long productId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_WISHLIST, KEY_WISHLIST_USER_ID + "=? AND " + KEY_WISHLIST_PRODUCT_ID + "=?",
                new String[]{String.valueOf(userId), String.valueOf(productId)});
        return rows > 0;
    }

    public boolean isInWishlist(long userId, long productId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = KEY_WISHLIST_USER_ID + "=? AND " + KEY_WISHLIST_PRODUCT_ID + "=?";
        String[] selectionArgs = new String[]{String.valueOf(userId), String.valueOf(productId)};

        Cursor cursor = db.query(TABLE_WISHLIST, new String[]{KEY_WISHLIST_ID}, selection, selectionArgs, null, null, null);
        boolean exists = (cursor != null && cursor.getCount() > 0);
        if (cursor != null) {
            cursor.close();
        }
        return exists;
    }

    public List<WishlistItem> getWishlistByUserId(long userId) {
        List<WishlistItem> wishlist = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT w." + KEY_WISHLIST_ID + " AS wishlist_id, w." + KEY_WISHLIST_CREATED_AT + " AS created_at, "
                + "p." + KEY_PRODUCT_ID + " AS product_id, p." + KEY_PRODUCT_NAME + " AS product_name, "
                + "p." + KEY_PRODUCT_TYPE + " AS product_type, p." + KEY_PRODUCT_PRICE + " AS product_price, "
                + "p." + KEY_PRODUCT_DESCRIPTION + " AS product_desc, p." + KEY_PRODUCT_IMAGE + " AS product_img "
                + "FROM " + TABLE_WISHLIST + " w "
                + "JOIN " + TABLE_PRODUCTS + " p ON w." + KEY_WISHLIST_PRODUCT_ID + " = p." + KEY_PRODUCT_ID + " "
                + "WHERE w." + KEY_WISHLIST_USER_ID + " = ? "
                + "ORDER BY w." + KEY_WISHLIST_CREATED_AT + " DESC";

        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});
        if (cursor != null && cursor.moveToFirst()) {
            do {
                long wishlistId = cursor.getLong(cursor.getColumnIndexOrThrow("wishlist_id"));
                String createdAt = cursor.getString(cursor.getColumnIndexOrThrow("created_at"));

                long productId = cursor.getLong(cursor.getColumnIndexOrThrow("product_id"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("product_name"));
                String type = cursor.getString(cursor.getColumnIndexOrThrow("product_type"));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow("product_price"));
                String desc = cursor.getString(cursor.getColumnIndexOrThrow("product_desc"));
                String img = cursor.getString(cursor.getColumnIndexOrThrow("product_img"));

                Product product = new Product(productId, name, type, price, desc, img);
                product.setInWishlist(true);

                WishlistItem item = new WishlistItem(wishlistId, userId, productId, product, createdAt);
                wishlist.add(item);
            } while (cursor.moveToNext());
            cursor.close();
        }
        return wishlist;
    }

    public int getWishlistCount(long userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT COUNT(*) FROM " + TABLE_WISHLIST + " WHERE " + KEY_WISHLIST_USER_ID + "=?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});
        int count = 0;
        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0);
            cursor.close();
        }
        return count;
    }
}
