package com.assignment.utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class CSVReaderUtil {
    public static List<Map<String, String>> read(String path) {
        List<Map<String, String>> list = new ArrayList<>();
        try (FileReader reader = new FileReader(path);
             CSVParser parser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {
            for (CSVRecord rec : parser) {
                Map<String, String> row = new HashMap<>();
                for (String header : parser.getHeaderMap().keySet()) {
                    row.put(header, rec.get(header));
                }
                list.add(row);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}
