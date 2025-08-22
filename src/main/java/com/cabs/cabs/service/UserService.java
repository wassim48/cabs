package com.cabs.cabs.service;

import com.cabs.cabs.entity.CabinetAdmin;
import com.cabs.cabs.entity.PlatformAdmin;

import java.util.List;

public interface UserService {

    List<CabinetAdmin> FindAllCabinetAdmins();
    List<PlatformAdmin> FindAllPlatformAdmins();
    PlatformAdmin CreatePlatformAdmin(PlatformAdmin platformAdmin);

}
