from flask import Flask, request, jsonify
from model import recommend_books  # Ensure that recommend_books is properly defined in your model file

app = Flask(__name__)

@app.route('/')
def home():
    return "Welcome to the recommendation API!"

@app.route('/recommend', methods=['POST'])
def recommend():
    # Parse JSON from the request
    data = request.get_json()
    user_id = data.get("user_id")
    num_recommendations = data.get("num_recommendations", 5)  # Optional, default to 5

    if not user_id:
        return jsonify({"error": "User ID is required"}), 400

    # Call your recommendation function with user_id and num_recommendations
    recommendations = recommend_books(user_id, num_recommendations)
    return jsonify({"recommendations": recommendations})

if __name__ == '__main__':
    app.run(debug=True)