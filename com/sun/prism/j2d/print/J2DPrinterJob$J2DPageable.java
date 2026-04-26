package com.sun.prism.j2d.print;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/print/J2DPrinterJob$J2DPageable.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class J2DPrinterJob$J2DPageable implements java.awt.print.Pageable, java.awt.print.Printable {

    // ========== ПОЛЯ ==========
    private volatile boolean pageDone;
    private int currPageIndex;
    private volatile com.sun.prism.j2d.print.J2DPrinterJob$PageInfo newPageInfo;
    private com.sun.prism.j2d.print.J2DPrinterJob$PageInfo currPageInfo;
    private java.awt.print.PageFormat currPageFormat;
    final com.sun.prism.j2d.print.J2DPrinterJob this$0;

    // ========== МЕТОДЫ ==========

    private J2DPrinterJob$J2DPageable(com.sun.prism.j2d.print.J2DPrinterJob arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.this$0, com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.currPageIndex, com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.newPageInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean waitForNextPage(int arg0) {
        // Байткод инструкций: 121
        // Числовые константы: 1000
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob$ExitLoopRunnable.<init>, com.sun.glass.ui.Application.invokeLater, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isFxUserThread, com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.clearScene и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.this$0, com.sun.prism.j2d.print.J2DPrinterJob.elo, com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.currPageInfo, com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.pageDone, com.sun.prism.j2d.print.J2DPrinterJob.monitor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.awt.print.PageFormat getPageFormatFromLayout(javafx.print.PageLayout arg0) {
        // Байткод инструкций: 139
        // Вызовы методов: java.awt.print.Paper.<init>, javafx.print.PageLayout.getPaper, javafx.print.Paper.getWidth, javafx.print.Paper.getHeight, javafx.print.PageLayout.getPageOrientation и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob$1.$SwitchMap$javafx$print$PageOrientation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean getPage(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.waitForNextPage
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.currPageIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int print(java.awt.Graphics arg0, java.awt.print.PageFormat arg1, int arg2) {
        // Байткод инструкций: 48
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.getPage, java.awt.print.PageFormat.getImageableX, java.awt.print.PageFormat.getImageableY, java.awt.print.PageFormat.getImageableWidth, java.awt.print.PageFormat.getImageableHeight
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.this$0, com.sun.prism.j2d.print.J2DPrinterJob.jobError, com.sun.prism.j2d.print.J2DPrinterJob.jobDone, com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.currPageInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void printNode(javafx.scene.Node arg0, java.awt.Graphics arg1, int arg2, int arg3) {
        // Байткод инструкций: 38
        // Строковые константы: "printNode caught exception."
        // Вызовы методов: com.sun.prism.j2d.PrismPrintGraphics.<init>, com.sun.javafx.scene.NodeHelper.getPeer, com.sun.javafx.sg.prism.NGNode.render, java.io.PrintStream.println, java.lang.Throwable.printStackTrace
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.print.Printable getPrintable(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.getPage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.awt.print.PageFormat getPageFormat(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.getPage
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.currPageFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getNumberOfPages() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void implPrintPage(javafx.print.PageLayout arg0, javafx.scene.Node arg1) {
        // Байткод инструкций: 100
        // Числовые константы: 1000
        // Вызовы методов: com.sun.prism.j2d.print.J2DPrinterJob$PageInfo.<init>, java.lang.Object.notify, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.isFxUserThread, java.lang.Object.<init> и другие...
        // Доступ к полям: com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.pageDone, com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.this$0, com.sun.prism.j2d.print.J2DPrinterJob.monitor, com.sun.prism.j2d.print.J2DPrinterJob$J2DPageable.newPageInfo, com.sun.prism.j2d.print.J2DPrinterJob.elo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
