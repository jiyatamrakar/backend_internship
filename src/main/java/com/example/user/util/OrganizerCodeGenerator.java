package com.example.user.util;

import com.example.user.repository.OrganizerRepository;
import org.springframework.stereotype.Component;


import java.text.DecimalFormat;


@Component
public class OrganizerCodeGenerator {
    private final OrganizerRepository repository;
private final DecimalFormat df = new DecimalFormat("00000");


public OrganizerCodeGenerator(OrganizerRepository repository) {
this.repository = repository;
}


public synchronized String nextCode() {
long count = repository.count();
return "ORG" + df.format(count + 1);
 
}
 public String generateNextCode(String lastCode) {

        if (lastCode == null || lastCode.isEmpty()) {
            return "ORG00001";
        }

       
        int num = Integer.parseInt(lastCode.substring(3));
        num++;

        return String.format("ORG%05d", num);
    }
}
