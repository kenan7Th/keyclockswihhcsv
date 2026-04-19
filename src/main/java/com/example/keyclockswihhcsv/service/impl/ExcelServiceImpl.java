package com.example.keyclockswihhcsv.service.impl;

import com.example.keyclockswihhcsv.dto.UserDTO;
import com.example.keyclockswihhcsv.service.ExcelService;
import com.example.keyclockswihhcsv.service.UserService;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import java.io.*;
import java.util.*;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExcelServiceImpl implements ExcelService {

    public void exportTemplate(String fileName ) throws IOException {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("User_Import_Template");


            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);


            String[] columns = {"Username", "Email", "First Name", "Last Name", "Password"};


            Row headerRow = sheet.createRow(0);
//desing
            for (int i = 0; i < columns.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerStyle);


                sheet.autoSizeColumn(i);
            }

            // store the file in Hard
            try (FileOutputStream fileOut = new FileOutputStream(fileName)) {
                workbook.write(fileOut);
            }
        }
    }

    public List<UserDTO> readUsers(InputStream fileStream) throws Exception {
        List<UserDTO> users = new ArrayList<>();


        try (Workbook workbook = WorkbookFactory.create(fileStream)) {
            Sheet sheet = workbook.getSheetAt(0);


            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);


                if (row == null) continue;

                UserDTO user = new UserDTO();


                user.setUsername(getCellValue(row.getCell(0)));
                user.setEmail(getCellValue(row.getCell(1)));
                user.setFirstName(getCellValue(row.getCell(2)));
                user.setLastName(getCellValue(row.getCell(3)));
                user.setPassword(getCellValue(row.getCell(4)));

                //
                if (!user.getUsername().isEmpty()) {
                    users.add(user);
                }
            }
        }
        return users;
    }



    //
    private String getCellValue(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                //
                return String.valueOf((long) cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            default:
                return "";
        }
    }
}