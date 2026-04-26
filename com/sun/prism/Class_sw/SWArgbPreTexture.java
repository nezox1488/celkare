package com.sun.prism.sw;

// Декомпилировано с демаппингом из: com/sun/prism/sw/SWArgbPreTexture.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class SWArgbPreTexture extends com.sun.prism.sw.SWTexture {

    // ========== ПОЛЯ ==========
    private int[] data;
    private int offset;
    private boolean hasAlpha;

    // ========== МЕТОДЫ ==========

    SWArgbPreTexture(com.sun.prism.sw.SWResourceFactory arg0, com.sun.prism.Texture$WrapMode arg1, int arg2, int arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.sw.SWTexture.<init>
        // Доступ к полям: com.sun.prism.sw.SWArgbPreTexture.hasAlpha, com.sun.prism.sw.SWArgbPreTexture.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    SWArgbPreTexture(com.sun.prism.sw.SWArgbPreTexture arg0, com.sun.prism.Texture$WrapMode arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.prism.sw.SWTexture.<init>
        // Доступ к полям: com.sun.prism.sw.SWArgbPreTexture.hasAlpha, com.sun.prism.sw.SWArgbPreTexture.data, com.sun.prism.sw.SWArgbPreTexture.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int[] getDataNoClone() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWArgbPreTexture.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    int getOffset() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWArgbPreTexture.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    boolean hasAlpha() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWArgbPreTexture.hasAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.PixelFormat getPixelFormat() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void update(java.nio.Buffer arg0, com.sun.prism.PixelFormat arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, boolean arg9) {
        // Байткод инструкций: 107
        // Вызовы методов: java.io.PrintStream.println, com.sun.prism.sw.SWArgbPreTexture.checkDimensions, com.sun.prism.sw.SWArgbPreTexture.allocate, com.sun.prism.PixelFormat.ordinal, java.lang.UnsupportedOperationException.<init> и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.sw.SWArgbPreTexture$1.$SwitchMap$com$sun$prism$PixelFormat, com.sun.javafx.image.impl.ByteRgb.getter, com.sun.prism.sw.SWArgbPreTexture.hasAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void update(com.sun.prism.MediaFrame arg0, boolean arg1) {
        // Байткод инструкций: 87
        // Вызовы методов: com.sun.prism.MediaFrame.getPixelFormat, java.io.PrintStream.println, com.sun.prism.MediaFrame.holdFrame, com.sun.prism.MediaFrame.convertToFormat, com.sun.prism.MediaFrame.releaseFrame и другие...
        // Доступ к полям: com.sun.prism.impl.PrismSettings.debug, java.lang.System.out, com.sun.prism.PixelFormat.INT_ARGB_PRE, com.sun.prism.sw.SWArgbPreTexture.allocated, com.sun.prism.sw.SWArgbPreTexture.offset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void checkDimensions(int arg0, int arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "srcw must be >=0", "srch must be >=0", "srcw exceeds WIDTH" и еще 1
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.prism.sw.SWArgbPreTexture.physicalWidth, com.sun.prism.sw.SWArgbPreTexture.physicalHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void applyCompositeAlpha(float arg0) {
        // Байткод инструкций: 67
        // Строковые константы: "Cannot apply composite alpha t..."
        // Числовые константы: 0.5, 16777215
        // Вызовы методов: java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: com.sun.prism.sw.SWArgbPreTexture.allocated, com.sun.prism.sw.SWArgbPreTexture.hasAlpha, com.sun.prism.sw.SWArgbPreTexture.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void allocateBuffer() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.prism.sw.SWArgbPreTexture.physicalWidth, com.sun.prism.sw.SWArgbPreTexture.physicalHeight, com.sun.prism.sw.SWArgbPreTexture.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.Texture createSharedLockedTexture(com.sun.prism.Texture$WrapMode arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.sw.SWArgbPreTexture.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
