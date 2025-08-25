package com.cabs.cabs.service.impl;

import com.cabs.cabs.entity.CabinetManager;
import com.cabs.cabs.repository.CabinetManagerRepository;
import com.cabs.cabs.service.CabinetManagerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CabinetManagerServiceImpl implements CabinetManagerService {

    private final CabinetManagerRepository  cabinetManagerRepository ;

    public CabinetManagerServiceImpl(CabinetManagerRepository cabinetmanagerrepository) {
        this.cabinetManagerRepository = cabinetmanagerrepository;
    }

    @Override
    public CabinetManager CreateCabinetManager (CabinetManager cabinetManager)
    {
        return cabinetManagerRepository.save(cabinetManager);
    }

    @Override
    public List<CabinetManager> FindAllCabinetManagers()
    {
        return cabinetManagerRepository.findAll();
    }
    @Override
    public Optional<CabinetManager>  FindCabinetManagerById (UUID id)
    {
        return cabinetManagerRepository.findById(id);
    }
    @Override
    public CabinetManager UpdateCabinetManager(UUID id, CabinetManager cabinetManager)
    {
        CabinetManager existing = cabinetManagerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CabinetManager non trouvé"));

        existing.setFullName(cabinetManager.getFullName());
        existing.setEmail(cabinetManager.getEmail());
        existing.setPhoneNumber((cabinetManager.getPhoneNumber()));

        return cabinetManagerRepository.save(existing);
    }

    @Override
    public void DeleteCabinetManager(UUID id)
    {
        cabinetManagerRepository.deleteById(id);
    }



}
