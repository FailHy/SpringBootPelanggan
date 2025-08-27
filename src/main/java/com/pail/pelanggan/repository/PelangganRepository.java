package com.pail.pelanggan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pail.pelanggan.model.PelangganModel;
import org.springframework.stereotype.Repository;

@Repository
public interface PelangganRepository extends JpaRepository<PelangganModel, Long> {

}
