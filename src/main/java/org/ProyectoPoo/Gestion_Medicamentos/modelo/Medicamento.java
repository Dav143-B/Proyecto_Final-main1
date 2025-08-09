package org.ProyectoPoo.Gestion_Medicamentos.modelo;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.openxava.annotations.Hidden;
import org.openxava.annotations.Required;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

@Entity
@Getter
@Setter
public class Medicamento {

    @Id
    @Hidden
    @GeneratedValue (generator = "system-uuid")
    @GenericGenerator(name= "system-uuid", strategy = "uuid")
    private String idmedicamento;


    @Column(name = "nombre_medicamento", length = 50, nullable = false)
    @Required(message = "El campo de nombre del medicamento es obligatorio.")
    private String nombre;


    @Override
    public String toString()
    {
        return nombre;
    }


}
