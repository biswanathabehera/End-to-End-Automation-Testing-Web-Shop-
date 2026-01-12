package Utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;

public class ExcelUtils {

    public static Object[][] getData(String path, String sheetName) throws Exception {

        FileInputStream fis = new FileInputStream(path);
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sheet = wb.getSheet(sheetName);

        int rows = sheet.getPhysicalNumberOfRows();
        int cols = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[rows - 1][cols];

        DataFormatter formatter = new DataFormatter();

        for (int i = 1; i < rows; i++) {

            Row row = sheet.getRow(i);
            if (row == null) {
                continue; // skip empty row
            }

            for (int j = 0; j < cols; j++) {

                Cell cell = row.getCell(j);

                if (cell == null) {
                    data[i - 1][j] = "";   // empty cell safe handling
                } else {
                    data[i - 1][j] = formatter.formatCellValue(cell);
                }
            }
        }

        wb.close();
        fis.close();
        return data;
    }
}
