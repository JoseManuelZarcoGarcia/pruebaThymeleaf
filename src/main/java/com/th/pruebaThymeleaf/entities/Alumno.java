package com.th.pruebaThymeleaf.entities;


import java.time.LocalDate;

import jakarta.persistence.*;

@Entity
@Table(name = "alumnos", schema = "prueba")
public class Alumno {
	
	//Atrivutos
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Alumno;
	private String nombre;
    private String apellido1;
    private String apellido2;
    private LocalDate fechaNacimiento;
    private String dni_nif;
    
    
    //Getters and setters
    
    public Long getId_Alumno() {
		return id_Alumno;
	}


	public void setId_Alumno(Long id_Alumno) {
		this.id_Alumno = id_Alumno;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getApellido1() {
		return apellido1;
	}


	public void setApellido1(String apellido1) {
		this.apellido1 = apellido1;
	}


	public String getApellido2() {
		return apellido2;
	}


	public void setApellido2(String apellido2) {
		this.apellido2 = apellido2;
	}


	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}


	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}


	public String getDni_nif() {
		return dni_nif;
	}


	public void setDni_nif(String dni_nif) {
		this.dni_nif = dni_nif;
	}


	
	//Constructores

    public Alumno() {}
    
    public Alumno(Long id_Alumno, String nombre, String apellido1, String apellido2, LocalDate fechaNacimiento,
			String dni_nif) {
		super();
		this.id_Alumno = id_Alumno;
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.fechaNacimiento = fechaNacimiento;
		this.dni_nif = dni_nif;
	}
}
