package com.fawry.corp.automation.backendServices.database.daos;


import com.fawry.corp.automation.backendServices.database.DBConnection;
import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.dataModels.LinkCardDM;
import java.sql.Connection;
import java.sql.SQLException;


public class LinkCardCleanUpBatchesDao {

    public void cleanUpEmployeeCardData(LinkCardDM linkCardDM) throws SQLException, ClassNotFoundException {

        //open database connection to CORP DB
        DBConnection conn = new DBConnection();
        Connection corpConnection = conn.openConnection(GeneralConstants.CORP_DB_NAME);

        //Create DB Query
        StringBuilder queryCond = new StringBuilder();
        queryCond.append("DELETE FROM ACCOUNT WHERE ACCOUNT_NUMBER IN (SELECT A.ACCOUNT_NUMBER FROM ACCOUNT A INNER JOIN ACCOUNT_TYPE T\n" +
                "ON A.ACCOUNT_TYPE_ID = T.ACCOUNT_TYPE_ID\n" +
                "INNER JOIN SME_EMPLOYEE E\n" +
                "ON A.EMPLOYEE_ID = E.EMPLOYEE_ID\n" +
                "WHERE ");
        queryCond.append("E.MOBILE_NUMBER = '");
        queryCond.append(linkCardDM.getMobileNum());
        queryCond.append("' AND T.TYPE = '");
        queryCond.append(linkCardDM.getAccountType() + "')");

        // Execute query
        conn.executeQueryWithNoRs(corpConnection, queryCond.toString());
        conn.executeQueryWithNoRs(corpConnection, "COMMIT");
    }
}
