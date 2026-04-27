INSERT INTO "public"."movies" ("id", "certificate_rating", "description", "duration_minutes", "genre", "language", "poster_url", "rating", "release_date", "title")
 VALUES (1, 'U', 'Movie release in 2026', 135, 'Romance', 'Hindi', '', 4.7, '2026-03-20', 'Dhurandhar2');
 INSERT INTO "public"."movies" ("id", "certificate_rating", "description", "duration_minutes", "genre", "language", "poster_url", "rating", "release_date", "title")
 VALUES (2, 'A', 'Movie release in 2020', 120, 'Horror', 'Hindi', '', 4.9, '2020-12-15', 'Pihu');
 INSERT INTO "public"."movies" ("id", "certificate_rating", "description", "duration_minutes", "genre", "language", "poster_url", "rating", "release_date", "title")
 VALUES (3, 'U', 'Movie release in 1994', 135, 'Thriller', 'English', '', 4.8, '1994-06-08', 'Hum Saath Saath Hain');
 INSERT INTO "public"."movies" ("id", "certificate_rating", "description", "duration_minutes", "genre", "language", "poster_url", "rating", "release_date", "title")
 VALUES (4, 'U', 'Movie release in 2022', 135, 'Romance', 'Korean', '', 5.0, '2022-05-20', 'Vivaah');

 INSERT INTO "public"."theatres" ("id", "address", "amenities", "city", "is_active", "name", "pincode", "state")
  VALUES (1, 'Gaur City, Noida', '', 'Noida', 'Y', 'PVR Gaur City','201014', 'Uttar Pradesh');
  INSERT INTO "public"."theatres" ("id", "address", "amenities", "city", "is_active", "name", "pincode", "state")
  VALUES (2, 'Mahagun Mall, Noida', '', 'Noida', 'Y', 'PVR Mahagun','201018', 'Uttar Pradesh');
  INSERT INTO "public"."theatres" ("id", "address", "amenities", "city", "is_active", "name", "pincode", "state")
  VALUES (3, 'Rajhans Cinema, Noida', '', 'Noida', 'N', 'INOX Rajhans','201014', 'Uttar Pradesh');
  INSERT INTO "public"."theatres" ("id", "address", "amenities", "city", "is_active", "name", "pincode", "state")
  VALUES (4, 'US Cinemas, Noida', '', 'Noida', 'Y', 'INOX US Cinemas','201014', 'Uttar Pradesh');

  INSERT INTO "public"."shows" ("id", "available_seats", "base_price", "end_time", "screen_name", "show_date", "start_time", "status", "total_seats", "movie_id", "theatre_id")
   VALUES (40, 150.00, '04:30 PM', 'Screen 1', '202-04-28', '12:00 PM', 'Active', 200, 1, 1);
   INSERT INTO "public"."shows" ("available_seats", "base_price", "end_time", "screen_name", "show_date", "start_time", "status", "total_seats", "movie_id", "theatre_id")
   VALUES (60, 1200.00, '05:30 PM', 'Screen 2', '202-04-25', '1:00 PM', 'Active', 200, 3, 3);
   INSERT INTO "public"."shows" ( "available_seats", "base_price", "end_time", "screen_name", "show_date", "start_time", "status", "total_seats", "movie_id", "theatre_id")
   VALUES (20, 400.00, '02:30 PM', 'Screen 3', '202-04-26', '10:00 AM', 'Active', 150, 2, 2);
