package com.fawry.corp.automation.backendServices.database.services;

import com.fawry.corp.automation.backendServices.database.daos.CorporateCreationOnTheFlySettingsDao;
import com.fawry.corp.automation.backendServices.database.daos.CorporatesDao;
import com.fawry.corp.automation.dataModels.CorporateDM;
import java.sql.SQLException;


public class CorporatesService {


    public CorporateDM getAddedCorporate(CorporateDM corporateDM) throws SQLException, ClassNotFoundException {
        CorporatesDao dAO = new CorporatesDao();
        CorporateDM addCorporate = dAO.getAddedCorporate(corporateDM);
        return addCorporate;
    }

    public void setOnTheFlySettings(CorporateDM corporateDM) throws SQLException, ClassNotFoundException {
        CorporateCreationOnTheFlySettingsDao dAO = new CorporateCreationOnTheFlySettingsDao();
        dAO.setOnTheFlySettings(corporateDM);
    }
}
