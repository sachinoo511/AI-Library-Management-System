# model.py

import joblib
from fetch_data import fetch_browsing_history, fetch_all_books

# Load the saved model
model = joblib.load('models/recommendation_model.pkl')

def recommend_books(user_id, num_recommendations=5):
    # Fetch all book IDs to generate predictions for each
    all_books = fetch_all_books()
    if not all_books:
        print("No books found in the database.")
        return []

    # Predict ratings for each book for the given user
    recommendations = []
    for book_id in all_books:
        predicted_rating = model.predict(user_id, book_id).est
        recommendations.append((book_id, predicted_rating))

    # Sort books by predicted rating in descending order
    recommendations.sort(key=lambda x: x[1], reverse=True)

    # Return the top N recommendations
    recommended_books = [book_id for book_id, _ in recommendations[:num_recommendations]]
    return recommended_books

# Run a test recommendation
if __name__ == "__main__":
    user_id = 1  # Example user ID for testing
    recommendations = recommend_books(user_id, 5)
    print(f"Top recommendations for user {user_id}:", recommendations)
