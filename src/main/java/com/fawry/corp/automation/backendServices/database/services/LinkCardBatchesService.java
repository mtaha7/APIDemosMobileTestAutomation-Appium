package com.fawry.corp.automation.backendServices.database.services;

import com.fawry.corp.automation.backendServices.database.daos.LinkCardCleanUpBatchesDao;
import com.fawry.corp.automation.dataModels.LinkCardDM;

import java.sql.SQLException;

public class LinkCardBatchesService {

    public void cleanUpEmployeeCardData(LinkCardDM linkCardDM) throws SQLException, ClassNotFoundException {
        LinkCardCleanUpBatchesDao dAO = new LinkCardCleanUpBatchesDao();
        dAO.cleanUpEmployeeCardData(linkCardDM);
    }
}
