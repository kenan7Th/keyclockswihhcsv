package com.example.keyclockswihhcsv.service;

import com.example.keyclockswihhcsv.dto.UserDTO;
import org.keycloak.admin.client.Keycloak;


public interface UserService {
    public void createUser(UserDTO userRecord,String myrealm,Keycloak keycloak);



}
