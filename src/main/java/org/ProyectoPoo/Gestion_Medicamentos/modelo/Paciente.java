package org.ProyectoPoo.Gestion_Medicamentos.modelo;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.ManyToAny;
import org.junit.ClassRule;
import org.openxava.annotations.Hidden;
import org.openxava.annotations.Required;

import javax.persistence.*;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import java.time.LocalDate;
@Entity
@Getter
@Setter

public class Paciente {
    @Id
    @Hidden
    @GeneratedValue(generator = "system-uuid")
    @GenericGenerator(name = "system-uuid", strategy = "uuid")
    private String idPaciente;

    @Column(name= "nombres_paciente", length = 30, nullable = false)
    @Required(message = "El nombre del paciente no puede quedar vacio.")
    private String nombres;

    @Column(name= "apellidos_paciente", length = 30, nullable = false)
    @Required(message = "El apellido del estudiante no puede quedar vacio.")
    private String apellidos;

    @Column(name= "fecha_nac", nullable = false)
    @Required(message = "La Fecha de nacimiento del paciente no puede quedar vacia.")
    private LocalDate fechaNac;

    @ManyToOne
    @JoinColumn(name = "idmedicamento")
    @Required(message = "Seleccione un medicamento")
    private Medicamento id_medicamento;

    // @Column(nullable = false)
    //@Min(value = 0, message = "Promedio debe de ser mayor o igual a 0")
    //@Max(value = 100, message = "Promedio debe de ser menor o igual a 100")
    //private int promedio;




}

