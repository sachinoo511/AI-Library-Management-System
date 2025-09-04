import joblib
from fetch_data import fetch_user_book_interactions

# Load the saved model
model = joblib.load('models/recommendation_model.pkl')

def recommend_books(user_id, num_recommendations=5):
    # Fetch all unique book IDs
    all_books = fetch_user_book_interactions()['book_id'].unique()
    
    # Predict ratings for each book for the given user
    recommendations = []
    for book_id in all_books:
        predicted_rating = model.predict(user_id, book_id).est
        recommendations.append((book_id, predicted_rating))

    # Sort by predicted rating in descending order
    recommendations.sort(key=lambda x: x[1], reverse=True)

    # Return the top N recommendations
    recommended_books = [book_id for book_id, _ in recommendations[:num_recommendations]]
    return recommended_books

# Example usage
print(recommend_books(user_id=1, num_recommendations=5))
