package com.example.sqlitedb

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.os.Build.VERSION

class DBHelper (context: Context) : SQLiteOpenHelper(context, DBNAME, null, VER){
    override fun onCreate(db: SQLiteDatabase?) {
        val query = "create table $TABLENAME(id integer primary key, name text, harga float)"
        db?.execSQL(query)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        val query = "drop table if exists" + TABLENAME + ""
        db?.execSQL(query)
    }

    companion object{
        const val DBNAME = "shop.db"
        const val TABLENAME = "buku"
        const val VER = 1
    }
}