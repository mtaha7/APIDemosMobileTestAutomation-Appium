package org.scfhs.unified.solution.automation.utils;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;
import com.fasterxml.jackson.dataformat.csv.CsvSchema;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;

import java.io.*;
import java.util.*;

public class CsvHandler {
    // this method retrieve the list of data which are mapped with column name key
    public List<Object> retrieveSpecificData(File file, String columnName) throws Exception{
        List<Object> columnData=new ArrayList<>();
        ArrayList<Map<Object,Object>> list=loadDataFromCsv(file);
        int i;
        for (i=0;i<list.size();i++) {
            // this object mapper for any object and convert any object to map
            ObjectMapper oMapper = new ObjectMapper();
            Map<Object, Object> map2 = oMapper.convertValue(list.get(i), Map.class);

            // adding multiple values which are mapped with specific column to list of objects
            columnData.add(map2.get(columnName));
        }
        return columnData;
    }

    //Reading Data from File
    public List<Object> readDataFromSpecificColumn(String fileName,String columnName) throws Exception {
        // return the last modified file on specific folder
        File file=new File(fileName);
        // retrieve the data with given file name and column name
        List <Object> DataRetrieved=retrieveSpecificData(file,columnName);

        return DataRetrieved;
    }

    //this method which made to read all data from csv file and putted it on array list of map
    // map all each row with columns keys and put all on array list
    // nots keys are considers as Headers of CSV sheet
    public  static ArrayList<Map<Object,Object>>  loadDataFromCsv(File file) throws Exception {
        ArrayList<Map<Object,Object>> Object = new ArrayList<Map<Object,Object>>();
        CSVReader reader = new CSVReader(new FileReader(file)) ;
        // read all data and put on list of array of string
        List<String[]> r = reader.readAll();
        // get keys of headers from first rows
        String [] keys=   r.get(0);
        // create list of string to put array of keys on it
        List<String> keysFromFile = new ArrayList<>();
        int sizeArray=keys.length;
        //put array of keys on the keysFromFile list
        keysFromFile.addAll(Arrays.asList(keys));
        // this loops is made to loop on list of rows
        for(int d = 1; d < r.size(); d++) {
            // put each row on list
            List<String> row = new ArrayList<>();
            String[] rowArr =r.get(d);
            //put array of rows on the row list
            row.addAll(Arrays.asList(rowArr));
            // validate if size of each row less than the size of keys header
            // if the below condition is true adding new cell to row with value null
            if (row.size()<sizeArray) {
                row.add(null);
            }
            // create map to map each key on the header with cell value on the row
            Map<Object, Object> mp	 = new HashMap<>();
            for( int i = 0; i < keysFromFile.size(); i++) {
                // this condition  for checking the cell blank on the row which mapped with specific key
                if (row.get(i)==null ||row.get(i).isEmpty())
                {
                    mp.put(keysFromFile.get(i).trim(), null);
                }else {
                    mp.put(keysFromFile.get(i).trim(), row.get(i).trim());
                }
            }
            // after looping for each row , adding the map into arraylist
            Object.add(mp);
        }
        // return
        return Object;
    }

    public static void csvWriter(List<HashMap<String, String>> listOfMap, Writer writer) throws Exception {
        CsvSchema schema = null;
        CsvSchema.Builder schemaBuilder = CsvSchema.builder();
        if (listOfMap != null && !listOfMap.isEmpty()) {
            for (String col : listOfMap.get(0).keySet()) {
                schemaBuilder.addColumn(col);
            }
            schema = schemaBuilder.build().withLineSeparator("\r").withHeader();
        }
        CsvMapper mapper = new CsvMapper();
        mapper.writer(schema).writeValues(writer).writeAll(listOfMap);
        writer.flush();
    }

    public static void writeٌRow(String filePath,ArrayList<ArrayList<String>> fileData,String headerIndex) throws IOException
    {
        File file = new File(filePath);
        try {
            // create FileWriter object with file as parameter
            FileWriter outputFile = new FileWriter(file);

            // create CSVWriter object fileWriter object as parameter
            CSVWriter writer = new CSVWriter(outputFile);
            String[] nextLine = {"\n"};
            writer.writeNext(nextLine);
            for(int i = 0; i<fileData.size();i++)
            {
                String[] columnData = {fileData.get(i).toString().trim()};
                writer.writeNext(columnData);
            }

            // closing writer connection
            writer.close();
        }
        catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
