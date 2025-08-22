package com.cabs.cabs.service.impl;

import com.cabs.cabs.entity.CabinetAdmin;
import com.cabs.cabs.entity.PlatformAdmin;
import com.cabs.cabs.repository.CabinetAdminRepository;
import com.cabs.cabs.repository.PlatformAdminRepository;
import com.cabs.cabs.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserServiceImpl implements UserService {

    private final CabinetAdminRepository cabinetAdminRepository;
    private final PlatformAdminRepository platformAdminRepository;

    public UserServiceImpl(CabinetAdminRepository cabinetAdminRepository, PlatformAdminRepository platformAdminRepository) {
        this.cabinetAdminRepository = cabinetAdminRepository;
        this.platformAdminRepository = platformAdminRepository;
    }

    public List<CabinetAdmin> FindAllCabinetAdmins()
    {
        return cabinetAdminRepository.findAll();
    }
    public List<PlatformAdmin> FindAllPlatformAdmins() {return platformAdminRepository.findAll();}
    public PlatformAdmin CreatePlatformAdmin(PlatformAdmin platformAdmin)
    {
        return platformAdminRepository.save(platformAdmin);
    }
}
