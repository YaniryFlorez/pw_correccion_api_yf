package uce.edu.examen.domain;

import java.time.LocalDate;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculo")
@SequenceGenerator(name = "seq_v", sequenceName = "seq_v", allocationSize = 1)
public class Vehiculo extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_v")

    public Integer id;
    public String marca;
    public String modelo;
    public String chasis;
    public LocalDate fechaFabricacion;
    public LocalDate fechaMatricula;
}
