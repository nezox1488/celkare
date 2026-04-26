package com.sun.jna.platform;

// Декомпилировано с демаппингом из: com/sun/jna/platform/RasterRangesUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class RasterRangesUtils {

    // ========== ПОЛЯ ==========
    private static final int[] subColMasks;
    private static final java.util.Comparator COMPARATOR;

    // ========== МЕТОДЫ ==========

    public RasterRangesUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean outputOccupiedRanges(java.awt.image.Raster arg0, com.sun.jna.platform.RasterRangesUtils$RangesOutput arg1) {
        // Байткод инструкций: 106
        // Числовые константы: -16777216, 16777215, -16777216, 16777215
        // Вызовы методов: java.awt.image.Raster.getBounds, java.awt.image.Raster.getSampleModel, java.awt.image.SampleModel.getNumBands, java.awt.image.Raster.getParent, java.awt.image.Raster.getDataBuffer и другие...
        // Доступ к полям: java.awt.Rectangle.x, java.awt.Rectangle.y, java.awt.Rectangle.width, java.awt.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean outputOccupiedRangesOfBinaryPixels(byte[] arg0, int arg1, int arg2, com.sun.jna.platform.RasterRangesUtils$RangesOutput arg3) {
        // Байткод инструкций: 179
        // Вызовы методов: java.util.HashSet.<init>, java.util.TreeSet.<init>, java.awt.Rectangle.<init>, java.util.Set.add, com.sun.jna.platform.RasterRangesUtils.mergeRects и другие...
        // Доступ к полям: java.util.Collections.EMPTY_SET, com.sun.jna.platform.RasterRangesUtils.COMPARATOR, com.sun.jna.platform.RasterRangesUtils.subColMasks, java.awt.Rectangle.x, java.awt.Rectangle.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean outputOccupiedRanges(int[] arg0, int arg1, int arg2, int arg3, com.sun.jna.platform.RasterRangesUtils$RangesOutput arg4) {
        // Байткод инструкций: 124
        // Вызовы методов: java.util.HashSet.<init>, java.util.TreeSet.<init>, java.awt.Rectangle.<init>, java.util.Set.add, com.sun.jna.platform.RasterRangesUtils.mergeRects и другие...
        // Доступ к полям: java.util.Collections.EMPTY_SET, com.sun.jna.platform.RasterRangesUtils.COMPARATOR, java.awt.Rectangle.x, java.awt.Rectangle.y, java.awt.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.util.Set mergeRects(java.util.Set arg0, java.util.Set arg1) {
        // Байткод инструкций: 106
        // Вызовы методов: java.util.HashSet.<init>, java.util.Set.isEmpty, java.util.Set.size, java.util.Set.toArray, java.util.Set.remove и другие...
        // Доступ к полям: java.awt.Rectangle.x, java.awt.Rectangle.width, java.awt.Rectangle.y, java.awt.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
