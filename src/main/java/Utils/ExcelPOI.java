package Utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;

public class ExcelPOI {
    public static List<Map<String,String>> readExcelData(String FilePath, String SheetName) throws IOException{
        List<Map<String,String>> dataList = new ArrayList<>();
        DataFormatter dataformatter = new DataFormatter();

        try(FileInputStream fis = new FileInputStream("D:\\Playwrightlearn\\ParaBankTestAutomation\\ParaBank UI test cases.xlsx");
            Workbook workbook = new XSSFWorkbook(fis)){

            Sheet sheet = workbook.getSheet("");
            if(sheet==null){
                throw new IllegalArgumentException("Sheet "+sheet+ "does not exist in "+FilePath);
            }

            Row headerRow = sheet.getRow(0);
            if(headerRow==null){
                return dataList;
            }

            int totalColumns = headerRow.getLastCellNum();
            int totalRows = headerRow.getRowNum();


            //Extract Headers names from Row 0
            List<String> headers = new ArrayList<>();
            for(int col=0; col< totalColumns;col++){
                Cell cell = headerRow.getCell(col, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                headers.add(dataformatter.formatCellValue(cell).trim());
            }

            //Loop through datarows
            for(int rowIndex =1; rowIndex<=totalRows; rowIndex++){
                Row currentRow = sheet.getRow(rowIndex);
                if(currentRow==null){
                    continue;
                }

                Map<String,String> rowMap = new LinkedHashMap<>();
                for(int col=0;col<totalColumns;col++){
                    Cell cell = currentRow.getCell(col, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
                    String cellValue = dataformatter.formatCellValue(cell).trim();
                    rowMap.put(headers.get(col), cellValue);
                }

                dataList.add(rowMap);
            }

        }
        return dataList;

    }
}
