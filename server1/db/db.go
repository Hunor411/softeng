package db

import (
	"database/sql"
	"fmt"
	"log"
	"os"

	_ "github.com/lib/pq"
)

func Connect() *sql.DB {
		host := os.Getenv("DB_HOST")
		port := os.Getenv("DB_PORT")
		user := os.Getenv("DB_USER")
		password := os.Getenv("DB_PASSWORD")
		dbname := os.Getenv("DB_NAME")

		if host == "" || port == "" || user == "" || password == "" || dbname == "" {
			log.Fatal("Missing required environment variables (DB_HOST, DB_PORT, DB_USER, DB_PASSWORD, DB_NAME)")
		}
		log.Println(host, port, user, password, dbname)

		connStr := fmt.Sprintf("host=%s port=%s user=%s password=%s dbname=%s sslmode=disable",
			host, port, user, password, dbname,
		)

		db, err := sql.Open("postgres", connStr)
		if err != nil {
			log.Fatalf("Error connecting to the database: %v", err)
		}

		if err := db.Ping(); err != nil {
			log.Fatalf("Error verifying connection to the database: %v", err)
		}

		fmt.Println("Database connection successful")
		return db
}