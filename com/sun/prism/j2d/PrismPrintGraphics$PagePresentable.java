package com.sun.prism.j2d;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/PrismPrintGraphics$PagePresentable.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class PrismPrintGraphics$PagePresentable extends com.sun.prism.j2d.J2DPresentable {

    // ========== ПОЛЯ ==========
    private int width;
    private int height;
    static com.sun.prism.j2d.J2DResourceFactory factory;
    private boolean opaque;

    // ========== МЕТОДЫ ==========

    PrismPrintGraphics$PagePresentable(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable.<init>
        // Доступ к полям: com.sun.prism.j2d.PrismPrintGraphics$PagePresentable.factory, com.sun.prism.j2d.PrismPrintGraphics$PagePresentable.width, com.sun.prism.j2d.PrismPrintGraphics$PagePresentable.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage createBuffer(int arg0, int arg1) {
        // Байткод инструкций: 5
        // Строковые константы: "cannot create new buffers for ..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean lockResources(com.sun.prism.PresentableState arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean prepare(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Cannot prepare an image"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean present() {
        // Байткод инструкций: 5
        // Строковые константы: "Cannot present on image"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getContentWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.PrismPrintGraphics$PagePresentable.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getContentHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.PrismPrintGraphics$PagePresentable.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setOpaque(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.j2d.PrismPrintGraphics$PagePresentable.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpaque() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.PrismPrintGraphics$PagePresentable.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
