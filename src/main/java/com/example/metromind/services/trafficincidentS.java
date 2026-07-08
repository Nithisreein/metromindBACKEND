package com.example.metromind.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import com.example.metromind.entity.trafficincidentE;
import com.example.metromind.repository.trafficincidentR;

import java.util.*;
@Service
public class trafficincidentS {
 @Autowired
    private trafficincidentR rep6;
public trafficincidentE saveData(trafficincidentE data){
    return rep6.save(data);
}
public List<trafficincidentE>getAllData(){
    return rep6.findAll();
}
   public trafficincidentE getUserDetails(int id){
    return rep6.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found"));
}
public trafficincidentE updateDatabase(int id,trafficincidentE data){
          trafficincidentE viewData=rep6.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found"));
          viewData.setIncidentId(data.getIncidentId());
          viewData.setTitle(data.getTitle());
          viewData.setIncidentType(data.getIncidentType());
          viewData.setSeverity(data.getSeverity());
          viewData.setStatus(data.getStatus());
          viewData.setZoneId(data.getZoneId());
          viewData.setReportedAt(data.getReportedAt());
        viewData.setReportedBy(data.getReportedBy());

        return rep6.save(viewData);
} 
public trafficincidentE getDelete(int id){


    trafficincidentE ent1=rep6.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"USER NOT FOUND"));
    rep6.delete(ent1);
    return ent1;
}
}
