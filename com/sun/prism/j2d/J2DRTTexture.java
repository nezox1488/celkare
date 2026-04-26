package com.sun.prism.j2d;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/J2DRTTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class J2DRTTexture extends com.sun.prism.j2d.J2DTexture implements com.sun.prism.RTTexture {

    // ========== ПОЛЯ ==========
    protected com.sun.prism.j2d.J2DResourceFactory factory;
    private boolean opaque;

    // ========== МЕТОДЫ ==========

    J2DRTTexture(int arg0, int arg1, com.sun.prism.j2d.J2DResourceFactory arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: java.awt.image.BufferedImage.<init>, com.sun.prism.j2d.J2DTexture.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE, com.sun.javafx.image.impl.IntArgbPre.setter, com.sun.prism.Texture$WrapMode.CLAMP_TO_ZERO, com.sun.prism.j2d.J2DRTTexture.factory, com.sun.prism.j2d.J2DRTTexture.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] getPixels() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.j2d.J2DRTTexture.getBufferedImage, java.awt.image.BufferedImage.getRaster, java.awt.image.WritableRaster.getDataBuffer, java.awt.image.DataBufferInt.getData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean readPixels(java.nio.Buffer arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 27
        // Строковые константы: "reading subtexture not yet sup..."
        // Вызовы методов: com.sun.prism.j2d.J2DRTTexture.getContentX, com.sun.prism.j2d.J2DRTTexture.getContentY, com.sun.prism.j2d.J2DRTTexture.getContentWidth, com.sun.prism.j2d.J2DRTTexture.getContentHeight, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean readPixels(java.nio.Buffer arg0) {
        // Байткод инструкций: 84
        // Вызовы методов: com.sun.prism.j2d.J2DRTTexture.getContentWidth, com.sun.prism.j2d.J2DRTTexture.getContentHeight, com.sun.prism.j2d.J2DRTTexture.getPixels, java.nio.Buffer.clear, java.nio.IntBuffer.put и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.Graphics createGraphics() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.j2d.J2DRTTexture.getBufferedImage, com.sun.prism.j2d.J2DPresentable.create, java.awt.image.BufferedImage.createGraphics, com.sun.prism.j2d.J2DResourceFactory.createJ2DPrismGraphics
        // Доступ к полям: com.sun.prism.j2d.J2DRTTexture.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.awt.Graphics2D createAWTGraphics2D() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.j2d.J2DRTTexture.getBufferedImage, java.awt.image.BufferedImage.createGraphics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.glass.ui.Screen getAssociatedScreen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.j2d.J2DResourceFactory.getScreen
        // Доступ к полям: com.sun.prism.j2d.J2DRTTexture.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void update(com.sun.prism.Image arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "update() not supported for RTT..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2) {
        // Байткод инструкций: 5
        // Строковые константы: "update() not supported for RTT..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 5
        // Строковые константы: "update() not supported for RTT..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.Image arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 5
        // Строковые константы: "update() not supported for RTT..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(java.nio.Buffer arg0, com.sun.prism.PixelFormat arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9) {
        // Байткод инструкций: 5
        // Строковые константы: "update() not supported for RTT..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpaque() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.j2d.J2DRTTexture.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setOpaque(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.j2d.J2DRTTexture.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isVolatile() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isMSAA() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
