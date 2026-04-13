package com.example;

import java.util.*;

public class SearchService {

    public static String search(String query, List<String> docs) {

        for(String doc : docs) {
            if(doc.toLowerCase().contains(query.toLowerCase())) {
                return doc;
            }
        }

        return docs.get(0); // fallback
    }
}
