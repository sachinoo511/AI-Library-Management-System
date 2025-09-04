# fetch_data.py

import mysql.connector
import pandas as pd

def get_db_connection():
    try:
        connection = mysql.connector.connect(
            host="localhost",
            database="lms",
            user="springstudent",
            password="springstudent"
        )
        if connection.is_connected():
            print("Connected to the database.")
        return connection
    except mysql.connector.Error as err:
        print(f"Error: {err}")
        return None

def fetch_browsing_history():
    connection = get_db_connection()
    if connection is None:
        print("Failed to connect to the database.")
        return None

    try:
        query = """
            SELECT user_id, book_id, COUNT(*) as view_count
            FROM browsing_history
            GROUP BY user_id, book_id
        """
        data = pd.read_sql(query, connection)
        print("Data fetched successfully:")
        print(data.head())  # Print first few rows to verify
        return data
    except Exception as e:
        print(f"Error fetching data: {e}")
    finally:
        if connection.is_connected():
            connection.close()
            print("Database connection closed.")

def fetch_all_books():
    connection = get_db_connection()
    if connection is None:
        print("Failed to connect to the database.")
        return None

    try:
        query = "SELECT id FROM books"
        books = pd.read_sql(query, connection)["id"].tolist()
        print("Fetched all book IDs:", books)
        return books
    except Exception as e:
        print(f"Error fetching book IDs: {e}")
    finally:
        if connection.is_connected():
            connection.close()
            print("Database connection closed.")

# Run this script to test database connectivity and data retrieval
if __name__ == "__main__":
    fetch_browsing_history()
    fetch_all_books()
