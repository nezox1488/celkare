package com.sun.prism.j2d;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/PrismPrintPipeline.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class PrismPrintPipeline extends com.sun.javafx.tk.PrintPipeline {

    // ========== ПОЛЯ ==========
    private static javafx.print.Printer defaultPrinter;
    private static final com.sun.prism.j2d.PrismPrintPipeline$NameComparator nameComparator;
    private static javafx.collections.ObservableSet printerSet;

    // ========== МЕТОДЫ ==========

    public PrismPrintPipeline() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.PrintPipeline.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.tk.PrintPipeline getInstance() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.j2d.PrismPrintPipeline.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean printNode(com.sun.javafx.sg.prism.NGNode arg0, int arg1, int arg2, java.awt.Graphics arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.j2d.PrismPrintGraphics.<init>, com.sun.javafx.sg.prism.NGNode.render
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.print.PrinterJobImpl createPrinterJob(javafx.print.PrinterJob arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized javafx.print.Printer getDefaultPrinter() {
        // Байткод инструкций: 52
        // Вызовы методов: javax.print.PrintServiceLookup.lookupDefaultPrintService, com.sun.prism.j2d.print.J2DPrinter.<init>, com.sun.javafx.print.PrintHelper.createPrinter, javafx.collections.ObservableSet.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.prism.j2d.PrismPrintPipeline.defaultPrinter, com.sun.prism.j2d.PrismPrintPipeline.printerSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized javafx.collections.ObservableSet getAllPrinters() {
        // Байткод инструкций: 75
        // Вызовы методов: java.util.TreeSet.<init>, com.sun.prism.j2d.PrismPrintPipeline.getDefaultPrinter, com.sun.javafx.print.PrintHelper.getPrinterImpl, com.sun.prism.j2d.print.J2DPrinter.getService, javax.print.PrintServiceLookup.lookupPrintServices и другие...
        // Доступ к полям: com.sun.prism.j2d.PrismPrintPipeline.printerSet, com.sun.prism.j2d.PrismPrintPipeline.nameComparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
