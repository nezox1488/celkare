package com.sun.prism.sw;

// Декомпилировано с демаппингом из: com/sun/prism/sw/SWRTTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class SWRTTexture extends com.sun.prism.sw.SWArgbPreTexture implements com.sun.prism.RTTexture {

    // ========== ПОЛЯ ==========
    private com.sun.pisces.PiscesRenderer field178;
    private com.sun.pisces.JavaSurface surface;
    private final com.sun.javafx.geom.Rectangle dimensions;
    private boolean isOpaque;

    // ========== МЕТОДЫ ==========

    SWRTTexture(com.sun.prism.sw.SWResourceFactory arg0, int arg1, int arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.prism.sw.SWArgbPreTexture.<init>, com.sun.javafx.geom.Rectangle.<init>, com.sun.prism.sw.SWRTTexture.allocate, com.sun.prism.sw.SWRTTexture.getDataNoClone, com.sun.pisces.JavaSurface.<init>
        // Доступ к полям: com.sun.prism.Texture$WrapMode.CLAMP_TO_ZERO, com.sun.prism.sw.SWRTTexture.dimensions, com.sun.prism.sw.SWRTTexture.surface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.pisces.JavaSurface getSurface() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWRTTexture.surface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int[] getPixels() {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.sw.SWRTTexture.getDataNoClone
        // Доступ к полям: com.sun.prism.sw.SWRTTexture.contentWidth, com.sun.prism.sw.SWRTTexture.physicalWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean readPixels(java.nio.Buffer arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 27
        // Строковые константы: "reading subtexture not yet sup..."
        // Вызовы методов: com.sun.prism.sw.SWRTTexture.getContentX, com.sun.prism.sw.SWRTTexture.getContentY, com.sun.prism.sw.SWRTTexture.getContentWidth, com.sun.prism.sw.SWRTTexture.getContentHeight, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean readPixels(java.nio.Buffer arg0) {
        // Байткод инструкций: 114
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWRTTexture.getDataNoClone, java.nio.Buffer.clear, java.nio.IntBuffer.put, java.nio.ByteBuffer.put и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWRTTexture.contentHeight, com.sun.prism.sw.SWRTTexture.physicalWidth, com.sun.prism.sw.SWRTTexture.contentWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.glass.ui.Screen getAssociatedScreen() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.sw.SWRTTexture.getResourceFactory, com.sun.prism.sw.SWResourceFactory.getScreen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Graphics createGraphics() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.pisces.PiscesRenderer.<init>, com.sun.prism.sw.SWRTTexture.getResourceFactory, com.sun.prism.sw.SWResourceFactory.getContext, com.sun.prism.sw.SWGraphics.<init>
        // Доступ к полям: com.sun.prism.sw.SWRTTexture.pr, com.sun.prism.sw.SWRTTexture.surface
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isOpaque() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWRTTexture.isOpaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setOpaque(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.prism.sw.SWRTTexture.isOpaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.javafx.geom.Rectangle getDimensions() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWRTTexture.dimensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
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
