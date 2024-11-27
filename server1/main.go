package main

import (
		"log"
		"net/http"
		"server1/db"
		"server1/handler"
		"server1/middleware"
		"server1/repository"

		"github.com/gorilla/mux"
)

func main() {
		database := db.Connect()
		defer database.Close()

		repo := &repository.TeacherRepository{DB: database}
		teacherHandler := &handler.TeacherHandler{Repo: repo}

		r := mux.NewRouter()

		r.Use(middleware.LoggingMiddleware)

		r.HandleFunc("/api/teachers", teacherHandler.GetAllTeachers).Methods("GET")
		r.HandleFunc("/api/teachers/{id}", teacherHandler.GetTeacherByID).Methods("GET")

		log.Println("Server running on port 8080")
		log.Fatal(http.ListenAndServe(":8080", r))
}
