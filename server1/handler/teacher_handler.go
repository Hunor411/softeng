package handler

import (
	"encoding/json"
	"net/http"
	"strconv"
	"server1/repository"

	"github.com/gorilla/mux"
)

type TeacherHandler struct {
		Repo *repository.TeacherRepository
}

func (h *TeacherHandler) GetTeacherByID(w http.ResponseWriter, r *http.Request) {
		vars := mux.Vars(r)
		id, err := strconv.Atoi(vars["id"])
		if err != nil {
			http.Error(w, "Invalid ID", http.StatusBadRequest)
			return
		}

		teacher, err := h.Repo.GetByID(id)
		if err != nil {
			http.Error(w, "Teacher not found", http.StatusNotFound)
			return
		}

		w.Header().Set("Content-Type", "application/json")
		json.NewEncoder(w).Encode(teacher)
}

func (h *TeacherHandler) GetAllTeachers(w http.ResponseWriter, r *http.Request) {
		teachers, err := h.Repo.GetAll()
		if err != nil {
			http.Error(w, "Error fetching teachers", http.StatusInternalServerError)
			return
		}

		w.Header().Set("Content-Type", "application/json")
		json.NewEncoder(w).Encode(teachers)
}
