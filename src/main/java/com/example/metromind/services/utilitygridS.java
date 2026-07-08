package com.example.metromind.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import com.example.metromind.entity.utilitygridE;

import com.example.metromind.repository.utilitygridR;

import java.util.*;

@Service
public class utilitygridS {
 @Autowired
    private utilitygridR rep3;
public utilitygridE saveData(utilitygridE data){
    return rep3.save(data);
}
public List<utilitygridE> getAllData(){
    return rep3.findAll();
}
   public utilitygridE getUserDetails(int id){
    return rep3.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found"));
   }
public utilitygridE updateDatabase(int id,utilitygridE data){

        utilitygridE viewData= rep3.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found"));
             viewData.setGridName(data.getGridName());
    viewData.setGridType(data.getGridType());
    viewData.setDistrict(data.getDistrict());
    viewData.setCapacityUnits(data.getCapacityUnits());
    viewData.setCurrentLoad(data.getCurrentLoad());
    viewData.setStatus(data.getStatus());

             return rep3.save(viewData);
}
public utilitygridE getDelete(int id){


    utilitygridE ent3=rep3.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"USER NOT FOUND"));
    rep3.delete(ent3);
    return ent3;
}

   
}

