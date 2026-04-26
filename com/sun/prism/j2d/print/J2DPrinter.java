package com.sun.prism.j2d.print;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/print/J2DPrinter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class J2DPrinter implements com.sun.javafx.print.PrinterImpl {

    // ========== ПОЛЯ ==========
    private javax.print.PrintService service;
    private javafx.print.Printer fxPrinter;
    private int defaultCopies;
    private int maxCopies;
    private javafx.print.Collation defaultCollation;
    private java.util.Set collateSet;
    private javafx.print.PrintColor defColor;
    private java.util.Set colorSet;
    private javafx.print.PrintSides defSides;
    private java.util.Set sidesSet;
    private javafx.print.PageOrientation defOrient;
    private java.util.Set orientSet;
    private javafx.print.PrintResolution defRes;
    private java.util.Set resSet;
    private javafx.print.PrintQuality defQuality;
    private java.util.Set qualitySet;
    private javafx.print.Paper defPaper;
    private java.util.Set paperSet;
    private static java.util.Map predefinedPaperMap;
    private static java.util.Map predefinedTrayMap;
    private javafx.print.PaperSource defPaperSource;
    private java.util.Set paperSourceSet;
    private java.util.Map sourceToTrayMap;
    private java.util.Map trayToSourceMap;
    private final java.util.Map mediaToPaperMap;
    private final java.util.Map paperToMediaMap;
    private javafx.print.PageLayout defaultLayout;

    // ========== МЕТОДЫ ==========

    public J2DPrinter(javax.print.PrintService arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.defaultCopies, com.sun.prism.j2d.print.J2DPrinter.maxCopies, com.sun.prism.j2d.print.J2DPrinter.mediaToPaperMap, com.sun.prism.j2d.print.J2DPrinter.paperToMediaMap, com.sun.prism.j2d.print.J2DPrinter.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.print.Printer getPrinter() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.fxPrinter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setPrinter(javafx.print.Printer arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.fxPrinter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javax.print.PrintService getService() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 4
        // Вызовы методов: javax.print.PrintService.getName
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.JobSettings getDefaultJobSettings() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.print.PrintHelper.createJobSettings
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.fxPrinter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int defaultCopies() {
        // Байткод инструкций: 28
        // Вызовы методов: javax.print.PrintService.getDefaultAttributeValue, javax.print.attribute.standard.Copies.getValue
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.defaultCopies, com.sun.prism.j2d.print.J2DPrinter.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int maxCopies() {
        // Байткод инструкций: 56
        // Вызовы методов: javax.print.PrintService.getSupportedAttributeValues, javax.print.attribute.standard.CopiesSupported.getMembers и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.maxCopies, com.sun.prism.j2d.print.J2DPrinter.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public javafx.print.PageRange defaultPageRange() {
        // Байткод инструкций: 48
        // Числовые константы: 2147483647
        // Вызовы методов: javax.print.PrintService.getDefaultAttributeValue, javax.print.attribute.standard.PageRanges.getMembers, javafx.print.PageRange.<init>
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean supportsPageRanges() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    javax.print.attribute.standard.SheetCollate getDefaultSheetCollate() {
        // Байткод инструкций: 18
        // Вызовы методов: javax.print.PrintService.getDefaultAttributeValue
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.service, javax.print.attribute.standard.SheetCollate.UNCOLLATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.Collation defaultCollation() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.getDefaultSheetCollate
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.defaultCollation, javax.print.attribute.standard.SheetCollate.COLLATED, javafx.print.Collation.COLLATED, javafx.print.Collation.UNCOLLATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set supportedCollations() {
        // Байткод инструкций: 63
        // Вызовы методов: java.util.TreeSet.<init>, javax.print.PrintService.getSupportedAttributeValues, java.util.Set.add, java.util.Collections.unmodifiableSet и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.collateSet, com.sun.prism.j2d.print.J2DPrinter.service, javax.print.attribute.standard.SheetCollate.UNCOLLATED, javafx.print.Collation.UNCOLLATED, javax.print.attribute.standard.SheetCollate.COLLATED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javax.print.attribute.standard.Chromaticity getDefaultChromaticity() {
        // Байткод инструкций: 18
        // Вызовы методов: javax.print.PrintService.getDefaultAttributeValue
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.service, javax.print.attribute.standard.Chromaticity.COLOR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PrintColor defaultPrintColor() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.getDefaultChromaticity
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.defColor, javax.print.attribute.standard.Chromaticity.COLOR, javafx.print.PrintColor.COLOR, javafx.print.PrintColor.MONOCHROME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set supportedPrintColor() {
        // Байткод инструкций: 63
        // Вызовы методов: java.util.TreeSet.<init>, javax.print.PrintService.getSupportedAttributeValues, java.util.Set.add, java.util.Collections.unmodifiableSet и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.colorSet, com.sun.prism.j2d.print.J2DPrinter.service, javax.print.attribute.standard.Chromaticity.COLOR, javafx.print.PrintColor.COLOR, javax.print.attribute.standard.Chromaticity.MONOCHROME
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PrintSides defaultSides() {
        // Байткод инструкций: 39
        // Вызовы методов: javax.print.PrintService.getDefaultAttributeValue
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.defSides, com.sun.prism.j2d.print.J2DPrinter.service, javax.print.attribute.standard.Sides.ONE_SIDED, javafx.print.PrintSides.ONE_SIDED, javax.print.attribute.standard.Sides.DUPLEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set supportedSides() {
        // Байткод инструкций: 73
        // Вызовы методов: java.util.TreeSet.<init>, javax.print.PrintService.getSupportedAttributeValues, java.util.Set.add, java.util.Collections.unmodifiableSet и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.sidesSet, com.sun.prism.j2d.print.J2DPrinter.service, javax.print.attribute.standard.Sides.ONE_SIDED, javafx.print.PrintSides.ONE_SIDED, javax.print.attribute.standard.Sides.DUPLEX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int getOrientID(javafx.print.PageOrientation arg0) {
        // Байткод инструкций: 14
        // Доступ к полям: javafx.print.PageOrientation.LANDSCAPE, javafx.print.PageOrientation.REVERSE_LANDSCAPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static javax.print.attribute.standard.OrientationRequested mapOrientation(javafx.print.PageOrientation arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: javafx.print.PageOrientation.REVERSE_PORTRAIT, javax.print.attribute.standard.OrientationRequested.REVERSE_PORTRAIT, javafx.print.PageOrientation.LANDSCAPE, javax.print.attribute.standard.OrientationRequested.LANDSCAPE, javafx.print.PageOrientation.REVERSE_LANDSCAPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javafx.print.PageOrientation reverseMapOrientation(javax.print.attribute.standard.OrientationRequested arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: javax.print.attribute.standard.OrientationRequested.REVERSE_PORTRAIT, javafx.print.PageOrientation.REVERSE_PORTRAIT, javax.print.attribute.standard.OrientationRequested.LANDSCAPE, javafx.print.PageOrientation.LANDSCAPE, javax.print.attribute.standard.OrientationRequested.REVERSE_LANDSCAPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PageOrientation defaultOrientation() {
        // Байткод инструкций: 17
        // Вызовы методов: javax.print.PrintService.getDefaultAttributeValue, com.sun.prism.j2d.print.J2DPrinter.reverseMapOrientation
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.defOrient, com.sun.prism.j2d.print.J2DPrinter.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set supportedOrientation() {
        // Байткод инструкций: 95
        // Вызовы методов: java.util.TreeSet.<init>, javax.print.PrintService.getSupportedAttributeValues, com.sun.prism.j2d.print.J2DPrinter.defaultOrientation, java.util.Set.add, java.util.Collections.unmodifiableSet и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.orientSet, com.sun.prism.j2d.print.J2DPrinter.service, javax.print.attribute.standard.OrientationRequested.PORTRAIT, javafx.print.PageOrientation.PORTRAIT, javax.print.attribute.standard.OrientationRequested.REVERSE_PORTRAIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javax.print.attribute.standard.PrinterResolution getDefaultPrinterResolution() {
        // Байткод инструкций: 18
        // Вызовы методов: javax.print.PrintService.getDefaultAttributeValue, javax.print.attribute.standard.PrinterResolution.<init>
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PrintResolution defaultPrintResolution() {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.getDefaultPrinterResolution, javax.print.attribute.standard.PrinterResolution.getCrossFeedResolution, javax.print.attribute.standard.PrinterResolution.getFeedResolution, com.sun.javafx.print.PrintHelper.createPrintResolution
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.defRes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set supportedPrintResolution() {
        // Байткод инструкций: 76
        // Вызовы методов: java.util.TreeSet.<init>, javax.print.PrintService.getSupportedAttributeValues, com.sun.prism.j2d.print.J2DPrinter.defaultPrintResolution, java.util.Set.add, javax.print.attribute.standard.PrinterResolution.getCrossFeedResolution и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.resSet, com.sun.prism.j2d.print.J2DPrinter$PrintResolutionComparator.theComparator, com.sun.prism.j2d.print.J2DPrinter.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javax.print.attribute.standard.PrintQuality getDefaultPrintQuality() {
        // Байткод инструкций: 18
        // Вызовы методов: javax.print.PrintService.getDefaultAttributeValue
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.service, javax.print.attribute.standard.PrintQuality.NORMAL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.PrintQuality defaultPrintQuality() {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.getDefaultPrintQuality
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.defQuality, javax.print.attribute.standard.PrintQuality.DRAFT, javafx.print.PrintQuality.DRAFT, javax.print.attribute.standard.PrintQuality.HIGH, javafx.print.PrintQuality.HIGH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set supportedPrintQuality() {
        // Байткод инструкций: 83
        // Вызовы методов: java.util.TreeSet.<init>, javax.print.PrintService.getSupportedAttributeValues, java.util.Set.add, java.util.Collections.unmodifiableSet и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.qualitySet, com.sun.prism.j2d.print.J2DPrinter.service, javafx.print.PrintQuality.NORMAL, javax.print.attribute.standard.PrintQuality.NORMAL, javax.print.attribute.standard.PrintQuality.DRAFT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.print.Paper getPaperForMedia(javax.print.attribute.standard.Media arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.populateMedia, com.sun.prism.j2d.print.J2DPrinter.defaultPaper, com.sun.prism.j2d.print.J2DPrinter.getPaper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.print.Paper defaultPaper() {
        // Байткод инструкций: 34
        // Вызовы методов: javax.print.PrintService.getDefaultAttributeValue, com.sun.prism.j2d.print.J2DPrinter.getPaper
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.defPaper, com.sun.prism.j2d.print.J2DPrinter.service, javafx.print.Paper.NA_LETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set supportedPapers() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.populateMedia
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.paperSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void initPredefinedMediaMaps() {
        // Байткод инструкций: 149
        // Вызовы методов: java.util.Map.entry, java.util.Map.ofEntries, java.util.Map.of и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.predefinedPaperMap, javax.print.attribute.standard.MediaSizeName.NA_LETTER, javafx.print.Paper.NA_LETTER, javax.print.attribute.standard.MediaSizeName.TABLOID, javafx.print.Paper.TABLOID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void populateMedia() {
        // Байткод инструкций: 77
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.initPredefinedMediaMaps, javax.print.PrintService.getSupportedAttributeValues, java.util.TreeSet.<init>, com.sun.prism.j2d.print.J2DPrinter.addPaper, java.util.Set.add и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.paperSet, com.sun.prism.j2d.print.J2DPrinter.service, com.sun.prism.j2d.print.J2DPrinter$PaperComparator.theComparator, com.sun.prism.j2d.print.J2DPrinter$PaperSourceComparator.theComparator, com.sun.prism.j2d.print.J2DPrinter.paperSourceSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.print.PaperSource defaultPaperSource() {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.defPaperSource, javafx.print.PaperSource.AUTOMATIC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set supportedPaperSources() {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.populateMedia
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.paperSourceSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final synchronized javafx.print.PaperSource getPaperSource(javax.print.attribute.standard.MediaTray arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.populateMedia, java.util.Map.get, com.sun.prism.j2d.print.J2DPrinter.addPaperSource
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.paperSourceSet, com.sun.prism.j2d.print.J2DPrinter.trayToSourceMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javax.print.attribute.standard.MediaTray getTrayForPaperSource(javafx.print.PaperSource arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.populateMedia, java.util.Map.get
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.paperSourceSet, com.sun.prism.j2d.print.J2DPrinter.sourceToTrayMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final synchronized javafx.print.PaperSource addPaperSource(javax.print.attribute.standard.MediaTray arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.Map.get, javax.print.attribute.standard.MediaTray.toString, com.sun.javafx.print.PrintHelper.createPaperSource, java.util.HashMap.<init>, java.util.Map.put
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.predefinedTrayMap, com.sun.prism.j2d.print.J2DPrinter.trayToSourceMap, com.sun.prism.j2d.print.J2DPrinter.sourceToTrayMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.print.Paper createPaper(javax.print.attribute.standard.MediaSizeName arg0) {
        // Байткод инструкций: 31
        // Числовые константы: 1000.0, 1000.0
        // Вызовы методов: javax.print.attribute.standard.MediaSize.getMediaSizeForName, javax.print.attribute.standard.MediaSize.getX, javax.print.attribute.standard.MediaSize.getY, javax.print.attribute.standard.MediaSizeName.toString, com.sun.javafx.print.PrintHelper.createPaper
        // Доступ к полям: com.sun.javafx.print.Units.MM
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private final synchronized javafx.print.Paper addPaper(javax.print.attribute.standard.MediaSizeName arg0) {
        // Байткод инструкций: 46
        // Вызовы методов: java.util.Map.get, com.sun.prism.j2d.print.J2DPrinter.createPaper, javax.print.PrintService.getDefaultAttributeValue, java.util.Map.put
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.predefinedPaperMap, com.sun.prism.j2d.print.J2DPrinter.service, com.sun.prism.j2d.print.J2DPrinter.paperToMediaMap, com.sun.prism.j2d.print.J2DPrinter.mediaToPaperMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.print.Paper getPaper(javax.print.attribute.standard.MediaSizeName arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.populateMedia, java.util.Map.get
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.mediaToPaperMap, javafx.print.Paper.NA_LETTER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javax.print.attribute.standard.MediaSizeName getMediaSizeName(javafx.print.Paper arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.populateMedia, java.util.Map.get, javafx.print.Paper.getWidth, javafx.print.Paper.getHeight, javax.print.attribute.standard.MediaSize.findMedia
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.paperToMediaMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.geometry.Rectangle2D printableArea(javafx.print.Paper arg0) {
        // Байткод инструкций: 129
        // Числовые константы: 72.0, 72.0, 3.0, 0.75, 1.5 и еще 5
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.getMediaSizeName, javax.print.attribute.HashPrintRequestAttributeSet.<init>, javax.print.attribute.PrintRequestAttributeSet.add, javax.print.PrintService.getSupportedAttributeValues, javax.print.attribute.standard.MediaPrintableArea.getX и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.service
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    javafx.print.PageLayout defaultPageLayout() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinter.defaultPaper, com.sun.prism.j2d.print.J2DPrinter.defaultOrientation, javafx.print.Printer.createPageLayout
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinter.defaultLayout, com.sun.prism.j2d.print.J2DPrinter.fxPrinter, javafx.print.Printer$MarginType.DEFAULT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
