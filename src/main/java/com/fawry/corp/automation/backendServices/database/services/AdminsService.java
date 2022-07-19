package com.fawry.corp.automation.backendServices.database.services;

import com.fawry.corp.automation.backendServices.database.daos.AdminsDao;
import com.fawry.corp.automation.dataModels.AdminDM;
import java.sql.SQLException;

public class AdminsService {


    public AdminDM getAddedAdmin(AdminDM adminDM) throws SQLException, ClassNotFoundException {
        AdminsDao dAO = new AdminsDao();
        AdminDM addAdmin = dAO.getAddedAdmin(adminDM);
        return addAdmin;
    }
}
