package com.baoming.sys.domain;

public class ExcelLog {
    private String excelLogId;

    private String excelHeader;

    private String excelSql;

    private String excelMenu;

    private String excelParameters;

    private String menuName;

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public String getExcelLogId() {
        return excelLogId;
    }

    public void setExcelLogId(String excelLogId) {
        this.excelLogId = excelLogId == null ? null : excelLogId.trim();
    }

    public String getExcelHeader() {
        return excelHeader;
    }

    public void setExcelHeader(String excelHeader) {
        this.excelHeader = excelHeader == null ? null : excelHeader.trim();
    }

    public String getExcelSql() {
        return excelSql;
    }

    public void setExcelSql(String excelSql) {
        this.excelSql = excelSql == null ? null : excelSql.trim();
    }

    public String getExcelMenu() {
        return excelMenu;
    }

    public void setExcelMenu(String excelMenu) {
        this.excelMenu = excelMenu == null ? null : excelMenu.trim();
    }

    public String getExcelParameters() {
        return excelParameters;
    }

    public void setExcelParameters(String excelParameters) {
        this.excelParameters = excelParameters == null ? null : excelParameters.trim();
    }
}