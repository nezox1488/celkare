package com.sun.javafx.print;

// Декомпилировано с демаппингом из: com/sun/javafx/print/PrintHelper$PrintAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PrintHelper$PrintAccessor {

    // ========== МЕТОДЫ ==========

    public abstract javafx.print.PrintResolution createPrintResolution(int arg0, int arg1);

    public abstract javafx.print.Paper createPaper(java.lang.String arg0, double arg1, double arg2, com.sun.javafx.print.Units arg3);

    public abstract javafx.print.PaperSource createPaperSource(java.lang.String arg0);

    public abstract javafx.print.JobSettings createJobSettings(javafx.print.Printer arg0);

    public abstract javafx.print.Printer createPrinter(com.sun.javafx.print.PrinterImpl arg0);

    public abstract com.sun.javafx.print.PrinterImpl getPrinterImpl(javafx.print.Printer arg0);

}
