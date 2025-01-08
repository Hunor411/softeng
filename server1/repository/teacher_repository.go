package repository

import (
	"database/sql"
	"server1/model"
)

type TeacherRepository struct {
		DB *sql.DB
}

func (r *TeacherRepository) GetByID(id int) (*model.Teacher, error) {
		row := r.DB.QueryRow("SELECT id, name, subject, email FROM teacher WHERE id = $1", id)

		var teacher model.Teacher
		err := row.Scan(&teacher.ID, &teacher.Name, &teacher.Subject, &teacher.Email)
		if err != nil {
			return nil, err
		}
		return &teacher, nil
}

func (r *TeacherRepository) GetAll() ([]model.Teacher, error) {
		rows, err := r.DB.Query("SELECT id, name, subject, email FROM teacher")
		if err != nil {
			return nil, err
		}
		defer rows.Close()

		var teachers []model.Teacher
		for rows.Next() {
			var teacher model.Teacher
			err := rows.Scan(&teacher.ID, &teacher.Name, &teacher.Subject, &teacher.Email)
			if err != nil {
				return nil, err
			}
			teachers = append(teachers, teacher)
		}
		return teachers, nil
}
