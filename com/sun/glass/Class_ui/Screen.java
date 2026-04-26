package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/Screen.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Screen {

    // ========== ПОЛЯ ==========
    private static volatile java.util.List screens;
    private static final int dpiOverride;
    private static com.sun.glass.ui.Screen$EventHandler eventHandler;
    private volatile long ptr;
    private volatile int adapter;
    private final int depth;
    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final int platformX;
    private final int platformY;
    private final int platformWidth;
    private final int platformHeight;
    private final int visibleX;
    private final int visibleY;
    private final int visibleWidth;
    private final int visibleHeight;
    private final int resolutionX;
    private final int resolutionY;
    private final float platformScaleX;
    private final float platformScaleY;
    private final float outputScaleX;
    private final float outputScaleY;

    // ========== МЕТОДЫ ==========

    public static double getVideoRefreshPeriod() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.staticScreen_getVideoRefreshPeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static com.sun.glass.ui.Screen getMainScreen() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Screen.getScreens, java.util.List.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.util.List getScreens() {
        // Байткод инструкций: 10
        // Строковые константы: "Internal graphics not initiali..."
        // Вызовы методов: java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.glass.ui.Screen.screens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Screen(long arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, float arg16, float arg17, float arg18, float arg19) {
        // Байткод инструкций: 74
        // Вызовы методов: java.lang.Object.<init> и другие...
        // Доступ к полям: com.sun.glass.ui.Screen.ptr, com.sun.glass.ui.Screen.depth, com.sun.glass.ui.Screen.x, com.sun.glass.ui.Screen.y, com.sun.glass.ui.Screen.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getDepth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.depth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPlatformX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.platformX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPlatformY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.platformY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPlatformWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.platformWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPlatformHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.platformHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float fromPlatformX(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.glass.ui.Screen.x, com.sun.glass.ui.Screen.platformX, com.sun.glass.ui.Screen.platformScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float fromPlatformY(int arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.glass.ui.Screen.y, com.sun.glass.ui.Screen.platformY, com.sun.glass.ui.Screen.platformScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int toPlatformX(float arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Math.round
        // Доступ к полям: com.sun.glass.ui.Screen.platformX, com.sun.glass.ui.Screen.x, com.sun.glass.ui.Screen.platformScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int toPlatformY(float arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Math.round
        // Доступ к полям: com.sun.glass.ui.Screen.platformY, com.sun.glass.ui.Screen.y, com.sun.glass.ui.Screen.platformScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float portionIntersectsPlatformRect(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 61
        // Вызовы методов: java.lang.Math.max, java.lang.Math.min и другие...
        // Доступ к полям: com.sun.glass.ui.Screen.platformX, com.sun.glass.ui.Screen.platformY, com.sun.glass.ui.Screen.platformWidth, com.sun.glass.ui.Screen.platformHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public boolean containsPlatformRect(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.glass.ui.Screen.containsPlatformCoords
        // Доступ к полям: com.sun.glass.ui.Screen.platformX, com.sun.glass.ui.Screen.platformWidth, com.sun.glass.ui.Screen.platformY, com.sun.glass.ui.Screen.platformHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsPlatformCoords(int arg0, int arg1) {
        // Байткод инструкций: 28
        // Доступ к полям: com.sun.glass.ui.Screen.platformX, com.sun.glass.ui.Screen.platformY, com.sun.glass.ui.Screen.platformWidth, com.sun.glass.ui.Screen.platformHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float getPlatformScaleX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.platformScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getPlatformScaleY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.platformScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getRecommendedOutputScaleX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.outputScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float getRecommendedOutputScaleY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.outputScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getVisibleX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.visibleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getVisibleY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.visibleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getVisibleWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.visibleWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getVisibleHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.visibleHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getResolutionX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.resolutionX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getResolutionY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.resolutionY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long getNativeScreen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void dispose() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.glass.ui.Screen.ptr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getAdapterOrdinal() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Screen.adapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setAdapterOrdinal(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.glass.ui.Screen.adapter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void setEventHandler(com.sun.glass.ui.Screen$EventHandler arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Screen.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void notifySettingsChanged() {
        // Байткод инструкций: 68
        // Вызовы методов: com.sun.glass.ui.Screen.initScreens, com.sun.glass.ui.Screen$EventHandler.handleSettingsChanged, com.sun.glass.ui.Window.getWindows, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.glass.ui.Screen.screens, com.sun.glass.ui.Screen.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void initScreens() {
        // Байткод инструкций: 17
        // Строковые константы: "Internal graphics failed to in..."
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.staticScreen_getScreens, java.lang.RuntimeException.<init>, java.util.Arrays.asList
        // Доступ к полям: com.sun.glass.ui.Screen.screens
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 44
        // Вызовы методов: com.sun.glass.ui.Screen.getNativeScreen, com.sun.glass.ui.Screen.getAdapterOrdinal, com.sun.glass.ui.Screen.getDepth, com.sun.glass.ui.Screen.getX, com.sun.glass.ui.Screen.getY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 116
        // Вызовы методов: java.lang.Object.getClass, java.lang.Float.compare и другие...
        // Доступ к полям: com.sun.glass.ui.Screen.ptr, com.sun.glass.ui.Screen.adapter, com.sun.glass.ui.Screen.depth, com.sun.glass.ui.Screen.x, com.sun.glass.ui.Screen.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 169
        // Вызовы методов: java.lang.Float.floatToIntBits и другие...
        // Доступ к полям: com.sun.glass.ui.Screen.ptr, com.sun.glass.ui.Screen.adapter, com.sun.glass.ui.Screen.depth, com.sun.glass.ui.Screen.x, com.sun.glass.ui.Screen.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static java.lang.Integer lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "com.sun.javafx.screenDPI"
        // Вызовы методов: java.lang.Integer.getInteger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
