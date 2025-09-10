package com.cs122b;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.InsertOneResult;
import org.bson.BsonString;
import org.bson.BsonValue;
import org.bson.Document;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Retrieves necessary info from one movie from MySQL and writes it as a document to MongoDB
public class Main {
    private static final String QUERY =
            """
                        SELECT
                            movies.id,
                            title,
                            year,
                            director,
                            star_id,
                            name,
                            birthYear
                        FROM movies
                        INNER JOIN stars_in_movies ON (movies.id = stars_in_movies.movie_id)
                        INNER JOIN stars ON (stars.id = stars_in_movies.star_id)
                        WHERE movies.id = "tt0094859"
                        GROUP BY 1, 2, 3, 4, 5, 6, 7;
                    """;

    public static void main(String[] args) throws SQLException {
        Document movieDocument = readOneMovieFromMySql();
        writeOneMovieToMongo(movieDocument);
    }

    private static void writeOneMovieToMongo(Document movieDocument) {
        String uri = "mongodb://testuser:MyPassword6@localhost:27017";
        try (MongoClient mongoClient = MongoClients.create(uri)) {
            // This reuses the myNewDB database from the Mongo tutorial. You may want to create a better named database
            MongoDatabase myNewDB = mongoClient.getDatabase("myNewDB");
            myNewDB.createCollection("movies");
            MongoCollection<Document> moviesCollection = myNewDB.getCollection("movies");
            moviesCollection.insertOne(movieDocument);
        }
    }

    private static Document readOneMovieFromMySql() throws SQLException {
        // Change this to your own mysql username and password
        String loginUser = "mytestuser";
        String loginPasswd = "My6Password";
        String loginUrl = "jdbc:mysql://localhost:3306/moviedb";
        try (Connection connection = DriverManager.getConnection(loginUrl, loginUser, loginPasswd);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(QUERY)) {
            if (!resultSet.next()) {
                return null;
            }
            String movieId = resultSet.getString("id");
            String title = resultSet.getString("title");
            int year = resultSet.getInt("year");
            String director = resultSet.getString("director");
            String starId = resultSet.getString("star_id");
            String name = resultSet.getString("name");
            Integer birthYear = resultSet.getInt("birthYear");
            Document movieDocument = new Document("movie_id", movieId)
                    .append("title", title)
                    .append("year", year)
                    .append("director", director);
            Document starDocument = new Document("star_id", starId).append("name", name).append("birthYear", birthYear);
            List<Document> starDocuments = new ArrayList<>();
            starDocuments.add(starDocument);
            while (resultSet.next()) {
                starDocument = new Document("star_id", resultSet.getString("star_id"))
                        .append("name", resultSet.getString("name"))
                        .append("birth_year", resultSet.getInt("birthYear"));
                starDocuments.add(starDocument);
            }
            return movieDocument.append("stars", starDocuments);
        }
    }
}