package com.example.eval4zgurley;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.ArrayList;

@Entity(tableName = "entries")
public class PlaylistEntry {
    @PrimaryKey(autoGenerate = true)
    public long id;

    @ColumnInfo
    String artworkUrl;
    @ColumnInfo
    String collectionName;


    @ColumnInfo
    String artistName;

    @ColumnInfo
    String releaseDate;

    @ColumnInfo
    String genreList;

    public PlaylistEntry() {

    }

    public PlaylistEntry(long id, String artworkUrl, String collectionName, String artistName, String releaseDate, String genreList) {
        this.id = id;
        this.artworkUrl = artworkUrl;
        this.collectionName = collectionName;
        this.artistName = artistName;
        this.releaseDate = releaseDate;
        this.genreList = genreList;
    }

    public PlaylistEntry(String artworkUrl, String collectionName, String artistName, String releaseDate, String genreList) {
        this.artworkUrl = artworkUrl;
        this.collectionName = collectionName;
        this.artistName = artistName;
        this.releaseDate = releaseDate;
        this.genreList = genreList;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getArtworkUrl() {
        return artworkUrl;
    }

    public void setArtworkUrl(String artworkUrl) {
        this.artworkUrl = artworkUrl;
    }

    public String getCollectionName() {
        return collectionName;
    }

    public void setCollectionName(String collectionName) {
        this.collectionName = collectionName;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getGenreList() {
        return genreList;
    }

    public void setGenreList(String genreList) {
        this.genreList = genreList;
    }
}
