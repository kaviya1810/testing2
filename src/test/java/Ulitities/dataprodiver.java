
package Ulitities;

import org.testng.annotations.DataProvider;

public class dataprodiver {

    @DataProvider(name="Sheet1")
    public Object[][] getData() throws Exception {

        String path = System.getProperty("user.dir")
                + "C:\\Users\\Kaviya\\eclipse-workspace\\NeworangeHRM\\target\\task.xlsx";

        int rows = ExcelUtility.getRowCount(path, "Sheet1");
        int cols = ExcelUtility.getCellCount(path, "Sheet1", 1);

        Object[][] data = new Object[rows][cols];

        for(int i = 1; i <= rows; i++) {

            for(int j = 0; j < cols; j++) {

                data[i-1][j] =
                    ExcelUtility.getCellData(path, "Sheet1", i, j);
            }
        }

        return data;
    }
}
