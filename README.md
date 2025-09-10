# MySQL to MongoDB example
This project contains a simple example to show how to convert your MySQL
database into a MongoDB database. It reads one row from the movies table
in MySQL and joins it with the stars table to get the information for
each star in the movie. 

It creates a new collection in MongoDB using the existing myNewDB from
[the MongoDB example](https://github.com/drjhero/cs122b-project4-mongodb-example).
You may wish to create a new database in MongoDB that is better named.

Lastly it creates a new Document from the MySQL data and inserts that
Document into MongoDB in a collection called movies.

Simply run the main method in src -> main -> java.com.cs122b.Main to
see this in action. You should be able to run:
```db.getCollectionNames()```
from the Mongo Shell to see that a new 'movies' collection was created
for you. Then you can run:
```db.movies.find()```
to see the new Document the method wrote to Mongo.
```
[
  {
    _id: ObjectId('68c0f812cb2b151f7e2992ab'),
    movie_id: 'tt0094859',
    title: 'Chief Zabu',
    year: 2016,
    director: 'Neil Cohen',
    stars: [
      { star_id: 'nm5923559', name: 'Susan Aufhauser', birthYear: 0 },
      { star_id: 'nm0003352', name: 'Fima Noveck', birth_year: 1918 },
      { star_id: 'nm0697910', name: 'Frank Prinzi', birth_year: 0 },
      {
        star_id: 'nm0307255',
        name: 'Allen Garfield',
        birth_year: 1939
      },
      { star_id: 'nm0500274', name: 'Norman Leigh', birth_year: 1930 },
      { star_id: 'nm0491590', name: 'Ed Lauter', birth_year: 1938 },
      { star_id: 'nm7331075', name: 'Nancy Zuker', birth_year: 0 },
      { star_id: 'nm0169649', name: 'Neil Cohen', birth_year: 0 },
      { star_id: 'nm0635649', name: 'Zack Norman', birth_year: 0 },
      { star_id: 'nm0033458', name: 'Allan Arbus', birth_year: 1918 }
    ]
  }
]
```
## Important Note
This code lab made a decision to put all the stars in the same document
as the movie information. Perhaps you may do the same for genre
information, etc. Note however that this may make looking for star
information difficult since you will need to handle the fact that a
single star will appear in more than one movie.

It is your responsibility in this project to develop your own schema
for how to represent the normalized MySQL schema in a NoSQL language like
MongoDB. There are many fine ways to do this so don't stress too hard
about getting the 'perfect' schema.