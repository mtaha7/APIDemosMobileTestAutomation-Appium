package com.fawry.corp.automation.backendServices.database.daos;


import com.fawry.corp.automation.backendServices.database.DBConnection;
import com.fawry.corp.automation.constants.GeneralConstants;
import com.fawry.corp.automation.constants.database.BranchesDBTable;
import com.fawry.corp.automation.dataModels.BranchDM;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;


public class BranchesDao {

    public BranchDM getAddedBranch(BranchDM branchDM) throws SQLException, ClassNotFoundException {

        //open database connection to CORP DB
        DBConnection conn = new DBConnection();
        Connection mfcConnection = conn.openConnection(GeneralConstants.CORP_DB_NAME);

        //Create DB Query to selected added/updated program
        StringBuilder queryCond = new StringBuilder();
        queryCond.append("select br.code branch_code ,br.name branch_name,br.address branch_address\n" +
                "from sme_branch br inner join sme corp\n" +
                "on br.sme_id = corp.sme_id\n" +
                "where ");
        queryCond.append("br.code = '");
        queryCond.append(branchDM.getBranchCode());
        queryCond.append("'");
        queryCond.append(" and corp.code = '");
        queryCond.append(branchDM.getCorpCode());
        queryCond.append("'");


        // Execute query
        ResultSet result = conn.executeQueryAndGetRS(mfcConnection, queryCond.toString());

        // fill data returned from DB into data model
        BranchDM branchInDBDM = new BranchDM();
        result.next();

        branchInDBDM.setBranchCode(result.getString(BranchesDBTable.BRANCH_CODE));
        branchInDBDM.setBranchName(result.getString(BranchesDBTable.BRANCH_NAME));
        branchInDBDM.setBranchAddress(result.getString(BranchesDBTable.BRANCH_ADDRESS));

        //close db connection
        conn.closeDBConnection(mfcConnection);

        return branchInDBDM;
    }
}
