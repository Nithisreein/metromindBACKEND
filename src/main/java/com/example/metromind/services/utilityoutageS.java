package com.example.metromind.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import com.example.metromind.entity.utilityoutageE;

import com.example.metromind.repository.utilityoutageR;
import java.util.*;

@Service
public class utilityoutageS {
@Autowired
    private utilityoutageR rep4;
public utilityoutageE saveData(utilityoutageE data){
    return rep4.save(data);
}
public List<utilityoutageE> getAllData(){
    return rep4.findAll();
}
   public utilityoutageE getUserDetails(int id){
    return rep4.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found"));
   }
public utilityoutageE updateDatabase(int id,utilityoutageE data){

        utilityoutageE viewData= rep4.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found"));
             viewData.setOutageType(data.getOutageType());
             viewData.setAffectedArea(data.getAffectedArea());
             viewData.setStartTime(data.getStartTime());
             viewData.setStatus(data.getStatus());
             viewData.setSeverity(data.getSeverity());

             return rep4.save(viewData);
}
public utilityoutageE getDelete(int id){


    utilityoutageE ent4=rep4.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"USER NOT FOUND"));
    rep4.delete(ent4);
    return ent4;
}

   
}

