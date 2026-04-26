package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/PrintPipeline.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PrintPipeline {

    // ========== ПОЛЯ ==========
    private static com.sun.javafx.tk.PrintPipeline ppl;

    // ========== МЕТОДЫ ==========

    public PrintPipeline() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.tk.PrintPipeline getPrintPipeline() {
        // Байткод инструкций: 33
        // Строковые константы: "com.sun.prism.j2d.PrismPrintPi...", "getInstance"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod, java.lang.reflect.Method.invoke, java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.javafx.tk.PrintPipeline.ppl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract javafx.print.Printer getDefaultPrinter();

    public abstract javafx.collections.ObservableSet getAllPrinters();

    public abstract com.sun.javafx.print.PrinterJobImpl createPrinterJob(javafx.print.PrinterJob arg0);

}
