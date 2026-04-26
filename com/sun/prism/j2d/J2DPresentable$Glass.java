package com.sun.prism.j2d;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/J2DPresentable$Glass.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class J2DPresentable$Glass extends com.sun.prism.j2d.J2DPresentable {

    // ========== ПОЛЯ ==========
    private final com.sun.prism.PresentableState pState;
    private final int theFormat;
    private com.sun.glass.ui.Pixels pixels;
    private com.sun.prism.impl.QueuedPixelSource pixelSource;
    private boolean opaque;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    J2DPresentable$Glass(com.sun.prism.PresentableState arg0, com.sun.prism.j2d.J2DResourceFactory arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable.<init>, com.sun.prism.impl.QueuedPixelSource.<init>, com.sun.prism.PresentableState.getPixelFormat
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable$Glass.pixelSource, com.sun.prism.j2d.J2DPresentable$Glass.pState, com.sun.prism.j2d.J2DPresentable$Glass.theFormat, com.sun.prism.j2d.J2DPresentable$Glass.needsResize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage createBuffer(int arg0, int arg1) {
        // Байткод инструкций: 55
        // Строковые константы: "BYTE_BGRA_PRE pixel format on ...", "BYTE_ARGB pixel format on LITT..."
        // Вызовы методов: java.io.PrintStream.println, java.nio.ByteOrder.nativeOrder, java.awt.image.BufferedImage.<init>, java.lang.UnsupportedOperationException.<init> и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.verbose, java.lang.System.out, com.sun.prism.j2d.J2DPresentable$Glass.theFormat, java.nio.ByteOrder.LITTLE_ENDIAN, java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean lockResources(com.sun.prism.PresentableState arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.prism.PresentableState.getPixelFormat, java.awt.image.BufferedImage.getWidth, com.sun.prism.PresentableState.getWidth, java.awt.image.BufferedImage.getHeight, com.sun.prism.PresentableState.getHeight
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable$Glass.pState, com.sun.prism.j2d.J2DPresentable$Glass.theFormat, com.sun.prism.j2d.J2DPresentable$Glass.buffer, com.sun.prism.j2d.J2DPresentable$Glass.needsResize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean prepare(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.prism.PresentableState.isViewClosed, com.sun.prism.j2d.J2DPresentable$Glass.getPhysicalWidth, com.sun.prism.j2d.J2DPresentable$Glass.getPhysicalHeight, com.sun.prism.impl.QueuedPixelSource.getUnusedPixels, com.sun.glass.ui.Pixels.getPixels и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable$Glass.pState, com.sun.prism.j2d.J2DPresentable$Glass.pixelSource, com.sun.prism.j2d.J2DPresentable$Glass.pixels, com.sun.prism.j2d.J2DPresentable$Glass.$assertionsDisabled, com.sun.prism.j2d.J2DPresentable$Glass.ib
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean present() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.impl.QueuedPixelSource.enqueuePixels, com.sun.prism.PresentableState.uploadPixels
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable$Glass.pixelSource, com.sun.prism.j2d.J2DPresentable$Glass.pixels, com.sun.prism.j2d.J2DPresentable$Glass.pState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getContentWidth() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.PresentableState.getWidth
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable$Glass.pState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getContentHeight() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.PresentableState.getHeight
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable$Glass.pState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setOpaque(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable$Glass.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpaque() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable$Glass.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
