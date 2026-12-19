/*
 * Copyright 2005-2010 Ignis Software Tools Ltd. All rights reserved.
 */
package tests.jsystem.extensions.analyzers.tabletext;

import junit.framework.SystemTestCase;
import jsystem.extensions.analyzers.tabletext.TableCellValue;
import jsystem.framework.report.Reporter.ReportAttribute;

public class TableCellValueTest extends SystemTestCase{
    String text = """
        show vlan port all

                  Port    Acceptable   Ingress             Default
        Interface VLAN ID Frame Types  Filtering    GVRP   Priority
        --------- ------- ------------ ----------- ------- --------
        0/1       1       Admit All    Disable     Disable     0
        0/2       1       Admit All    Disable     Disable     0
        0/3       1       Admit All    Disable     Disable     0
        0/4       1       Admit All    Disable     Disable     0
        0/5       1       Admit All    Disable     Disable     0
        0/6       1       Admit All    Disable     Disable     0
        0/7       1       Admit All    Disable     Disable     0
        0/8       1       Admit All    Disable     Disable     0
        0/9       1       Admit All    Disable     Disable     0
        0/10      1       Admit All    Disable     Disable     0
        2/1       1       Admit All    Disable     Disable     0
        2/2       1       Admit All    Disable     Disable     0
        2/3       1       Admit All    Disable     Disable     0
        2/4       1       Admit All    Disable     Disable     0
        2/5       1       Admit All    Disable     Disable     0
        2/6       1       Admit All    Disable     Disable     0
        2/7       1       Admit All    Disable     Disable     0
        2/8       1       Admit All    Disable     Disable     0
        2/9       1       Admit All    Disable     Disable     0
        --More-- or (q)uit
        2/10      1       Admit All    Disable     Disable     0

        (SEABRIDGE Switching) #""";            

    public void testTableCellValue() throws Exception{
        TableCellValue tableCellValue = new TableCellValue("Interface", "0/1", "Filtering", "Disable");
        tableCellValue.setTestAgainst(text);
        tableCellValue.analyze();
        assertTrue("Status should be true", tableCellValue.getStatus());
         tableCellValue = new TableCellValue("Interface", "0/1", "Filtering", "Enable");
        tableCellValue.setTestAgainst(text);
        tableCellValue.analyze();
        assertFalse("Status should be false", tableCellValue.getStatus());
    }
    
    //In order to run this test right, temporarily erase 'interface' key header
    @SuppressWarnings("deprecation")
    public void testTableCellValueWithHeaderIndex() throws Exception{
    	report.report("table cell value test without key header (only index)", ReportAttribute.BOLD);
        TableCellValue tableCellValue = new TableCellValue(0, "0/1", "Filtering", "Disable", true);
        tableCellValue.setTestAgainst(text);
        tableCellValue.analyze();
        assertTrue("Status should be true", tableCellValue.getStatus());
     }
}
