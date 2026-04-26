package com.sun.prism.sw;

// Декомпилировано с демаппингом из: com/sun/prism/sw/SWTexturePool.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class SWTexturePool extends com.sun.prism.impl.BaseResourcePool implements com.sun.prism.impl.TextureResourcePool {

    // ========== ПОЛЯ ==========
    static final com.sun.prism.sw.SWTexturePool instance;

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
        // Вызовы методов: com.sun.prism.sw.SWTexturePool.maxVram, java.lang.Math.min
        // Доступ к полям: com.sun.prism.impl.PrismSettings.targetVram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private SWTexturePool() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.sw.SWTexturePool.targetVram, com.sun.prism.sw.SWTexturePool.maxVram, com.sun.prism.impl.BaseResourcePool.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long used() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long size(com.sun.prism.sw.SWTexture arg0) {
        // Байткод инструкций: 20
        // Числовые константы: 4
        // Вызовы методов: com.sun.prism.sw.SWTexture.getPhysicalWidth, com.sun.prism.sw.SWTexture.getPhysicalHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long estimateTextureSize(int arg0, int arg1, com.sun.prism.PixelFormat arg2) {
        // Байткод инструкций: 21
        // Числовые константы: 4
        // Вызовы методов: com.sun.prism.PixelFormat.ordinal
        // Доступ к полям: com.sun.prism.sw.SWTexturePool$1.$SwitchMap$com$sun$prism$PixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long estimateRTTextureSize(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Числовые константы: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long size(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.sw.SWTexturePool.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
