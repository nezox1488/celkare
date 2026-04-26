package com.sun.prism.j2d.print;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/print/J2DPrinterJob.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class J2DPrinterJob implements com.sun.javafx.print.PrinterJobImpl {

    // ========== ПОЛЯ ==========
    javafx.print.PrinterJob fxPrinterJob;
    java.awt.print.PrinterJob pJob2D;
    javafx.print.Printer fxPrinter;
    com.sun.prism.j2d.print.J2DPrinter j2dPrinter;
    private javafx.print.JobSettings settings;
    private javax.print.attribute.PrintRequestAttributeSet printReqAttrSet;
    private volatile java.lang.Object elo;
    private static java.lang.Class onTopClass;
    private boolean jobRunning;
    private boolean jobError;
    private boolean jobDone;
    private com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable j2dPageable;
    private java.lang.Object monitor;

    // ========== МЕТОДЫ ==========

    javax.print.attribute.PrintRequestAttribute getAlwaysOnTop(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static native javax.print.attribute.PrintRequestAttribute getAlwaysOnTop(java.lang.Class arg0, long arg1);

    public J2DPrinterJob(javafx.print.PrinterJob arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: java.lang.Object.<init>, javafx.print.PrinterJob.getPrinter, com.sun.prism.j2d.print.J2DPrinterJob.getJ2DPrinter, javafx.print.PrinterJob.getJobSettings, java.awt.print.PrinterJob.getPrinterJob и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.elo, com.sun.prism.j2d.print.J2DPrinterJob.jobRunning, com.sun.prism.j2d.print.J2DPrinterJob.jobError, com.sun.prism.j2d.print.J2DPrinterJob.jobDone, com.sun.prism.j2d.print.J2DPrinterJob.j2dPageable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setEnabledState(javafx.stage.Window arg0, boolean arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.javafx.stage.WindowHelper.getPeer, com.sun.glass.ui.Application.invokeAndWait
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean showPrintDialog(javafx.stage.Window arg0) {
        // Байткод инструкций: 102
        // Строковые константы: "Printing is not allowed during..."
        // Вызовы методов: java.awt.GraphicsEnvironment.isHeadless, javax.print.attribute.PrintRequestAttributeSet.remove, com.sun.javafx.PlatformUtil.isWindows, com.sun.javafx.stage.WindowHelper.getPeer, com.sun.javafx.tk.TKStage.getRawHandle и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.jobRunning, com.sun.prism.j2d.print.J2DPrinterJob.jobDone, com.sun.prism.j2d.print.J2DPrinterJob.onTopClass, com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.pJob2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean showPrintDialogWithNestedLoop(javafx.stage.Window arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "FX Print Dialog Thread"
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob$PrintDialogRunnable.<init>, java.lang.Thread.<init>, java.lang.Thread.start, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.enterNestedEventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean showPageDialog(javafx.stage.Window arg0) {
        // Байткод инструкций: 110
        // Строковые константы: "Printing is not allowed during..."
        // Вызовы методов: java.awt.GraphicsEnvironment.isHeadless, javax.print.attribute.PrintRequestAttributeSet.remove, com.sun.javafx.PlatformUtil.isWindows, com.sun.javafx.stage.WindowHelper.getPeer, com.sun.javafx.tk.TKStage.getRawHandle и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.jobRunning, com.sun.prism.j2d.print.J2DPrinterJob.jobDone, com.sun.prism.j2d.print.J2DPrinterJob.onTopClass, com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.pJob2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean showPageDialogFromNestedLoop(javafx.stage.Window arg0) {
        // Байткод инструкций: 31
        // Строковые константы: "FX Page Setup Dialog Thread"
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob$PageDialogRunnable.<init>, java.lang.Thread.<init>, java.lang.Thread.start, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.enterNestedEventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void updateJobName() {
        // Байткод инструкций: 16
        // Вызовы методов: java.awt.print.PrinterJob.getJobName, javafx.print.JobSettings.getJobName, java.lang.String.equals, javafx.print.JobSettings.setJobName
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.pJob2D, com.sun.prism.j2d.print.J2DPrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateOutputFile() {
        // Байткод инструкций: 22
        // Строковые константы: ""
        // Вызовы методов: javax.print.attribute.PrintRequestAttributeSet.get, javax.print.attribute.standard.Destination.getURI, java.net.URI.getPath, javafx.print.JobSettings.setOutputFile
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateCopies() {
        // Байткод инструкций: 15
        // Вызовы методов: java.awt.print.PrinterJob.getCopies, javafx.print.JobSettings.getCopies, javafx.print.JobSettings.setCopies
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.pJob2D, com.sun.prism.j2d.print.J2DPrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updatePageRanges() {
        // Байткод инструкций: 105
        // Вызовы методов: javax.print.attribute.PrintRequestAttributeSet.get, javax.print.attribute.standard.PageRanges.getMembers, javafx.print.PageRange.<init>, javafx.print.JobSettings.setPageRanges, java.util.ArrayList.<init> и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateSides() {
        // Байткод инструкций: 43
        // Вызовы методов: javax.print.attribute.PrintRequestAttributeSet.get, com.sun.prism.j2d.print.J2DPrinter.getService, javax.print.PrintService.getDefaultAttributeValue, javafx.print.JobSettings.setPrintSides
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.j2dPrinter, javax.print.attribute.standard.Sides.ONE_SIDED, com.sun.prism.j2d.print.J2DPrinterJob.settings, javafx.print.PrintSides.ONE_SIDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateCollation() {
        // Байткод инструкций: 28
        // Вызовы методов: javax.print.attribute.PrintRequestAttributeSet.get, com.sun.prism.j2d.print.J2DPrinter.getDefaultSheetCollate, javafx.print.JobSettings.setCollation
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.j2dPrinter, javax.print.attribute.standard.SheetCollate.UNCOLLATED, com.sun.prism.j2d.print.J2DPrinterJob.settings, javafx.print.Collation.UNCOLLATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateColor() {
        // Байткод инструкций: 28
        // Вызовы методов: javax.print.attribute.PrintRequestAttributeSet.get, com.sun.prism.j2d.print.J2DPrinter.getDefaultChromaticity, javafx.print.JobSettings.setPrintColor
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.j2dPrinter, javax.print.attribute.standard.Chromaticity.COLOR, com.sun.prism.j2d.print.J2DPrinterJob.settings, javafx.print.PrintColor.COLOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updatePrintQuality() {
        // Байткод инструкций: 37
        // Вызовы методов: javax.print.attribute.PrintRequestAttributeSet.get, com.sun.prism.j2d.print.J2DPrinter.getDefaultPrintQuality, javafx.print.JobSettings.setPrintQuality
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.j2dPrinter, javax.print.attribute.standard.PrintQuality.DRAFT, com.sun.prism.j2d.print.J2DPrinterJob.settings, javafx.print.PrintQuality.DRAFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updatePrintResolution() {
        // Байткод инструкций: 28
        // Вызовы методов: javax.print.attribute.PrintRequestAttributeSet.get, com.sun.prism.j2d.print.J2DPrinter.getDefaultPrinterResolution, javax.print.attribute.standard.PrinterResolution.getCrossFeedResolution, javax.print.attribute.standard.PrinterResolution.getFeedResolution, com.sun.javafx.print.PrintHelper.createPrintResolution
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.j2dPrinter, com.sun.prism.j2d.print.J2DPrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updatePageLayout() {
        // Байткод инструкций: 206
        // Числовые константы: 72.0, 72.0, 72.0, 72.0, 0.01 и еще 3
        // Вызовы методов: javax.print.attribute.PrintRequestAttributeSet.get, com.sun.prism.j2d.print.J2DPrinter.getPaperForMedia, com.sun.prism.j2d.print.J2DPrinter.reverseMapOrientation, javafx.print.Printer.createPageLayout, javafx.print.Paper.getWidth и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.j2dPrinter, com.sun.prism.j2d.print.J2DPrinterJob.fxPrinter, javafx.print.Printer$MarginType.DEFAULT, com.sun.prism.j2d.print.J2DPrinterJob$1.$SwitchMap$javafx$print$PageOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updatePaperSource() {
        // Байткод инструкций: 23
        // Вызовы методов: javax.print.attribute.PrintRequestAttributeSet.get, com.sun.prism.j2d.print.J2DPrinter.getPaperSource, javafx.print.JobSettings.setPaperSource
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.j2dPrinter, com.sun.prism.j2d.print.J2DPrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.print.Printer getFXPrinterForService(javax.print.PrintService arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: javafx.print.Printer.getAllPrinters, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.print.PrintHelper.getPrinterImpl
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.fxPrinter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPrinterImpl(com.sun.javafx.print.PrinterImpl arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.getPrinter, com.sun.prism.j2d.print.J2DPrinter.getService, java.awt.print.PrinterJob.setPrintService
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.j2dPrinter, com.sun.prism.j2d.print.J2DPrinterJob.fxPrinter, com.sun.prism.j2d.print.J2DPrinterJob.pJob2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.print.PrinterImpl getPrinterImpl() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.j2dPrinter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.prism.j2d.print.J2DPrinter getJ2DPrinter(javafx.print.Printer arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.print.PrintHelper.getPrinterImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.Printer getPrinter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.fxPrinter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPrinter(javafx.print.Printer arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob.getJ2DPrinter, com.sun.prism.j2d.print.J2DPrinter.getService, java.awt.print.PrinterJob.setPrintService
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.fxPrinter, com.sun.prism.j2d.print.J2DPrinterJob.j2dPrinter, com.sun.prism.j2d.print.J2DPrinterJob.pJob2D
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updatePrinter() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.getService, java.awt.print.PrinterJob.getPrintService, javax.print.PrintService.equals, com.sun.prism.j2d.print.J2DPrinterJob.getFXPrinterForService, javafx.print.PrinterJob.setPrinter
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.j2dPrinter, com.sun.prism.j2d.print.J2DPrinterJob.pJob2D, com.sun.prism.j2d.print.J2DPrinterJob.fxPrinterJob
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateSettingsFromDialog() {
        // Байткод инструкций: 25
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob.updatePrinter, com.sun.prism.j2d.print.J2DPrinterJob.updateJobName, com.sun.prism.j2d.print.J2DPrinterJob.updateOutputFile, com.sun.prism.j2d.print.J2DPrinterJob.updateCopies, com.sun.prism.j2d.print.J2DPrinterJob.updatePageRanges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncSettingsToAttributes() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob.syncJobName, com.sun.prism.j2d.print.J2DPrinterJob.syncOutputFile, com.sun.prism.j2d.print.J2DPrinterJob.syncCopies, com.sun.prism.j2d.print.J2DPrinterJob.syncPageRanges, com.sun.prism.j2d.print.J2DPrinterJob.syncSides
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncJobName() {
        // Байткод инструкций: 7
        // Вызовы методов: javafx.print.JobSettings.getJobName, java.awt.print.PrinterJob.setJobName
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.pJob2D, com.sun.prism.j2d.print.J2DPrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncOutputFile() {
        // Байткод инструкций: 32
        // Вызовы методов: javax.print.attribute.PrintRequestAttributeSet.remove, javafx.print.JobSettings.getOutputFile, java.lang.String.isEmpty, java.io.File.<init>, java.io.File.toURI
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncCopies() {
        // Байткод инструкций: 17
        // Вызовы методов: javafx.print.JobSettings.getCopies, java.awt.print.PrinterJob.setCopies, javax.print.attribute.standard.Copies.<init>, javax.print.attribute.PrintRequestAttributeSet.add
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.pJob2D, com.sun.prism.j2d.print.J2DPrinterJob.settings, com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncPageRanges() {
        // Байткод инструкций: 58
        // Вызовы методов: javax.print.attribute.PrintRequestAttributeSet.remove, javafx.print.JobSettings.getPageRanges, javafx.print.PageRange.getStartPage, javafx.print.PageRange.getEndPage, javax.print.attribute.standard.PageRanges.<init> и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncSides() {
        // Байткод инструкций: 25
        // Вызовы методов: javafx.print.JobSettings.getPrintSides, javax.print.attribute.PrintRequestAttributeSet.add
        // Доступ к полям: javax.print.attribute.standard.Sides.ONE_SIDED, com.sun.prism.j2d.print.J2DPrinterJob.settings, javafx.print.PrintSides.DUPLEX, javax.print.attribute.standard.Sides.DUPLEX, javafx.print.PrintSides.TUMBLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncCollation() {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.print.JobSettings.getCollation, javax.print.attribute.PrintRequestAttributeSet.add
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.settings, javafx.print.Collation.UNCOLLATED, com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, javax.print.attribute.standard.SheetCollate.UNCOLLATED, javax.print.attribute.standard.SheetCollate.COLLATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncPageLayout() {
        // Байткод инструкций: 182
        // Числовые константы: 72.0, 72.0, 72.0, 72.0, 72.0 и еще 1
        // Вызовы методов: javafx.print.JobSettings.getPageLayout, javafx.print.PageLayout.getPageOrientation, com.sun.prism.j2d.print.J2DPrinter.mapOrientation, javax.print.attribute.PrintRequestAttributeSet.add, javafx.print.PageLayout.getPaper и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.settings, com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, javax.print.attribute.standard.MediaSizeName.NA_LETTER, com.sun.prism.j2d.print.J2DPrinterJob$1.$SwitchMap$javafx$print$PageOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncPaperSource() {
        // Байткод инструкций: 41
        // Вызовы методов: javax.print.attribute.PrintRequestAttributeSet.get, javax.print.attribute.PrintRequestAttributeSet.remove, javafx.print.JobSettings.getPaperSource, com.sun.prism.j2d.print.J2DPrinter.defaultPaperSource, java.lang.Object.equals
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.settings, com.sun.prism.j2d.print.J2DPrinterJob.j2dPrinter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncColor() {
        // Байткод инструкций: 19
        // Вызовы методов: javafx.print.JobSettings.getPrintColor, javax.print.attribute.PrintRequestAttributeSet.add
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.settings, javafx.print.PrintColor.MONOCHROME, com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, javax.print.attribute.standard.Chromaticity.MONOCHROME, javax.print.attribute.standard.Chromaticity.COLOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncPrintQuality() {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.print.JobSettings.getPrintQuality, javax.print.attribute.PrintRequestAttributeSet.add
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.settings, javafx.print.PrintQuality.DRAFT, javax.print.attribute.standard.PrintQuality.DRAFT, javafx.print.PrintQuality.HIGH, javax.print.attribute.standard.PrintQuality.HIGH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void syncPrintResolution() {
        // Байткод инструкций: 70
        // Вызовы методов: java.awt.print.PrinterJob.getPrintService, javax.print.PrintService.isAttributeCategorySupported, javax.print.attribute.PrintRequestAttributeSet.remove, javax.print.attribute.PrintRequestAttributeSet.get, javax.print.PrintService.isAttributeValueSupported и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.pJob2D, com.sun.prism.j2d.print.J2DPrinterJob.printReqAttrSet, com.sun.prism.j2d.print.J2DPrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.print.PageLayout validatePageLayout(javafx.print.PageLayout arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: javafx.print.Printer.getPrinterAttributes, javafx.print.PageLayout.getPaper, javafx.print.PrinterAttributes.getSupportedPapers, java.util.Set.contains, javafx.print.PrinterAttributes.getDefaultPaper
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.fxPrinter, javafx.print.Printer$MarginType.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void checkPermissions() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.System.getSecurityManager, java.lang.SecurityManager.checkPrintJobAccess, javafx.print.JobSettings.getOutputFile, java.lang.String.isEmpty, java.lang.SecurityManager.checkWrite
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.settings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean print(javafx.print.PageLayout arg0, javafx.scene.Node arg1) {
        // Байткод инструкций: 79
        // Строковые константы: "Printing is not allowed during...", "Print Job Thread", "printPage caught exception."
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isFxUserThread, com.sun.javafx.tk.Toolkit.canStartNestedEventLoop, java.lang.IllegalStateException.<init>, com.sun.prism.j2d.print.J2DPrinterJob.checkPermissions и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.jobError, com.sun.prism.j2d.print.J2DPrinterJob.jobDone, com.sun.prism.j2d.print.J2DPrinterJob.jobRunning, com.sun.prism.j2d.print.J2DPrinterJob.j2dPageable, com.sun.prism.impl.PrismSettings.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean endJob() {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.Object.notify, java.io.PrintStream.println и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.jobRunning, com.sun.prism.j2d.print.J2DPrinterJob.jobDone, com.sun.prism.j2d.print.J2DPrinterJob.jobError, com.sun.prism.j2d.print.J2DPrinterJob.monitor, com.sun.prism.impl.PrismSettings.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void cancelJob() {
        // Байткод инструкций: 50
        // Вызовы методов: java.awt.print.PrinterJob.isCancelled, java.awt.print.PrinterJob.cancel, java.lang.Object.notify, java.io.PrintStream.println
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.pJob2D, com.sun.prism.j2d.print.J2DPrinterJob.jobDone, com.sun.prism.j2d.print.J2DPrinterJob.jobRunning, com.sun.prism.j2d.print.J2DPrinterJob.monitor, com.sun.prism.impl.PrismSettings.debug
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$setEnabledState$2(com.sun.javafx.tk.TKStage arg0, boolean arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.tk.TKStage.setEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static javax.print.attribute.PrintRequestAttribute lambda$getAlwaysOnTop$1(long arg0) {
        // Байткод инструкций: 37
        // Строковые константы: "javax.print.attribute.standard..."
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance, com.sun.prism.j2d.print.J2DPrinterJob.getAlwaysOnTop
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob.onTopClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 18
        // Строковые константы: "prism_common", "Loading Prism common native li...", "	succeeded."
        // Вызовы методов: java.io.PrintStream.println, com.sun.glass.utils.NativeLibLoader.loadLibrary
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
