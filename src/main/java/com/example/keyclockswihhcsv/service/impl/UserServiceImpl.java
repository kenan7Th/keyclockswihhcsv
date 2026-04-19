package com.example.keyclockswihhcsv.service.impl;


import com.example.keyclockswihhcsv.dto.UserDTO;
import com.example.keyclockswihhcsv.service.UserService;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.ws.rs.core.Response;

@Service
public class UserServiceImpl implements UserService {





    @Override
    public void createUser(UserDTO userRecord,String myrealm,Keycloak keycloak) {

        UserRepresentation user = new UserRepresentation();

        user.setUsername(userRecord.getUsername());
        user.setEmail(userRecord.getEmail());
        user.setFirstName(userRecord.getFirstName());
        user.setLastName(userRecord.getLastName());
        user.setEnabled(true);

        Response response = keycloak.realm(myrealm).users().create(user);

        if (response.getStatus() == 201) {

            String userId = response.getLocation().getPath()
                    .replaceAll(".*/([^/]+)$", "$1");

            CredentialRepresentation password =
                    new CredentialRepresentation();

            password.setTemporary(false);
            password.setType(CredentialRepresentation.PASSWORD);
            password.setValue(userRecord.getPassword());

            keycloak.realm(myrealm)
                    .users()
                    .get(userId)
                    .resetPassword(password);

            System.out.println("User created: " + userRecord.getUsername());

        } else {

            System.out.println("Failed to create user: " + userRecord.getUsername());
            System.out.println("Status: " + response.getStatus());

        }
    }


}