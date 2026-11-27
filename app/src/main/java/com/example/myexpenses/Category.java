package com.example.myexpenses;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "categories")
public class Category {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public double budget;

    public Category(String name, double budget) {
        this.name = name;
        this.budget = budget;
    }

    @Ignore
    public Category(int id, String name, double budget) {
        this.id = id;
        this.name = name;
        this.budget = budget;
    }
}