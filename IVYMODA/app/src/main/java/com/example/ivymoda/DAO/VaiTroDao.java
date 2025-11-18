package com.example.ivymoda.DAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.ivymoda.Entity.VaiTro;

import java.util.List;

@Dao
public interface VaiTroDao {
    @Query("SELECT * FROM VaiTro") List<VaiTro> getAll();
    @Insert void insert(VaiTro vt);
    @Update void update(VaiTro vt);
    @Delete void delete(VaiTro vt);
}