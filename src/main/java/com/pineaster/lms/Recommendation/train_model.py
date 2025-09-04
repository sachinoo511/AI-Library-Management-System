    # train_model.py

    from surprise import Dataset, Reader, SVD
    import joblib
    from fetch_data import fetch_browsing_history

    # Fetch browsing history data from the database
    data = fetch_browsing_history()

    # Prepare data for training
    reader = Reader(rating_scale=(1, 10))  # Adjust based on your data
    dataset = Dataset.load_from_df(data[['user_id', 'book_id', 'view_count']], reader)

    # Build the full trainset
    trainset = dataset.build_full_trainset()

    # Train the SVD model
    model = SVD()
    model.fit(trainset)

    # Save the trained model
    joblib.dump(model, 'models/recommendation_model.pkl')
    print("Model trained and saved to 'models/recommendation_model.pkl'")
