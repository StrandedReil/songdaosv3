package org.example;

import org.example.dao.CategoryDao;
import org.example.dao.SongDao;
import org.example.db.DatabaseInitializer;
import org.example.model.Category;
import org.example.model.Song;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        DatabaseInitializer initializer = new DatabaseInitializer();
        initializer.createTableIfNeeded();


        // categories test


        SongDao songDao = new SongDao();


        List<Song> listOfSongsWithCategory = songDao.findAllWithCategory();
        for (int i = 0; i < listOfSongsWithCategory.size(); i++) {
            System.out.println(listOfSongsWithCategory.get(i)); // shows id=0 cuz im not returning ids
        }
        System.out.println();
        List<Song> songsWithCategoryRock = songDao.findByCategoryId(1);
        for (Song songs: songsWithCategoryRock){
            System.out.println(songs);
        }
        System.out.println();

        SongDao.updateTitle(4, "Good Hello Bye");

        SongDao.deleteById(5);

    }
}
