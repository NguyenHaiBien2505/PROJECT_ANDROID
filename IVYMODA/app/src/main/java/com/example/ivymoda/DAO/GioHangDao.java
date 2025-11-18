package com.example.ivymoda.DAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.ivymoda.Entity.GioHang;

@Dao
public interface GioHangDao {
    @Query("SELECT * FROM GioHang WHERE maTaiKhoan = :maTaiKhoan")
    GioHang getByTaiKhoan(int maTaiKhoan);

    @Insert
    void insert(GioHang gh);

    @Update
    void update(GioHang gh);

    @Delete
    void delete(GioHang gh);
}