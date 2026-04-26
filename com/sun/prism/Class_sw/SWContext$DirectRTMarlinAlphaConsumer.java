package com.sun.prism.sw;

// Декомпилировано с демаппингом из: com/sun/prism/sw/SWContext$DirectRTMarlinAlphaConsumer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class SWContext$DirectRTMarlinAlphaConsumer implements com.sun.marlin.MarlinAlphaConsumer {

    // ========== ПОЛЯ ==========
    private byte[] alpha_map;
    private int x;
    private int y;
    private int field54;
    private int field105;
    private int rowNum;
    private com.sun.pisces.PiscesRenderer field178;

    // ========== МЕТОДЫ ==========

    SWContext$DirectRTMarlinAlphaConsumer() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initConsumer(int arg0, int arg1, int arg2, int arg3, com.sun.pisces.PiscesRenderer arg4) {
        // Байткод инструкций: 19
        // Доступ к полям: com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.x, com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.y, com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.w, com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.h, com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.rowNum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOriginX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOriginY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.w
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.h
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setMaxAlpha(int arg0) {
        // Байткод инструкций: 41
        // Доступ к полям: com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.alpha_map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean supportBlockFlags() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clearAlphas(int arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAndClearRelativeAlphas(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.pisces.PiscesRenderer.emitAndClearAlphaRow, com.sun.marlin.IntArrayCache.check и другие...
        // Доступ к полям: com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.pr, com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.alpha_map, com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.x, com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.rowNum, com.sun.prism.sw.SWContext$DirectRTMarlinAlphaConsumer.w
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAndClearRelativeAlphas(int[] arg0, int[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
