package uce.edu.examen.application;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.criteria.CriteriaBuilder.In;
import jakarta.transaction.Transactional;
import uce.edu.examen.application.Representation.VehiculoRepresentation;
import uce.edu.examen.domain.Vehiculo;
import uce.edu.examen.infraestructure.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {
    @Inject
    VehiculoRepository vehiculoRepository;

    private VehiculoRepresentation mapperToVe (Vehiculo vehiculo) {
        VehiculoRepresentation vehicul = new VehiculoRepresentation();
        vehicul.id = vehiculo.id;
        vehicul.marca = vehiculo.marca;
        vehicul.modelo = vehiculo.modelo;
        vehicul.chasis = vehiculo.chasis;
        vehicul.fechaFabricacion = vehiculo.fechaFabricacion;
        vehicul.fechaMatricula = vehiculo.fechaMatricula;
        return vehicul;
    }
    private Vehiculo mapperToRe(VehiculoRepresentation  vehiculoR) {
        Vehiculo vehicul = new Vehiculo();
        vehicul.id = vehiculoR.id;
        vehicul.marca = vehiculoR.marca;
        vehicul.modelo = vehiculoR.modelo;
        vehicul.chasis = vehiculoR.chasis;
        vehicul.fechaFabricacion = vehiculoR.fechaFabricacion;
        vehicul.fechaMatricula = vehiculoR.fechaMatricula;
        return vehicul;
    }
    @Transactional
    public void crearVehiculo(VehiculoRepresentation vehic){
        this.vehiculoRepository.persist((this.mapperToRe(vehic)));
    }

    public VehiculoRepresentation buscarPorId(Integer id){
        return this.mapperToVe(this.vehiculoRepository.findById(id.longValue()));
    }

    public List<VehiculoRepresentation> todos(){
        List<VehiculoRepresentation> lisTodos = new ArrayList<>();
        for(Vehiculo veh : this.vehiculoRepository.listAll()){
            lisTodos.add(this.mapperToVe(veh));
        }
        return lisTodos;
    }

    @Transactional
    public void eliminar(Integer id){
        this.vehiculoRepository.deleteById(id.longValue());
    }

}