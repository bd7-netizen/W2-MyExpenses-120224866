package com.example.myexpenses;
import androidx.lifecycle.LiveData; import androidx.room.*; import java.util.List;
@Dao public interface ExpenseDao { @Insert void insert(Expense e); @Delete void delete(Expense e); @Query("SELECT * FROM expenses WHERE category_id=:categoryId ORDER BY createdAt DESC") LiveData<List<Expense>> getByCategory(int categoryId); }
