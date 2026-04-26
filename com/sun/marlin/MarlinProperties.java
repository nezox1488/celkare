package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/MarlinProperties.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class MarlinProperties {

    // ========== МЕТОДЫ ==========

    private MarlinProperties() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isUseThreadLocal() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.useThreadLocal", "true"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int getInitialEdges() {
        // Байткод инструкций: 8
        // Строковые константы: "prism.marlin.edges"
        // Числовые константы: 65536
        // Вызовы методов: com.sun.marlin.MarlinProperties.getInteger, com.sun.marlin.MarlinProperties.align
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getInitialPixelWidth() {
        // Байткод инструкций: 8
        // Строковые константы: "prism.marlin.pixelWidth"
        // Числовые константы: 32768
        // Вызовы методов: com.sun.marlin.MarlinProperties.getInteger, com.sun.marlin.MarlinProperties.align
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getInitialPixelHeight() {
        // Байткод инструкций: 8
        // Строковые константы: "prism.marlin.pixelHeight"
        // Числовые константы: 32768
        // Вызовы методов: com.sun.marlin.MarlinProperties.getInteger, com.sun.marlin.MarlinProperties.align
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isProfileQuality() {
        // Байткод инструкций: 23
        // Строковые константы: "prism.marlin.profile", "quality", "quality" и еще 1
        // Вызовы методов: com.sun.marlin.MarlinProperties.getString, java.lang.String.equals, com.sun.marlin.MarlinUtils.logInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int getSubPixel_Log2_X() {
        // Байткод инструкций: 6
        // Строковые константы: "prism.marlin.subPixel_log2_X"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getInteger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getSubPixel_Log2_Y() {
        // Байткод инструкций: 14
        // Строковые константы: "prism.marlin.subPixel_log2_Y"
        // Вызовы методов: com.sun.marlin.MarlinProperties.isProfileQuality, com.sun.marlin.MarlinProperties.getInteger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int getBlockSize_Log2() {
        // Байткод инструкций: 6
        // Строковые константы: "prism.marlin.blockSize_log2"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getInteger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isForceRLE() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.forceRLE", "false"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isForceNoRLE() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.forceNoRLE", "false"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUseTileFlags() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.useTileFlags", "true"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUseTileFlagsWithHeuristics() {
        // Байткод инструкций: 12
        // Строковые константы: "prism.marlin.useTileFlags.useH...", "true"
        // Вызовы методов: com.sun.marlin.MarlinProperties.isUseTileFlags, com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int getRLEMinWidth() {
        // Байткод инструкций: 6
        // Строковые константы: "prism.marlin.rleMinWidth"
        // Числовые константы: 2147483647
        // Вызовы методов: com.sun.marlin.MarlinProperties.getInteger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static boolean isUseSimplifier() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.useSimplifier", "false"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUsePathSimplifier() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.usePathSimplifier", "false"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static float getPathSimplifierPixelTolerance() {
        // Байткод инструкций: 8
        // Строковые константы: "prism.marlin.pathSimplifier.pi..."
        // Числовые константы: 0.001, 10.0
        // Вызовы методов: com.sun.marlin.MarlinProperties.getFloat
        // Доступ к полям: com.sun.marlin.MarlinConst.MIN_SUBPIXELS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static boolean isDoClip() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.clip", "true"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isDoClipRuntimeFlag() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.clip.runtime.enab...", "false"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isDoClipAtRuntime() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.clip.runtime", "true"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isDoClipSubdivider() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.clip.subdivider", "true"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static float getSubdividerMinLength() {
        // Байткод инструкций: 6
        // Строковые константы: "prism.marlin.clip.subdivider.m..."
        // Числовые константы: 100.0, -Infinity, Infinity
        // Вызовы методов: com.sun.marlin.MarlinProperties.getFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static boolean isDoStats() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.doStats", "false"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isDoMonitors() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.doMonitors", "false"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isDoChecks() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.doChecks", "false"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isLoggingEnabled() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.log", "false"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isUseLogger() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.useLogger", "false"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isLogCreateContext() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.logCreateContext", "false"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isLogUnsafeMalloc() {
        // Байткод инструкций: 4
        // Строковые константы: "prism.marlin.logUnsafeMalloc", "false"
        // Вызовы методов: com.sun.marlin.MarlinProperties.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static float getCurveLengthError() {
        // Байткод инструкций: 6
        // Строковые константы: "prism.marlin.curve_len_err"
        // Числовые константы: 0.01, 1.0E-6
        // Вызовы методов: com.sun.marlin.MarlinProperties.getFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getCubicDecD2() {
        // Байткод инструкций: 14
        // Строковые константы: "prism.marlin.cubic_dec_d2"
        // Числовые константы: 2.5, 1.0E-5, 4.0
        // Вызовы методов: com.sun.marlin.MarlinProperties.isProfileQuality, com.sun.marlin.MarlinProperties.getFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getCubicIncD1() {
        // Байткод инструкций: 14
        // Строковые константы: "prism.marlin.cubic_inc_d1"
        // Числовые константы: 0.2, 0.5, 1.0E-6
        // Вызовы методов: com.sun.marlin.MarlinProperties.isProfileQuality, com.sun.marlin.MarlinProperties.getFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public static float getQuadDecD2() {
        // Байткод инструкций: 14
        // Строковые константы: "prism.marlin.quad_dec_d2"
        // Числовые константы: 0.5, 1.0E-5, 4.0
        // Вызовы методов: com.sun.marlin.MarlinProperties.isProfileQuality, com.sun.marlin.MarlinProperties.getFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    static java.lang.String getString(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean getBoolean(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.security.AccessController.doPrivileged, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int getInteger(java.lang.String arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 41
        // Вызовы методов: java.security.AccessController.doPrivileged, java.lang.Integer.decode, java.lang.Integer.intValue, com.sun.marlin.MarlinUtils.logInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int align(int arg0, int arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.marlin.FloatMath.ceil_int
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static double getDouble(java.lang.String arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 42
        // Вызовы методов: java.security.AccessController.doPrivileged, java.lang.Double.parseDouble, com.sun.marlin.MarlinUtils.logInfo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static float getFloat(java.lang.String arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.marlin.MarlinProperties.getDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private static java.lang.String lambda$getDouble$3(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$getInteger$2(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$getBoolean$1(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$getString$0(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.System.getProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
