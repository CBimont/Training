package com.simplicite.objects.Training;

import java.util.*;

import com.simplicite.util.*;
import com.simplicite.util.exceptions.*;
import com.simplicite.util.tools.*;
import org.apache.poi.ss.usermodel.Sheet;

/** Business object TrnSupplier */
public class TrnSupplier extends ObjectDB {
    private static final long serialVersionUID = 1L;
	
    public byte[] printExcel(PrintTemplate pt) {
        // SQL query : List of products linked to the Supplier
        String sqlQuery =
                "select trn_prd_reference, trn_prd_name, trn_prd_stock, trn_prd_price from trn_product where trn_prd_sup_id="
                        + getRowId();
        try {
            ExcelTool xls = new ExcelTool(true);
            Sheet sheet = xls.addSheet("Simple sheet");
            int line = 0;
            // use Grant.query to retrieve a List<String[]> containing the results from the query
            // defined above
            for (String[] row : getGrant().query(sqlQuery)) {
                ExcelTool.ExcelRow nRow = new ExcelTool.ExcelRow(line++);
                int col = 0;
                for (String cell : row) nRow.add(new ExcelTool.ExcelCell(col++, cell));
                xls.addRow(sheet, nRow);
            }
            return xls.generateToByteArray();
        } catch (Exception e) {
            AppLog.error(e, getGrant());
            return null;
        }
    }
}
