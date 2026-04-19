package com.example.keyclockswihhcsv.service;

import com.example.keyclockswihhcsv.dto.UserDTO;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public interface ExcelService {

    public List<UserDTO> readUsers(InputStream fileStream) throws Exception;
    public void exportTemplate(String fileName ) throws IOException;
}
