package com.fawry.corp.automation.backendServices.database.daos;


import com.fawry.corp.automation.backendServices.database.DBConnection;
import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.CorporateDM;
import java.sql.Connection;
import java.sql.SQLException;


public class CorporateCreationOnTheFlySettingsDao {

    public void setOnTheFlySettings(CorporateDM corporateDM) throws SQLException, ClassNotFoundException {

        //open database connection to CORP DB
        DBConnection conn = new DBConnection();
        Connection corpConnection = conn.openConnection(GeneralConstants.CORP_DB_NAME);

        //Create DB Query
        StringBuilder queryCond = new StringBuilder();
        queryCond.append("update BANK_CONFIGURATION set ON_THE_FLY_SETTINGS_EDITABLE = ");
        queryCond.append("'" + corporateDM.getFlag() + "'");
        queryCond.append(" where bank_code = ");
        queryCond.append("'" + corporateDM.getCorpGwConfig() + "'");

        // Execute query
        conn.executeQueryWithNoRs(corpConnection, queryCond.toString());
        conn.executeQueryWithNoRs(corpConnection, "COMMIT");
    }
}
