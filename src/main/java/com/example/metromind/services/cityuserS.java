package com.example.metromind.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.metromind.entity.cityuserE;
import com.example.metromind.repository.cityuserR;

@Service
public class cityuserS {
@Autowired
private cityuserR rep;
public cityuserE saveData(cityuserE data){
    return rep.save(data);
}
public List<cityuserE>getAllData(){
    return rep.findAll();
}
   public cityuserE getUserDetails(int id){
    return rep.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found"));
}
    public cityuserE updateDatabase(int id,cityuserE data){
          cityuserE viewData=rep.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"user not found"));
          viewData.setUserId(data.getUserId());
          viewData.setUsername(data.getUsername());
          viewData.setPasswordHash(data.getPasswordHash());
          viewData.setRole(data.getRole());
          viewData.setFullName(data.getFullName());
          viewData.setDistrict(data.getDistrict());
          viewData.setBadgeNumber(data.getBadgeNumber());
          
    
          return rep.save(viewData);
}
public cityuserE getDelete(int id){


    cityuserE ent=rep.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"USER NOT FOUND"));
    rep.delete(ent);
    return ent;
}


  
}
