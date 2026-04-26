package com.sun.javafx.sg.prism;

// Декомпилировано с демаппингом из: com/sun/javafx/sg/prism/NGCanvas$PixelData.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class NGCanvas$PixelData {

    // ========== ПОЛЯ ==========
    private java.nio.IntBuffer pixels;
    private boolean validPixels;
    private int field128;
    private int field129;

    // ========== МЕТОДЫ ==========

    private NGCanvas$PixelData(int arg0, int arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>, java.nio.IntBuffer.allocate
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$PixelData.pixels, com.sun.javafx.sg.prism.NGCanvas$PixelData.validPixels, com.sun.javafx.sg.prism.NGCanvas$PixelData.cw, com.sun.javafx.sg.prism.NGCanvas$PixelData.ch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void save(com.sun.prism.RTTexture arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.prism.RTTexture.getContentWidth, com.sun.prism.RTTexture.getContentHeight, java.nio.IntBuffer.allocate, java.nio.IntBuffer.rewind, com.sun.prism.RTTexture.readPixels
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$PixelData.cw, com.sun.javafx.sg.prism.NGCanvas$PixelData.ch, com.sun.javafx.sg.prism.NGCanvas$PixelData.pixels, com.sun.javafx.sg.prism.NGCanvas$PixelData.validPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void restore(com.sun.prism.Graphics arg0, int arg1, int arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.prism.Image.fromIntArgbPreData, com.sun.prism.Graphics.getResourceFactory, com.sun.prism.ResourceFactory.createTexture, com.sun.prism.Graphics.drawTexture, com.sun.prism.Texture.dispose
        // Доступ к полям: com.sun.javafx.sg.prism.NGCanvas$PixelData.validPixels, com.sun.javafx.sg.prism.NGCanvas$PixelData.pixels, com.sun.prism.Texture$Usage.DEFAULT, com.sun.prism.Texture$WrapMode.CLAMP_TO_EDGE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
