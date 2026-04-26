package com.sun.javafx.print;

// Декомпилировано с демаппингом из: com/sun/javafx/print/PrinterImpl.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PrinterImpl {

    // ========== МЕТОДЫ ==========

    public abstract void setPrinter(javafx.print.Printer arg0);

    public abstract java.lang.String getName();

    public abstract javafx.print.JobSettings getDefaultJobSettings();

    public abstract javafx.geometry.Rectangle2D printableArea(javafx.print.Paper arg0);

    public abstract int defaultCopies();

    public abstract int maxCopies();

    public abstract javafx.print.Collation defaultCollation();

    public abstract java.util.Set supportedCollations();

    public abstract javafx.print.PrintSides defaultSides();

    public abstract java.util.Set supportedSides();

    public abstract javafx.print.PageRange defaultPageRange();

    public abstract boolean supportsPageRanges();

    public abstract javafx.print.PrintResolution defaultPrintResolution();

    public abstract java.util.Set supportedPrintResolution();

    public abstract javafx.print.PrintColor defaultPrintColor();

    public abstract java.util.Set supportedPrintColor();

    public abstract javafx.print.PrintQuality defaultPrintQuality();

    public abstract java.util.Set supportedPrintQuality();

    public abstract javafx.print.PageOrientation defaultOrientation();

    public abstract java.util.Set supportedOrientation();

    public abstract javafx.print.Paper defaultPaper();

    public abstract java.util.Set supportedPapers();

    public abstract javafx.print.PaperSource defaultPaperSource();

    public abstract java.util.Set supportedPaperSources();

}
