package com.example.myexpenses;
import androidx.room.*;
@Entity(tableName="expenses",foreignKeys=@ForeignKey(entity=Category.class,parentColumns="id",childColumns="category_id",onDelete=ForeignKey.CASCADE),indices={@Index("category_id")}) public class Expense { @PrimaryKey(autoGenerate=true) public int id; @ColumnInfo(name="category_id") public int categoryId; public String title; public double amount; public long createdAt; public Expense(int categoryId,String title,double amount){this.categoryId=categoryId;this.title=title;this.amount=amount;this.createdAt=System.currentTimeMillis();} }
