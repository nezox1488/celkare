package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/MaskMarlinAlphaConsumer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class MaskMarlinAlphaConsumer implements com.sun.marlin.MarlinAlphaConsumer {

    // ========== ПОЛЯ ==========
    int x;
    int y;
    int width;
    int height;
    final byte[] alphas;
    final java.nio.ByteBuffer alphabuffer;
    final com.sun.prism.impl.shape.MaskData maskdata;
    boolean useFastFill;
    int fastFillThreshold;
    com.sun.marlin.OffHeapArray ALPHA_MAP_USED;
    static final byte[] ALPHA_MAP;
    static final com.sun.marlin.OffHeapArray ALPHA_MAP_UNSAFE;
    static final byte[] ALPHA_MAP_NO_AA;
    static final com.sun.marlin.OffHeapArray ALPHA_MAP_UNSAFE_NO_AA;

    // ========== МЕТОДЫ ==========

    public MaskMarlinAlphaConsumer(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.impl.shape.MaskData.<init>, java.nio.ByteBuffer.wrap
        // Доступ к полям: com.sun.marlin.MaskMarlinAlphaConsumer.maskdata, com.sun.marlin.MaskMarlinAlphaConsumer.ALPHA_MAP_USED, com.sun.marlin.MaskMarlinAlphaConsumer.alphas, com.sun.marlin.MaskMarlinAlphaConsumer.alphabuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBoundsNoClone(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 50
        // Вызовы методов: com.sun.prism.impl.shape.MaskData.update
        // Доступ к полям: com.sun.marlin.MaskMarlinAlphaConsumer.x, com.sun.marlin.MaskMarlinAlphaConsumer.y, com.sun.marlin.MaskMarlinAlphaConsumer.width, com.sun.marlin.MaskMarlinAlphaConsumer.height, com.sun.marlin.MaskMarlinAlphaConsumer.maskdata
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getOriginX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.marlin.MaskMarlinAlphaConsumer.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getOriginY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.marlin.MaskMarlinAlphaConsumer.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.marlin.MaskMarlinAlphaConsumer.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.marlin.MaskMarlinAlphaConsumer.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getAlphaLength() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.marlin.MaskMarlinAlphaConsumer.alphas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.prism.impl.shape.MaskData getMaskData() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.marlin.MaskMarlinAlphaConsumer.maskdata
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setMaxAlpha(int arg0) {
        // Байткод инструкций: 11
        // Доступ к полям: com.sun.marlin.MaskMarlinAlphaConsumer.ALPHA_MAP_UNSAFE_NO_AA, com.sun.marlin.MaskMarlinAlphaConsumer.ALPHA_MAP_UNSAFE, com.sun.marlin.MaskMarlinAlphaConsumer.ALPHA_MAP_USED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static byte[] buildAlphaMap(int arg0) {
        // Байткод инструкций: 31
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean supportBlockFlags() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clearAlphas(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.sun.marlin.MaskMarlinAlphaConsumer.width, com.sun.marlin.MaskMarlinAlphaConsumer.y, com.sun.marlin.MaskMarlinAlphaConsumer.alphas
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAndClearRelativeAlphas(int[] arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 149
        // Вызовы методов: java.lang.Math.min, java.util.Arrays.fill, sun.misc.Unsafe.getByte, com.sun.marlin.IntArrayCache.fill и другие...
        // Доступ к полям: com.sun.marlin.MaskMarlinAlphaConsumer.alphas, com.sun.marlin.MaskMarlinAlphaConsumer.width, com.sun.marlin.MaskMarlinAlphaConsumer.y, com.sun.marlin.OffHeapArray.UNSAFE, com.sun.marlin.MaskMarlinAlphaConsumer.ALPHA_MAP_USED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAndClearRelativeAlphas(int[] arg0, int[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 357
        // Числовые константы: 2147483647, 2147483647, 2147483647, 2147483647, 2147483647 и еще 2
        // Вызовы методов: java.lang.Math.min, java.util.Arrays.fill, com.sun.marlin.FloatMath.max, com.sun.marlin.FloatMath.min, sun.misc.Unsafe.getByte и другие...
        // Доступ к полям: com.sun.marlin.MaskMarlinAlphaConsumer.alphas, com.sun.marlin.MaskMarlinAlphaConsumer.width, com.sun.marlin.MaskMarlinAlphaConsumer.y, com.sun.marlin.OffHeapArray.UNSAFE, com.sun.marlin.MaskMarlinAlphaConsumer.ALPHA_MAP_USED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
