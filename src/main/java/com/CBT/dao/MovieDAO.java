package com.CBT.dao;

import com.CBT.model.Movie;
import com.CBT.util.DBConnection;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MovieDAO {
    public void addMovies(Movie movie){
        String insertSql="insert into ticketbookingsystem.movies(0,?,?,?,?,?,?)";
        try
        {
            DataSource con = DBConnection.getConnection();
            PreparedStatement psm1 = con.(insertSql);

            //set data
            psm1.setInt(1,movie.getId());
            psm1.setString (2,movie.getTitle());
            psm1.setString(3,movie.getLanguage());
            psm1.setString(4, movie.getDuration_min());
            psm1.setString(5, movie.getCertification());
            psm1.setString(6, movie.getStatus());
            psm1.setString(5, movie.getCreated_at());
         
            psm1.executeUpdate();//insert data to emp-table

        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
