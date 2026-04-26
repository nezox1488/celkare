package com.sun.prism.d3d;

// Декомпилировано с демаппингом из: com/sun/prism/d3d/D3DTextureData.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class D3DTextureData extends com.sun.prism.d3d.D3DResource$D3DRecord {

    // ========== ПОЛЯ ==========
    private final long size;
    private final boolean isRTT;
    private final int samples;

    // ========== МЕТОДЫ ==========

    static long estimateSize(int arg0, int arg1, com.sun.prism.PixelFormat arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.prism.PixelFormat.getBytesPerPixelUnit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long estimateRTSize(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 8
        // Числовые константы: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    D3DTextureData(com.sun.prism.d3d.D3DContext arg0, long arg1, boolean arg2, int arg3, int arg4, com.sun.prism.PixelFormat arg5, int arg6) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.prism.d3d.D3DResource$D3DRecord.<init>, com.sun.prism.d3d.D3DTextureData.estimateRTSize, com.sun.prism.d3d.D3DTextureData.estimateSize, com.sun.prism.impl.PrismTrace.rttCreated, com.sun.prism.impl.PrismTrace.textureCreated
        // Доступ к полям: com.sun.prism.d3d.D3DTextureData.size, com.sun.prism.d3d.D3DTextureData.isRTT, com.sun.prism.d3d.D3DTextureData.samples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getSamples() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DTextureData.samples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    long getSize() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.d3d.D3DTextureData.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected void markDisposed() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.prism.d3d.D3DTextureData.getResource, com.sun.prism.impl.PrismTrace.rttDisposed, com.sun.prism.impl.PrismTrace.textureDisposed, com.sun.prism.d3d.D3DResource$D3DRecord.markDisposed
        // Доступ к полям: com.sun.prism.d3d.D3DTextureData.isRTT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.prism.d3d.D3DTextureData.getResource, com.sun.prism.impl.PrismTrace.rttDisposed, com.sun.prism.impl.PrismTrace.textureDisposed, com.sun.prism.d3d.D3DResource$D3DRecord.dispose
        // Доступ к полям: com.sun.prism.d3d.D3DTextureData.isRTT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
