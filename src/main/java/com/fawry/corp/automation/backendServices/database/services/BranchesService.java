package com.fawry.corp.automation.backendServices.database.services;

import com.fawry.corp.automation.backendServices.database.daos.BranchesDao;
import com.fawry.corp.automation.dataModels.BranchDM;
import java.sql.SQLException;

public class BranchesService {


    public BranchDM getAddedBranch(BranchDM branchDM) throws SQLException, ClassNotFoundException {
        BranchesDao dAO = new BranchesDao();
        BranchDM addBranch = dAO.getAddedBranch(branchDM);
        return addBranch;
    }
}
