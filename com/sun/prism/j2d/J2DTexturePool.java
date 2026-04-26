package com.sun.prism.j2d;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/J2DTexturePool.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class J2DTexturePool extends com.sun.prism.impl.BaseResourcePool implements com.sun.prism.impl.TextureResourcePool {

    // ========== ПОЛЯ ==========
    static final com.sun.prism.j2d.J2DTexturePool instance;

    // ========== МЕТОДЫ ==========

    private static long maxVram() {
        // Байткод инструкций: 11
        // Числовые константы: 4
        // Вызовы методов: java.lang.Runtime.getRuntime, java.lang.Runtime.maxMemory, java.lang.Math.min
        // Доступ к полям: com.sun.prism.impl.PrismSettings.maxVram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long targetVram() {
        // Байткод инструкций: 8
        // Числовые константы: 2
        // Вызовы методов: com.sun.prism.j2d.J2DTexturePool.maxVram, java.lang.Math.min
        // Доступ к полям: com.sun.prism.impl.PrismSettings.targetVram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private J2DTexturePool() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.j2d.J2DTexturePool.targetVram, com.sun.prism.j2d.J2DTexturePool.maxVram, com.sun.prism.impl.BaseResourcePool.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long used() {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Runtime.getRuntime, java.lang.Runtime.totalMemory, java.lang.Runtime.freeMemory, java.lang.Runtime.maxMemory, com.sun.prism.j2d.J2DTexturePool.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long size(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 27
        // Строковые константы: "Unrecognized BufferedImage"
        // Числовые константы: 3, 4
        // Вызовы методов: java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long size(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.awt.image.BufferedImage.getWidth, java.awt.image.BufferedImage.getHeight, java.awt.image.BufferedImage.getType, com.sun.prism.j2d.J2DTexturePool.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long estimateTextureSize(int arg0, int arg1, com.sun.prism.PixelFormat arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.prism.PixelFormat.ordinal, java.lang.InternalError.<init>, com.sun.prism.j2d.J2DTexturePool.size
        // Доступ к полям: com.sun.prism.j2d.J2DTexturePool$1.$SwitchMap$com$sun$prism$PixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long estimateRTTextureSize(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.j2d.J2DTexturePool.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "J2D Texture Pool"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long size(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.j2d.J2DTexturePool.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
