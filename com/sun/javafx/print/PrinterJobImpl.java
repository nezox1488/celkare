package com.sun.javafx.print;

// Декомпилировано с демаппингом из: com/sun/javafx/print/PrinterJobImpl.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PrinterJobImpl {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.print.PrinterImpl getPrinterImpl();

    public abstract void setPrinterImpl(com.sun.javafx.print.PrinterImpl arg0);

    public abstract boolean showPrintDialog(javafx.stage.Window arg0);

    public abstract boolean showPageDialog(javafx.stage.Window arg0);

    public abstract javafx.print.PageLayout validatePageLayout(javafx.print.PageLayout arg0);

    public abstract boolean print(javafx.print.PageLayout arg0, javafx.scene.Node arg1);

    public abstract boolean endJob();

    public abstract void cancelJob();

}
