package com.videojuego.backend.service;
/*
import com.videojuego.backend.dto.MedicamentoRequest;
import com.videojuego.backend.dto.MedicineRespose;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MediamentoService {

    @Autowired
    MedicamentoRepository medicamentoRepository;

    public List<Medicamento> getContaining(String name){
            return medicamentoRepository.findByNameContainingIgnoreCase(name);
    }

    public Optional<Medicamento> updateMedicine(Integer id, Medicamento medicamento) {
        Optional<Medicamento> existingMedicamento = medicamentoRepository.findById(id);

        if (existingMedicamento.isPresent()) {
            Medicamento medicamentoToUpdate = existingMedicamento.get();
            if (medicamento.getNombre() != null && !medicamento.getNombre().isEmpty()) {
                medicamentoToUpdate.setNombre(medicamento.getNombre());
            }
            if (medicamento.getPrecio() != null) {
                medicamentoToUpdate.setPrecio(medicamento.getPrecio());
            }
            if (medicamento.getStock() >= 0) {
                medicamentoToUpdate.setStock(medicamento.getStock());
            }
            // Guardamos el medicamento actualizado
            medicamentoRepository.save(medicamentoToUpdate);
            return Optional.of(medicamentoToUpdate);
        }
        return Optional.empty();
    }

    public boolean deleteMedicine(Integer id) {
        Optional<Medicamento> medicine = medicamentoRepository.findById(id);

        if (medicine.isPresent()) {
            // Eliminamos el medicamento de la base de datos
            medicamentoRepository.delete(medicine.get());
            return true;
        }
        return false;
    }

    public boolean existsByNombre(String nombre) {
        return medicamentoRepository.existsByName(nombre);
    }

    public Medicamento createMedicamento(MedicamentoRequest medicamentoRequest) {
        if (medicamentoRequest.getNombre() == null || medicamentoRequest.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del medicamento no puede estar vacío");
        }

        if (medicamentoRequest.getPrecio() == null || medicamentoRequest.getPrecio() <= 0) {
            throw new IllegalArgumentException("El precio del medicamento debe ser mayor que 0");
        }

        if (medicamentoRequest.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }

        if (medicamentoRepository.existsByName(medicamentoRequest.getNombre())) {
            throw new IllegalArgumentException("Ya existe un medicamento con ese nombre");
        }

        Medicamento medicamento = new Medicamento();
        medicamento.setNombre(medicamentoRequest.getNombre());
        medicamento.setPrecio(medicamentoRequest.getPrecio());
        medicamento.setStock(medicamentoRequest.getStock());

        return medicamentoRepository.save(medicamento);
    }

    public List<MedicineRespose> getAll(){
        List<Medicamento> allMedicine= medicamentoRepository.findAll();
        List<MedicineRespose> medicineResposes= allMedicine.stream()
                .map(med -> new MedicineRespose(med.getNombre(), med.getPrecio(), med.getStock()))
                .collect(Collectors.toList());
        return medicineResposes;

    }

    public Optional<Medicamento> findByName(String nombre){
        System.out.println("Buscando medicamento con nombre: " + nombre);
        return medicamentoRepository.findByNameIgnoreCase(nombre);
    }

}*/
