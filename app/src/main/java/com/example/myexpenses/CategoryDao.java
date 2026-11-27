package com.example.myexpenses;
import androidx.lifecycle.LiveData; import androidx.room.*; import java.util.List;
@Dao public interface CategoryDao { @Insert long insert(Category c); @Delete void delete(Category c); @Query("SELECT c.id,c.name,c.budget,COALESCE(SUM(e.amount),0) AS total FROM categories c LEFT JOIN expenses e ON c.id=e.category_id GROUP BY c.id,c.name,c.budget ORDER BY c.id DESC") LiveData<List<CategoryTotal>> getCategoriesWithTotal(); }
