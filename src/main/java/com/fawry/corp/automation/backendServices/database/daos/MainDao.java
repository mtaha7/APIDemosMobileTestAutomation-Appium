package com.fawry.corp.automation.backendServices.database.daos;


import java.util.ArrayList;

public class MainDao {

    public String addAnd(ArrayList<String> myquary)
    {
        String newstring="";
        for(int i=0;i<myquary.size();i++)
        {
            newstring+=" AND "+myquary.get(i);
        }
        return newstring;
    }

}
