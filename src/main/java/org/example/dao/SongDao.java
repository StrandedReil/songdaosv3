package org.example.dao;

import org.example.db.DatabaseConfig;
import org.example.model.Song;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SongDao {
    public int create(Song song){
        String sqlQuery = "INSERT INTO songs (title, artist, category_id) VALUES (?, ?, ?)";
        try(
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(sqlQuery, PreparedStatement.RETURN_GENERATED_KEYS)
        ){
            statement.setString(1, song.getTitle());
            statement.setString(2, song.getArtist());
            statement.setInt(3, song.getCategoryId());
            statement.executeUpdate();

            try(ResultSet keys = statement.getGeneratedKeys()){
                if(keys.next()){
                    return keys.getInt(1);
                }
            }
            throw new RuntimeException("No ID");
        }
        catch (SQLException e){
            throw new RuntimeException("Category not saved " + e);
        }
    }

    public void deleteAll(){
        String sqlQuery = "DELETE FROM songs";
        try(
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(sqlQuery)
        ){
            statement.executeUpdate();
        }
        catch (SQLException e){
            throw new RuntimeException("Cannot delete");
        }
    }

    public List<Song> findAllWithCategory(){
        String sqlQuery = "SELECT * FROM songs JOIN categories ON songs.category_id = categories.id ORDER BY title ASC;";
        try(
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(sqlQuery);
                ResultSet resultSet = statement.executeQuery()
        ){
            List<Song> songsWithCategory = new ArrayList<>();
            while(resultSet.next()) { // kol yra rows
                Song song = new Song(resultSet.getString(2), resultSet.getInt(4), resultSet.getString(3));
                songsWithCategory.add(song);
            }
            return songsWithCategory;
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    public List<Song> findByCategoryId(int categoryId){
        String sqlQuery = "SELECT * FROM songs JOIN categories ON songs.category_id = categories.id WHERE category_id = " + categoryId;
        try(
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(sqlQuery);
                ResultSet resultSet = statement.executeQuery()){
            List<Song> songsInCategory = new ArrayList<>();
            while (resultSet.next()) {
                Song song = new Song(resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3), resultSet.getInt(4));
                songsInCategory.add(song);
            }
            return songsInCategory;
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    public static void updateTitle(int songId, String newTitle){
        String sqlQuery = "UPDATE songs SET title = " + '"' + newTitle + '"'+ " WHERE id = " + songId;
        try(
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(sqlQuery);
        ){

            statement.executeUpdate();

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    public static void deleteById(int songId) {
        String sqlQuery = "DELETE FROM songs WHERE id =" + songId;
        try(
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement = connection.prepareStatement(sqlQuery);
        ){

            statement.executeUpdate();

        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

}