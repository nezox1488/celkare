package javafx.print;

// Декомпилировано с демаппингом из: javafx/print/Printer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Printer {

    // ========== ПОЛЯ ==========
    private static javafx.beans.property.ReadOnlyObjectWrapper defaultPrinter;
    private com.sun.javafx.print.PrinterImpl impl;
    private javafx.print.PrinterAttributes attributes;
    private javafx.print.PageLayout defPageLayout;

    // ========== МЕТОДЫ ==========

    public static javafx.collections.ObservableSet getAllPrinters() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.SecurityManager.checkPrintJobAccess, com.sun.javafx.tk.PrintPipeline.getPrintPipeline, com.sun.javafx.tk.PrintPipeline.getAllPrinters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.beans.property.ReadOnlyObjectWrapper defaultPrinterImpl() {
        // Байткод инструкций: 22
        // Строковые константы: "defaultPrinter"
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.SecurityManager.checkPrintJobAccess, com.sun.javafx.tk.PrintPipeline.getPrintPipeline, com.sun.javafx.tk.PrintPipeline.getDefaultPrinter, javafx.beans.property.ReadOnlyObjectWrapper.<init>
        // Доступ к полям: javafx.print.Printer.defaultPrinter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.beans.property.ReadOnlyObjectProperty defaultPrinterProperty() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.print.Printer.defaultPrinterImpl, javafx.beans.property.ReadOnlyObjectWrapper.getReadOnlyProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.print.Printer getDefaultPrinter() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.print.Printer.defaultPrinterProperty, javafx.beans.property.ReadOnlyObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Printer(com.sun.javafx.print.PrinterImpl arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.print.PrinterImpl.setPrinter
        // Доступ к полям: javafx.print.Printer.impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.print.PrinterImpl getPrinterImpl() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.print.Printer.impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.print.PrinterImpl.getName
        // Доступ к полям: javafx.print.Printer.impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PrinterAttributes getPrinterAttributes() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.print.PrinterAttributes.<init>
        // Доступ к полям: javafx.print.Printer.attributes, javafx.print.Printer.impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.print.JobSettings getDefaultJobSettings() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.print.PrinterImpl.getDefaultJobSettings
        // Доступ к полям: javafx.print.Printer.impl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PageLayout getDefaultPageLayout() {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.print.Printer.getPrinterAttributes, javafx.print.PrinterAttributes.getDefaultPaper, javafx.print.PrinterAttributes.getDefaultPageOrientation, javafx.print.Printer.createPageLayout
        // Доступ к полям: javafx.print.Printer.defPageLayout, javafx.print.Printer$MarginType.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PageLayout createPageLayout(javafx.print.Paper arg0, javafx.print.PageOrientation arg1, javafx.print.Printer$MarginType arg2) {
        // Байткод инструкций: 263
        // Строковые константы: "Parameters cannot be null"
        // Числовые константы: 72.0, 72.0, 0.01, 0.01, 0.01 и еще 17
        // Вызовы методов: java.lang.NullPointerException.<init>, com.sun.javafx.print.PrinterImpl.printableArea, javafx.print.Paper.getWidth, javafx.print.Paper.getHeight, javafx.geometry.Rectangle2D.getMinX и другие...
        // Доступ к полям: javafx.print.Printer.impl, javafx.print.Printer$2.$SwitchMap$javafx$print$Printer$MarginType, javafx.print.Printer$2.$SwitchMap$javafx$print$PageOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PageLayout createPageLayout(javafx.print.Paper arg0, javafx.print.PageOrientation arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 243
        // Строковые константы: "Parameters cannot be null", "Margins must be >= 0"
        // Числовые константы: 72.0, 72.0, 72.0, 72.0, 72.0 и еще 5
        // Вызовы методов: java.lang.NullPointerException.<init>, java.lang.IllegalArgumentException.<init>, com.sun.javafx.print.PrinterImpl.printableArea, javafx.print.Paper.getWidth, javafx.print.Paper.getHeight и другие...
        // Доступ к полям: javafx.print.Printer.impl, javafx.print.PageOrientation.PORTRAIT, javafx.print.PageOrientation.REVERSE_PORTRAIT, javafx.print.Printer$MarginType.DEFAULT, javafx.print.Printer$2.$SwitchMap$javafx$print$PageOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.print.Printer.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
