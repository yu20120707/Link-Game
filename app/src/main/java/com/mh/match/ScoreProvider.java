package com.mh.match;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;

import com.mh.DataBase.llk_Helper;

public class ScoreProvider extends ContentProvider {

    public static final String AUTHORITY = "com.mh.match.provider";
    public static final Uri CONTENT_URI = Uri.parse("content://" + AUTHORITY + "/score");

    private static final int SCORE = 1;
    private static final UriMatcher URI_MATCHER = new UriMatcher(UriMatcher.NO_MATCH);

    static {
        URI_MATCHER.addURI(AUTHORITY, "score", SCORE);
    }

    private llk_Helper helper;

    @Override
    public boolean onCreate() {
        if (getContext() == null) {
            return false;
        }
        helper = new llk_Helper(getContext());
        return true;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs,
                        String sortOrder) {
        if (URI_MATCHER.match(uri) != SCORE) {
            return null;
        }
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor cursor = db.query("score", projection, selection, selectionArgs, null, null, sortOrder);
        if (getContext() != null && cursor != null) {
            cursor.setNotificationUri(getContext().getContentResolver(), uri);
        }
        return cursor;
    }

    @Override
    public String getType(Uri uri) {
        if (URI_MATCHER.match(uri) == SCORE) {
            return "vnd.android.cursor.dir/vnd.com.mh.match.score";
        }
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }
}
