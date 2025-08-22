package com.cabs.cabs.service;

import com.cabs.cabs.entity.CabinetManager;
import com.cabs.cabs.entity.PlatformAdmin;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CabinetManagerService {

    CabinetManager CreateCabinetManager(CabinetManager cabinetManager);

    List<CabinetManager> FindAllCabinetManagers();

    Optional<CabinetManager> FindCabinetManagerById (UUID id);

    CabinetManager UpdateCabinetManager(UUID id, CabinetManager cabinetManager);

    void DeleteCabinetManager(UUID id);


}
