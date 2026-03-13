package org.example.ss12.service;

import org.example.ss12.dto.request.ImportExportRequest;
import org.example.ss12.dto.request.SupplyCreateRequest;
import org.example.ss12.entity.Supply;

import java.util.List;

public interface SupplyService {

    Supply createSupply(SupplyCreateRequest request);

    Supply updateSupply(Long id, SupplyCreateRequest request);

    void deleteSupply(Long id);

    List<Supply> getAll();

    List<Supply> searchByName(String name);

    void importSupply(Long id, ImportExportRequest request);

    void exportSupply(Long id, ImportExportRequest request);
}
