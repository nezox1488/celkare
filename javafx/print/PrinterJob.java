package javafx.print;

// Декомпилировано с демаппингом из: javafx/print/PrinterJob.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class PrinterJob {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.print.PrinterJobImpl jobImpl;
    private javafx.beans.property.ObjectProperty printer;
    private javafx.print.JobSettings settings;
    private javafx.beans.property.ReadOnlyObjectWrapper jobStatus;

    // ========== МЕТОДЫ ==========

    public static final javafx.print.PrinterJob createPrinterJob() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.SecurityManager.checkPrintJobAccess, javafx.print.Printer.getDefaultPrinter, javafx.print.PrinterJob.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static final javafx.print.PrinterJob createPrinterJob(javafx.print.Printer arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.SecurityManager.checkPrintJobAccess, javafx.print.PrinterJob.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PrinterJob(javafx.print.Printer arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>, javafx.beans.property.ReadOnlyObjectWrapper.<init>, javafx.print.PrinterJob.createPrinterProperty, javafx.print.Printer.getDefaultJobSettings, javafx.print.JobSettings.setPrinterJob
        // Доступ к полям: javafx.print.PrinterJob$JobStatus.NOT_STARTED, javafx.print.PrinterJob.jobStatus, javafx.print.PrinterJob.printer, javafx.print.PrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized com.sun.javafx.print.PrinterJobImpl createImplJob(javafx.print.Printer arg0, javafx.print.JobSettings arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.PrintPipeline.getPrintPipeline, com.sun.javafx.tk.PrintPipeline.createPrinterJob
        // Доступ к полям: javafx.print.PrinterJob.jobImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    boolean isJobNew() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.print.PrinterJob.getJobStatus
        // Доступ к полям: javafx.print.PrinterJob$JobStatus.NOT_STARTED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private javafx.beans.property.ObjectProperty createPrinterProperty(javafx.print.Printer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.print.PrinterJob$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final javafx.beans.property.ObjectProperty printerProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.print.PrinterJob.printer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized javafx.print.Printer getPrinter() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.PrinterJob.printerProperty, javafx.beans.property.ObjectProperty.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void setPrinter(javafx.print.Printer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.print.PrinterJob.printerProperty, javafx.beans.property.ObjectProperty.set
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized javafx.print.JobSettings getJobSettings() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.print.PrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized boolean showPrintDialog(javafx.stage.Window arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.print.PrinterJob.isJobNew, com.sun.javafx.print.PrinterJobImpl.showPrintDialog
        // Доступ к полям: javafx.print.PrinterJob.jobImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized boolean showPageSetupDialog(javafx.stage.Window arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.print.PrinterJob.isJobNew, com.sun.javafx.print.PrinterJobImpl.showPageDialog
        // Доступ к полям: javafx.print.PrinterJob.jobImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    synchronized javafx.print.PageLayout validatePageLayout(javafx.print.PageLayout arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "pageLayout cannot be null"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.sun.javafx.print.PrinterJobImpl.validatePageLayout
        // Доступ к полям: javafx.print.PrinterJob.jobImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized boolean printPage(javafx.print.PageLayout arg0, javafx.scene.Node arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "Parameters cannot be null"
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.get, javafx.print.PrinterJob$JobStatus.ordinal, javafx.beans.property.ReadOnlyObjectWrapper.set, java.lang.NullPointerException.<init>, com.sun.javafx.print.PrinterJobImpl.print и другие...
        // Доступ к полям: javafx.print.PrinterJob.jobStatus, javafx.print.PrinterJob$JobStatus.PRINTING, javafx.print.PrinterJob$JobStatus.NOT_STARTED, javafx.print.PrinterJob$JobStatus.ERROR, javafx.print.PrinterJob.jobImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized boolean printPage(javafx.scene.Node arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.print.JobSettings.getPageLayout, javafx.print.PrinterJob.printPage
        // Доступ к полям: javafx.print.PrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public javafx.beans.property.ReadOnlyObjectProperty jobStatusProperty() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.getReadOnlyProperty
        // Доступ к полям: javafx.print.PrinterJob.jobStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PrinterJob$JobStatus getJobStatus() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.get
        // Доступ к полям: javafx.print.PrinterJob.jobStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void cancelJob() {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.get, javafx.print.PrinterJob$JobStatus.ordinal, javafx.beans.property.ReadOnlyObjectWrapper.set, com.sun.javafx.print.PrinterJobImpl.cancelJob
        // Доступ к полям: javafx.print.PrinterJob.jobStatus, javafx.print.PrinterJob$JobStatus.PRINTING, javafx.print.PrinterJob$JobStatus.CANCELED, javafx.print.PrinterJob.jobImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized boolean endJob() {
        // Байткод инструкций: 34
        // Вызовы методов: javafx.beans.property.ReadOnlyObjectWrapper.get, javafx.print.PrinterJob.cancelJob, com.sun.javafx.print.PrinterJobImpl.endJob, javafx.beans.property.ReadOnlyObjectWrapper.set
        // Доступ к полям: javafx.print.PrinterJob.jobStatus, javafx.print.PrinterJob$JobStatus.NOT_STARTED, javafx.print.PrinterJob$JobStatus.PRINTING, javafx.print.PrinterJob.jobImpl, javafx.print.PrinterJob$JobStatus.DONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 8
        // Вызовы методов: javafx.print.PrinterJob.getPrinter, javafx.print.PrinterJob.getJobSettings, javafx.print.PrinterJob.getJobStatus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
