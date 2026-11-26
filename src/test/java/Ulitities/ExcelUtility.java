package Ulitities;





import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

    public static int getRowCount(String file, String sheet)
            throws Exception {

        FileInputStream fi = new FileInputStream(file);
        XSSFWorkbook workbook = new XSSFWorkbook(fi);

        int rowCount = workbook.getSheet(sheet).getLastRowNum();

        workbook.close();
        fi.close();

        return rowCount;
    }

    public static int getCellCount(String file, String sheet, int row)
            throws Exception {

        FileInputStream fi = new FileInputStream(file);
        XSSFWorkbook workbook = new XSSFWorkbook(fi);

        int cellCount = workbook.getSheet(sheet)
                .getRow(row).getLastCellNum();

        workbook.close();
        fi.close();

        return cellCount;
    }

    public static String getCellData(String file, String sheet,
                                      int row, int col)
            throws Exception {

        FileInputStream fi = new FileInputStream(file);
        XSSFWorkbook workbook = new XSSFWorkbook(fi);

        String data = workbook.getSheet(sheet)
                .getRow(row).getCell(col).toString();

        workbook.close();
        fi.close();

        return data;
    }
}

	


