package com.pail.pelanggan.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pail.pelanggan.model.PelangganModel;
import com.pail.pelanggan.repository.PelangganRepository;

@Service
public class PelangganService {
    @Autowired

    private PelangganRepository pelangganRepository;

    public List<PelangganModel> getAllPelanggan() {
        return pelangganRepository.findAll();
    }

    public PelangganModel getPelangganById(Long id) {
        return pelangganRepository.findById(id).orElse(null);
    }

    public PelangganModel createPelanggan(PelangganModel pelanggan) {
        return pelangganRepository.save(pelanggan);
    }

    public void deletePelangan(Long id) {
        pelangganRepository.deleteById(id);
    }
}
