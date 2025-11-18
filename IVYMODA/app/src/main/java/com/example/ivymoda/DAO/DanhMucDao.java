package com.example.ivymoda.DAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.ivymoda.Entity.DanhMuc;
import java.util.List;

@Dao
public interface DanhMucDao {
    @Insert
    void insertDanhMuc(DanhMuc danhMuc);
    @Update
    void updateDanhMuc(DanhMuc category);

    @Query("SELECT * FROM danhmuc")
    List<DanhMuc> getAllDanhMuc();

    // Bạn có thể thêm các hàm khác sau này như delete, update...
    @Query("DELETE FROM danhmuc WHERE id = :id")
    void deleteDanhMuc(int id);
}