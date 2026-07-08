package com.example.metromind.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import com.example.metromind.entity.trafficzoneE;

import com.example.metromind.repository.trafficzoneR;

import java.util.*;

@Service
public class trafficzoneS {
 @Autowired
    private trafficzoneR rep2;
public trafficzoneE saveData(trafficzoneE data){
    return rep2.save(data);
}
public List<trafficzoneE> getAllData(){
    return rep2.findAll();
}
   public trafficzoneE getUserDetails(int id){
    return rep2.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found"));
   }
public trafficzoneE updateDatabase(int id,trafficzoneE data){

        trafficzoneE viewData= rep2.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found"));
             viewData.setZoneId(data.getZoneId());
             viewData.setZoneName(data.getZoneName());
             viewData.setZoneCode(data.getZoneCode());
             viewData.setDistrict(data.getDistrict());
             viewData.setCurrentCongestionLevel(data.getCurrentCongestionLevel());
             viewData.setSignalCycleSeconds(data.getSignalCycleSeconds());

             return rep2.save(viewData);
}
public trafficzoneE getDelete(int id){


    trafficzoneE ent2=rep2.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"USER NOT FOUND"));
    rep2.delete(ent2);
    return ent2;
}

   
}