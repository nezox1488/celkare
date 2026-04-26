package com.sun.prism.j2d;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/J2DPresentable.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class J2DPresentable implements com.sun.prism.Presentable {

    // ========== ПОЛЯ ==========
    com.sun.prism.j2d.J2DResourceFactory factory;
    boolean needsResize;
    java.awt.image.BufferedImage buffer;
    java.nio.IntBuffer field187;
    com.sun.prism.j2d.J2DRTTexture readbackBuffer;

    // ========== МЕТОДЫ ==========

    static com.sun.prism.j2d.J2DPresentable create(com.sun.prism.PresentableState arg0, com.sun.prism.j2d.J2DResourceFactory arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable$Glass.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.prism.j2d.J2DPresentable create(java.awt.image.BufferedImage arg0, com.sun.prism.j2d.J2DResourceFactory arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable$Bimg.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    J2DPresentable(java.awt.image.BufferedImage arg0, com.sun.prism.j2d.J2DResourceFactory arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable.buffer, com.sun.prism.j2d.J2DPresentable.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.ResourceFactory getResourceFactory() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract java.awt.image.BufferedImage createBuffer(int arg0, int arg1);

    public com.sun.prism.Graphics createGraphics() {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable.getContentWidth, com.sun.prism.j2d.J2DPresentable.getContentHeight, com.sun.prism.j2d.J2DPresentable.createBuffer, java.awt.image.BufferedImage.getRaster, java.awt.image.Raster.getDataBuffer и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable.needsResize, com.sun.prism.j2d.J2DPresentable.buffer, com.sun.prism.j2d.J2DPresentable.readbackBuffer, com.sun.prism.j2d.J2DPresentable.ib, com.sun.prism.j2d.J2DPresentable.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.prism.j2d.J2DRTTexture getReadbackBuffer() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable.getContentWidth, com.sun.prism.j2d.J2DPresentable.getContentHeight, com.sun.prism.j2d.J2DResourceFactory.createRTTexture, com.sun.prism.j2d.J2DRTTexture.makePermanent
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable.readbackBuffer, com.sun.prism.j2d.J2DPresentable.factory, com.sun.prism.Texture$WrapMode.CLAMP_NOT_NEEDED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.awt.image.BufferedImage getBackBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Screen getAssociatedScreen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.j2d.J2DResourceFactory.getScreen
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getContentX() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getContentY() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getPixelScaleFactorX() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPixelScaleFactorY() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getPhysicalWidth() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable.getContentWidth, java.awt.image.BufferedImage.getWidth
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPhysicalHeight() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.j2d.J2DPresentable.getContentHeight, java.awt.image.BufferedImage.getHeight
        // Доступ к полям: com.sun.prism.j2d.J2DPresentable.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isMSAA() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
