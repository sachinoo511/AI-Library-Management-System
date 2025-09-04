from flask import Flask, request, jsonify

app = Flask(__name__)

# Dummy function to simulate recommendation logic
def recommend_books(user_id, num_recommendations):
    # For illustration, we return recommendations based on user_id
    # In a real scenario, you'd use user_id to fetch recommendations tailored to the user
    recommendations = [user_id + i for i in range(1, num_recommendations + 1)]
    return recommendations

@app.route('/')
def home():
    return "Welcome to the recommendation API!"

@app.route('/recommend', methods=['POST'])
def recommend():
    # Parse JSON from the request
    data = request.get_json()
    user_id = data.get("user_id")
    num_recommendations = data.get("num_recommendations", 5)  # Default to 5 recommendations if not provided

    if not user_id:
        return jsonify({"error": "User ID is required"}), 400

    # Call the recommend_books function with user_id and num_recommendations
    recommendations = recommend_books(user_id, num_recommendations)
    return jsonify({"user_id": user_id, "recommendations": recommendations})

if __name__ == '__main__':
    app.run(debug=True)
