package com.sun.jna.platform;

// Декомпилировано с демаппингом из: com/sun/jna/platform/WindowUtils$X11WindowUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class WindowUtils$X11WindowUtils extends com.sun.jna.platform.WindowUtils$NativeWindowUtils {

    // ========== ПОЛЯ ==========
    private boolean didCheck;
    private long[] alphaVisualIDs;
    private static final long OPAQUE = 4294967295;
    private static final java.lang.String OPACITY = "_NET_WM_WINDOW_OPACITY";

    // ========== МЕТОДЫ ==========

    private WindowUtils$X11WindowUtils() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.platform.WindowUtils$NativeWindowUtils.<init>
        // Доступ к полям: com.sun.jna.platform.WindowUtils$X11WindowUtils.alphaVisualIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static com.sun.jna.platform.unix.X11$Pixmap createBitmap(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, java.awt.image.Raster arg2) {
        // Байткод инструкций: 197
        // Числовые константы: 2, 4, 6
        // Вызовы методов: java.awt.image.Raster.getBounds, com.sun.jna.platform.unix.X11.XCreatePixmap, com.sun.jna.NativeLong.<init>, com.sun.jna.platform.unix.X11.XCreateGC, com.sun.jna.platform.unix.X11.XSetForeground и другие...
        // Доступ к полям: com.sun.jna.platform.unix.X11.INSTANCE, java.awt.Rectangle.x, java.awt.Rectangle.width, java.awt.Rectangle.y, java.awt.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isWindowAlphaSupported() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.jna.platform.WindowUtils$X11WindowUtils.getAlphaVisualIDs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static long getVisualID(java.awt.GraphicsConfiguration arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "getVisual"
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getMethod, java.lang.reflect.Method.invoke, java.lang.Number.longValue, java.lang.Exception.printStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public java.awt.GraphicsConfiguration getAlphaCompatibleGraphicsConfiguration() {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.jna.platform.WindowUtils$X11WindowUtils.isWindowAlphaSupported, java.awt.GraphicsEnvironment.getLocalGraphicsEnvironment, java.awt.GraphicsEnvironment.getScreenDevices, java.awt.GraphicsDevice.getConfigurations, com.sun.jna.platform.WindowUtils$X11WindowUtils.getVisualID и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private synchronized long[] getAlphaVisualIDs() {
        // Байткод инструкций: 183
        // Числовые константы: 14
        // Вызовы методов: com.sun.jna.platform.unix.X11.XOpenDisplay, com.sun.jna.platform.unix.X11.XDefaultScreen, com.sun.jna.platform.unix.X11$XVisualInfo.<init>, com.sun.jna.NativeLong.<init>, com.sun.jna.ptr.IntByReference.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.WindowUtils$X11WindowUtils.didCheck, com.sun.jna.platform.WindowUtils$X11WindowUtils.alphaVisualIDs, com.sun.jna.platform.unix.X11.INSTANCE, com.sun.jna.platform.unix.X11$XVisualInfo.screen, com.sun.jna.platform.unix.X11$XVisualInfo.depth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.jna.platform.unix.X11$Window getContentWindow(java.awt.Window arg0, com.sun.jna.platform.unix.X11$Display arg1, com.sun.jna.platform.unix.X11$Window arg2, java.awt.Point arg3) {
        // Байткод инструкций: 105
        // Вызовы методов: java.awt.Frame.isUndecorated, java.awt.Dialog.isUndecorated, com.sun.jna.platform.unix.X11$WindowByReference.<init>, com.sun.jna.ptr.PointerByReference.<init>, com.sun.jna.ptr.IntByReference.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.unix.X11.INSTANCE, com.sun.jna.platform.unix.X11$XWindowAttributes.x, java.awt.Point.x, com.sun.jna.platform.unix.X11$XWindowAttributes.y, java.awt.Point.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static com.sun.jna.platform.unix.X11$Window getDrawable(java.awt.Component arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.jna.Native.getComponentID, com.sun.jna.platform.unix.X11$Window.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setWindowAlpha(java.awt.Window arg0, float arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "This X11 display does not prov..."
        // Вызовы методов: com.sun.jna.platform.WindowUtils$X11WindowUtils.isWindowAlphaSupported, java.lang.UnsupportedOperationException.<init>, com.sun.jna.platform.WindowUtils$X11WindowUtils$2.<init>, com.sun.jna.platform.WindowUtils$X11WindowUtils.whenDisplayable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWindowTransparent(java.awt.Window arg0, boolean arg1) {
        // Байткод инструкций: 68
        // Строковые константы: "Window must be a RootPaneConta...", "This X11 display does not prov...", "Window GraphicsConfiguration '" и еще 1
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.jna.platform.WindowUtils$X11WindowUtils.isWindowAlphaSupported, java.lang.UnsupportedOperationException.<init>, java.awt.Window.getGraphicsConfiguration, com.sun.jna.platform.WindowUtils$X11WindowUtils.getAlphaCompatibleGraphicsConfiguration и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setWindowShape(java.awt.Window arg0, com.sun.jna.platform.WindowUtils$X11WindowUtils$PixmapSource arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.jna.platform.WindowUtils$X11WindowUtils$4.<init>, com.sun.jna.platform.WindowUtils$X11WindowUtils.whenDisplayable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setMask(java.awt.Component arg0, java.awt.image.Raster arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.jna.platform.WindowUtils$X11WindowUtils.getWindow, com.sun.jna.platform.WindowUtils$X11WindowUtils$5.<init>, com.sun.jna.platform.WindowUtils$X11WindowUtils.setWindowShape
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    WindowUtils$X11WindowUtils(com.sun.jna.platform.WindowUtils$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.WindowUtils$X11WindowUtils.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.jna.platform.unix.X11$Window access$800(java.awt.Component arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.WindowUtils$X11WindowUtils.getDrawable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.jna.platform.unix.X11$Window access$900(java.awt.Window arg0, com.sun.jna.platform.unix.X11$Display arg1, com.sun.jna.platform.unix.X11$Window arg2, java.awt.Point arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.platform.WindowUtils$X11WindowUtils.getContentWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.jna.platform.unix.X11$Pixmap access$1000(com.sun.jna.platform.unix.X11$Display arg0, com.sun.jna.platform.unix.X11$Window arg1, java.awt.image.Raster arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.WindowUtils$X11WindowUtils.createBitmap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
