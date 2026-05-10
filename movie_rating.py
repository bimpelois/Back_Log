from datetime import datetime

movies = {}

while True:
    print("1. Add a Movie")
    print("2. Rate a Movie")
    print("3. Get Average Rating for One Movie")
    print("4. Get Average Ratings of All Movies")
    print("5. Exit")

    choice = input("Enter your choice: ")

    if choice == "1":
        movie_name = input("Enter movie name: ")

        date_added = datetime.now()
        ratings = []

        movies[movie_name] = ratings

        print("Movie added successfully")

    elif choice == "2":
        movie = input("Enter movie name: ")

        if movie in movies:
            rating = int(input("Enter rating: "))

            if rating >= 1 and rating <= 5:
                movies[movie].append(rating)
                print("Rating added")
            else:
                print("Rating must be between 1 and 5")
        else:
            print("Movie not found")

    elif choice == "3":
        movie = input("Enter movie name: ")

        if movie in movies and movies[movie]:
            print(sum(movies[movie]) / len(movies[movie]))

        elif movie in movies:
            print("No ratings yet")

        else:
            print("Movie not found")

    elif choice == "4":

        if not movies:
            print("No movies available")

        else:
            for movie in movies:

                if movies[movie]:
                    average_rating = sum(movies[movie]) / len(movies[movie])
                    print(f"{movie} average rating: {average_rating}")

                else:
                    print(f"{movie} No ratings yet")

    elif choice == "5":
        print("Exiting. Goodbye!")
        break

    else:
        print("Invalid choice")
