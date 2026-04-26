package com.sun.prism.impl;

// Декомпилировано с демаппингом из: com/sun/prism/impl/PrismSettings.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class PrismSettings {

    // ========== ПОЛЯ ==========
    public static final boolean verbose;
    public static final boolean debug;
    public static final boolean trace;
    public static final boolean printAllocs;
    public static final boolean isVsyncEnabled;
    public static final boolean dirtyOptsEnabled;
    public static final boolean occlusionCullingEnabled;
    public static final boolean scrollCacheOpt;
    public static final boolean threadCheck;
    public static final boolean cacheSimpleShapes;
    public static final boolean cacheComplexShapes;
    public static final boolean useNewImageLoader;
    public static final java.util.List tryOrder;
    public static final int prismStatFrequency;
    public static final com.sun.prism.impl.PrismSettings$RasterizerType rasterizerSpec;
    public static final java.lang.String refType;
    public static final boolean forceRepaint;
    public static final boolean noFallback;
    public static final boolean showDirtyRegions;
    public static final boolean showOverdraw;
    public static final boolean printRenderGraph;
    public static final int minRTTSize;
    public static final int dirtyRegionCount;
    public static final boolean disableBadDriverWarning;
    public static final boolean forceGPU;
    public static final int maxTextureSize;
    public static final int primTextureSize;
    public static final boolean disableRegionCaching;
    public static final boolean forcePow2;
    public static final boolean noClampToZero;
    public static final boolean disableD3D9Ex;
    public static final boolean allowHiDPIScaling;
    public static final long maxVram;
    public static final long targetVram;
    public static final boolean poolStats;
    public static final boolean poolDebug;
    public static final boolean disableEffects;
    public static final int glyphCacheWidth;
    public static final int glyphCacheHeight;
    public static final java.lang.String perfLog;
    public static final boolean perfLogExitFlush;
    public static final boolean perfLogFirstPaintFlush;
    public static final boolean perfLogFirstPaintExit;
    public static final boolean superShader;
    public static final boolean forceUploadingPainter;
    public static final boolean forceAlphaTestShader;
    public static final boolean forceNonAntialiasedShape;

    // ========== МЕТОДЫ ==========

    private PrismSettings() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void printBooleanOption(boolean arg0, java.lang.String arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "Not "
        // Вызовы методов: java.io.PrintStream.println, java.io.PrintStream.print, java.lang.String.charAt, java.lang.Character.toLowerCase, java.lang.String.substring
        // Доступ к полям: java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int parseInt(java.lang.String arg0, int arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 13
        // Строковые константы: "true"
        // Вызовы методов: java.lang.String.equalsIgnoreCase, com.sun.prism.impl.PrismSettings.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int parseInt(java.lang.String arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Integer.parseInt, java.io.PrintStream.println
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static long parseLong(java.lang.String arg0, long arg1, long arg2, java.lang.String arg3) {
        // Байткод инструкций: 125
        // Строковые константы: "%", "k", "K" и еще 4
        // Числовые константы: 100.0, 100.0, 1024, 1048576, 1073741824
        // Вызовы методов: java.lang.String.length, java.lang.String.endsWith, java.lang.String.substring, java.lang.Double.parseDouble, java.lang.Math.round и другие...
        // Доступ к полям: java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static java.lang.String[] split(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.StringTokenizer.<init>, java.util.StringTokenizer.countTokens, java.util.StringTokenizer.hasMoreTokens, java.util.StringTokenizer.nextToken
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean getBoolean(java.util.Properties arg0, java.lang.String arg1, boolean arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Properties.getProperty, java.lang.Boolean.parseBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean getBoolean(java.util.Properties arg0, java.lang.String arg1, boolean arg2, boolean arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Properties.getProperty, java.lang.String.length, java.lang.Boolean.parseBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int getInt(java.util.Properties arg0, java.lang.String arg1, int arg2, int arg3, java.lang.String arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Properties.getProperty, com.sun.prism.impl.PrismSettings.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getInt(java.util.Properties arg0, java.lang.String arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Properties.getProperty, com.sun.prism.impl.PrismSettings.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static long getLong(java.util.Properties arg0, java.lang.String arg1, long arg2, java.lang.String arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Properties.getProperty, com.sun.prism.impl.PrismSettings.parseLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static long getLong(java.util.Properties arg0, java.lang.String arg1, long arg2, long arg3, java.lang.String arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Properties.getProperty, com.sun.prism.impl.PrismSettings.parseLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static java.lang.Object lambda$static$0() {
        // Байткод инструкций: 2
        // Вызовы методов: java.lang.System.getProperties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
