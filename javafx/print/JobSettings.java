package javafx.print;

// Декомпилировано с демаппингом из: javafx/print/JobSettings.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class JobSettings {

    // ========== ПОЛЯ ==========
    private javafx.print.PrinterJob job;
    private javafx.print.Printer printer;
    private javafx.print.PrinterAttributes printerCaps;
    private boolean defaultCopies;
    private boolean hasOldCopies;
    private int oldCopies;
    private boolean defaultSides;
    private boolean hasOldSides;
    private javafx.print.PrintSides oldSides;
    private boolean defaultCollation;
    private boolean hasOldCollation;
    private javafx.print.Collation oldCollation;
    private boolean defaultPrintColor;
    private boolean hasOldPrintColor;
    private javafx.print.PrintColor oldPrintColor;
    private boolean defaultPrintQuality;
    private boolean hasOldPrintQuality;
    private javafx.print.PrintQuality oldPrintQuality;
    private boolean defaultPrintResolution;
    private boolean hasOldPrintResolution;
    private javafx.print.PrintResolution oldPrintResolution;
    private boolean defaultPaperSource;
    private boolean hasOldPaperSource;
    private javafx.print.PaperSource oldPaperSource;
    private boolean defaultPageLayout;
    private boolean hasOldPageLayout;
    private javafx.print.PageLayout oldPageLayout;
    private static final java.lang.String DEFAULT_JOBNAME = "JavaFX Print Job";
    private javafx.beans.property.SimpleStringProperty jobName;
    private javafx.beans.property.SimpleStringProperty outputFile;
    private javafx.beans.property.IntegerProperty copies;
    private javafx.beans.property.ObjectProperty pageRanges;
    private javafx.beans.property.ObjectProperty sides;
    private javafx.beans.property.ObjectProperty collation;
    private javafx.beans.property.ObjectProperty color;
    private javafx.beans.property.ObjectProperty quality;
    private javafx.beans.property.ObjectProperty resolution;
    private javafx.beans.property.ObjectProperty paperSource;
    private javafx.beans.property.ObjectProperty layout;

    // ========== МЕТОДЫ ==========

    JobSettings(javafx.print.Printer arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: java.lang.Object.<init>, javafx.print.Printer.getPrinterAttributes и другие...
        // Доступ к полям: javafx.print.JobSettings.defaultCopies, javafx.print.JobSettings.hasOldCopies, javafx.print.JobSettings.defaultSides, javafx.print.JobSettings.hasOldSides, javafx.print.JobSettings.defaultCollation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setPrinterJob(javafx.print.PrinterJob arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: javafx.print.JobSettings.job
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isJobNew() {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.print.PrinterJob.isJobNew
        // Доступ к полям: javafx.print.JobSettings.job
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    void updateForPrinter(javafx.print.Printer arg0) {
        // Байткод инструкций: 505
        // Вызовы методов: javafx.print.Printer.getPrinterAttributes, javafx.print.JobSettings.getCopies, javafx.print.PrinterAttributes.getDefaultCopies, javafx.print.JobSettings.setCopies, javafx.print.PrinterAttributes.getMaxCopies и другие...
        // Доступ к полям: javafx.print.JobSettings.printer, javafx.print.JobSettings.printerCaps, javafx.print.JobSettings.defaultCopies, javafx.print.JobSettings.hasOldCopies, javafx.print.JobSettings.oldCopies
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.StringProperty jobNameProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "jobName", "JavaFX Print Job"
        // Вызовы методов: javafx.print.JobSettings$1.<init>
        // Доступ к полям: javafx.print.JobSettings.jobName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getJobName() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.jobNameProperty, javafx.beans.property.StringProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setJobName(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.jobNameProperty, javafx.beans.property.StringProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.StringProperty outputFileProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "outputFile", ""
        // Вызовы методов: javafx.print.JobSettings$2.<init>
        // Доступ к полям: javafx.print.JobSettings.outputFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getOutputFile() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.outputFileProperty, javafx.beans.property.StringProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setOutputFile(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.outputFileProperty, javafx.beans.property.StringProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.IntegerProperty copiesProperty() {
        // Байткод инструкций: 18
        // Строковые константы: "copies"
        // Вызовы методов: javafx.print.PrinterAttributes.getDefaultCopies, javafx.print.JobSettings$3.<init>
        // Доступ к полям: javafx.print.JobSettings.copies, javafx.print.JobSettings.printerCaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCopies() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.print.JobSettings.copiesProperty, javafx.beans.property.IntegerProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void setCopies(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.copiesProperty, javafx.beans.property.IntegerProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty pageRangesProperty() {
        // Байткод инструкций: 16
        // Строковые константы: "pageRanges"
        // Вызовы методов: javafx.print.JobSettings$4.<init>
        // Доступ к полям: javafx.print.JobSettings.pageRanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PageRange[] getPageRanges() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.pageRangesProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPageRanges(javafx.print.PageRange[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.pageRangesProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty printSidesProperty() {
        // Байткод инструкций: 18
        // Строковые константы: "printSides"
        // Вызовы методов: javafx.print.PrinterAttributes.getDefaultPrintSides, javafx.print.JobSettings$5.<init>
        // Доступ к полям: javafx.print.JobSettings.sides, javafx.print.JobSettings.printerCaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PrintSides getPrintSides() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.printSidesProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPrintSides(javafx.print.PrintSides arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.print.JobSettings.getPrintSides, javafx.print.JobSettings.printSidesProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty collationProperty() {
        // Байткод инструкций: 20
        // Строковые константы: "collation"
        // Вызовы методов: javafx.print.PrinterAttributes.getDefaultCollation, javafx.print.JobSettings$6.<init>
        // Доступ к полям: javafx.print.JobSettings.collation, javafx.print.JobSettings.printerCaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.Collation getCollation() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.collationProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCollation(javafx.print.Collation arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.print.JobSettings.getCollation, javafx.print.JobSettings.collationProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty printColorProperty() {
        // Байткод инструкций: 18
        // Строковые константы: "printColor"
        // Вызовы методов: javafx.print.PrinterAttributes.getDefaultPrintColor, javafx.print.JobSettings$7.<init>
        // Доступ к полям: javafx.print.JobSettings.color, javafx.print.JobSettings.printerCaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PrintColor getPrintColor() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.printColorProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPrintColor(javafx.print.PrintColor arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.print.JobSettings.getPrintColor, javafx.print.JobSettings.printColorProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty printQualityProperty() {
        // Байткод инструкций: 18
        // Строковые константы: "printQuality"
        // Вызовы методов: javafx.print.PrinterAttributes.getDefaultPrintQuality, javafx.print.JobSettings$8.<init>
        // Доступ к полям: javafx.print.JobSettings.quality, javafx.print.JobSettings.printerCaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PrintQuality getPrintQuality() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.printQualityProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPrintQuality(javafx.print.PrintQuality arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.print.JobSettings.getPrintQuality, javafx.print.JobSettings.printQualityProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty printResolutionProperty() {
        // Байткод инструкций: 18
        // Строковые константы: "printResolution"
        // Вызовы методов: javafx.print.PrinterAttributes.getDefaultPrintResolution, javafx.print.JobSettings$9.<init>
        // Доступ к полям: javafx.print.JobSettings.resolution, javafx.print.JobSettings.printerCaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PrintResolution getPrintResolution() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.printResolutionProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPrintResolution(javafx.print.PrintResolution arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: javafx.print.JobSettings.getPrintResolution, javafx.print.JobSettings.printResolutionProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty paperSourceProperty() {
        // Байткод инструкций: 18
        // Строковые константы: "paperSource"
        // Вызовы методов: javafx.print.PrinterAttributes.getDefaultPaperSource, javafx.print.JobSettings$10.<init>
        // Доступ к полям: javafx.print.JobSettings.paperSource, javafx.print.JobSettings.printerCaps
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PaperSource getPaperSource() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.paperSourceProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPaperSource(javafx.print.PaperSource arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.paperSourceProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final javafx.beans.property.ObjectProperty pageLayoutProperty() {
        // Байткод инструкций: 18
        // Строковые константы: "pageLayout"
        // Вызовы методов: javafx.print.Printer.getDefaultPageLayout, javafx.print.JobSettings$11.<init>
        // Доступ к полям: javafx.print.JobSettings.layout, javafx.print.JobSettings.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PageLayout getPageLayout() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.pageLayoutProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPageLayout(javafx.print.PageLayout arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.JobSettings.pageLayoutProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.System.lineSeparator, javafx.print.JobSettings.getCollation, javafx.print.JobSettings.getCopies, javafx.print.JobSettings.getPrintSides, javafx.print.JobSettings.getJobName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
