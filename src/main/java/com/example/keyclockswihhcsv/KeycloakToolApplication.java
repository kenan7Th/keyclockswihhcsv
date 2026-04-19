package com.example.keyclockswihhcsv;

import com.example.keyclockswihhcsv.service.ExcelService;
import com.example.keyclockswihhcsv.service.UserService;
import com.example.keyclockswihhcsv.dto.UserDTO;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@SpringBootApplication
public class KeycloakToolApplication implements CommandLineRunner {

    private final ExcelService excelService;
    private final UserService userService;

    public KeycloakToolApplication(ExcelService excelService, UserService userService) {
        this.excelService = excelService;
        this.userService = userService;
    }

    public static void main(String[] args) {
        SpringApplication.run(KeycloakToolApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        if (args.length < 1) {
            printHelp();
            return;
        }

        String action = args[0];
        Map<String, String> params = parseArgs(args);

        if ("export".equalsIgnoreCase(action)) {
            String fileName = params.getOrDefault("excel-file", "template.xlsx");
            excelService.exportTemplate(fileName);
            System.out.println("  Template IS Created: " + fileName);
        }
        else if ("import".equalsIgnoreCase(action) ) {
//the file paht
            String filePath = params.get("excel-file");
            String url = params.get("url");
            String adminUser = params.get("user");
            String adminPass = params.get("pass");
            String targetRealm = params.get("realm");
            System.out.println("my url: " + url);
            System.out.println("my admin user: " + adminUser);
            System.out.println("my admin pass: " + adminPass);
            System.out.println("my target realm: " + targetRealm);
            System.out.println("my url: " + url);
            System.out.println("my admin user: " + adminUser);
            System.out.println("my admin pass: " + adminPass);
            System.out.println("my target realm: " + targetRealm);
            if(filePath == null|| url ==null || adminUser ==null || adminPass ==null||targetRealm ==null) {

                System.err.println("Please enter all the parameters");
            printHelp();
            return;

            }
            //
            try (InputStream fileStream = new FileInputStream(filePath)) {

                //.connecition Keycloak
                Keycloak keycloak = KeycloakBuilder.builder()
                        .serverUrl(url)
                        //.realm("master")
                        .realm("master")
                        .clientId("admin-cli")
                        .username(adminUser)
                        .password(adminPass)
                        .build();

                System.out.println("Connecting to Keykloak and reading a file ...");


                List<UserDTO> users = excelService.readUsers(fileStream);
                System.out.println("there are  " + users.size() + " users in the excel file.");

                for (UserDTO user : users) {
                    try {

                        userService.createUser(user,targetRealm,keycloak);
                    } catch (Exception e) {
                        System.err.println(" failed to create user [" + user.getUsername() + "]: " + e.getMessage());
                    }
                }
                keycloak.close();

                System.out.println("********.********");

            } catch (java.io.FileNotFoundException e) {
                System.err.println("!!! ERROR:  we could not find the file: " + filePath);
            }
        } else {
            printHelp();
        }
    }
    private Map<String, String> parseArgs(String[] args) {
        Map<String, String> map = new HashMap<>();
        for (String arg : args) {
            if (arg.startsWith("--") && arg.contains("=")) {
                String[] split = arg.substring(2).split("=", 2);
                map.put(split[0], split[1].replace("'", "").replace("\"", ""));
            }
        }
        return map;
    }
    private void printHelp() {
        System.out.println("\n--- Guide ---");
        System.out.println("Usage:");
        System.out.println("  java -jar keycloak.jar export --excel-file='kenan.xlsx'");
        System.out.println("  java -jar keycloak.jar import --excel-file='kenan.xlsx' --url='http://localhost:8080' --user='admin' --pass='admin' --realm='myrealm'");
    }
}