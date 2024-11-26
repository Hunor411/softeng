package main

import (
		"log"
		"net/http"
		"server1/db"
		"server1/handler"
		"server1/repository"

		"github.com/gorilla/mux"
)

func main() {
		// Adatbázis kapcsolat
		database := db.Connect()
		defer database.Close()

		// Repository és Handler
		repo := &repository.TeacherRepository{DB: database}
		teacherHandler := &handler.TeacherHandler{Repo: repo}

		// Router
		r := mux.NewRouter()
		r.HandleFunc("/api/teachers", teacherHandler.GetAllTeachers).Methods("GET")
		r.HandleFunc("/api/teachers/{id}", teacherHandler.GetTeacherByID).Methods("GET")

		// Szerver indítása
		log.Println("Server running on port 8080")
		log.Fatal(http.ListenAndServe(":8080", r))
}
