package com.sun.jna.platform;

// Декомпилировано с демаппингом из: com/sun/jna/platform/WindowUtils$W32WindowUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class WindowUtils$W32WindowUtils extends com.sun.jna.platform.WindowUtils$NativeWindowUtils {

    // ========== МЕТОДЫ ==========

    private WindowUtils$W32WindowUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.WindowUtils$NativeWindowUtils.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.jna.platform.win32.WinDef$HWND getHWnd(java.awt.Component arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$HWND.<init>, com.sun.jna.Native.getComponentPointer, com.sun.jna.platform.win32.WinDef$HWND.setPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isWindowAlphaSupported() {
        // Байткод инструкций: 3
        // Строковые константы: "sun.java2d.noddraw"
        // Вызовы методов: java.lang.Boolean.getBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean usingUpdateLayeredWindow(java.awt.Window arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "transparent-old-bg"
        // Вызовы методов: javax.swing.RootPaneContainer.getRootPane, javax.swing.JRootPane.getClientProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void storeAlpha(java.awt.Window arg0, byte arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "transparent-alpha"
        // Вызовы методов: javax.swing.RootPaneContainer.getRootPane, java.lang.Byte.<init>, javax.swing.JRootPane.putClientProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte getAlpha(java.awt.Window arg0) {
        // Байткод инструкций: 20
        // Строковые константы: "transparent-alpha"
        // Вызовы методов: javax.swing.RootPaneContainer.getRootPane, javax.swing.JRootPane.getClientProperty, java.lang.Byte.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setWindowAlpha(java.awt.Window arg0, float arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "Set sun.java2d.noddraw=true to..."
        // Вызовы методов: com.sun.jna.platform.WindowUtils$W32WindowUtils.isWindowAlphaSupported, java.lang.UnsupportedOperationException.<init>, com.sun.jna.platform.WindowUtils$W32WindowUtils$1.<init>, com.sun.jna.platform.WindowUtils$W32WindowUtils.whenDisplayable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWindowTransparent(java.awt.Window arg0, boolean arg1) {
        // Байткод инструкций: 46
        // Строковые константы: "Window must be a RootPaneConta...", "Set sun.java2d.noddraw=true to..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.jna.platform.WindowUtils$W32WindowUtils.isWindowAlphaSupported, java.lang.UnsupportedOperationException.<init>, java.awt.Window.getBackground, java.awt.Color.getAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWindowMask(java.awt.Component arg0, java.awt.Shape arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: java.awt.geom.Area.isPolygonal, com.sun.jna.platform.WindowUtils$W32WindowUtils.setMask, com.sun.jna.platform.WindowUtils$NativeWindowUtils.setWindowMask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setWindowRegion(java.awt.Component arg0, com.sun.jna.platform.win32.WinDef$HRGN arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.jna.platform.WindowUtils$W32WindowUtils$3.<init>, com.sun.jna.platform.WindowUtils$W32WindowUtils.whenDisplayable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setMask(java.awt.Component arg0, java.awt.geom.Area arg1) {
        // Байткод инструкций: 183
        // Строковые константы: "Area is not polygonal: "
        // Вызовы методов: java.awt.geom.Area.getPathIterator, java.awt.geom.PathIterator.getWindingRule, java.util.ArrayList.<init>, java.awt.geom.PathIterator.isDone, java.awt.geom.PathIterator.currentSegment и другие...
        // Доступ к полям: com.sun.jna.platform.win32.GDI32.INSTANCE, com.sun.jna.platform.win32.WinUser$POINT.x, com.sun.jna.platform.win32.WinUser$POINT.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setMask(java.awt.Component arg0, java.awt.image.Raster arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.jna.platform.win32.GDI32.CreateRectRgn, com.sun.jna.platform.WindowUtils$W32WindowUtils$4.<init>, com.sun.jna.platform.RasterRangesUtils.outputOccupiedRanges, com.sun.jna.platform.win32.GDI32.DeleteObject, com.sun.jna.platform.WindowUtils$W32WindowUtils.setWindowRegion и другие...
        // Доступ к полям: com.sun.jna.platform.win32.GDI32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    WindowUtils$W32WindowUtils(com.sun.jna.platform.WindowUtils$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.WindowUtils$W32WindowUtils.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.jna.platform.win32.WinDef$HWND access$400(com.sun.jna.platform.WindowUtils$W32WindowUtils arg0, java.awt.Component arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.WindowUtils$W32WindowUtils.getHWnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$500(com.sun.jna.platform.WindowUtils$W32WindowUtils arg0, java.awt.Window arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.WindowUtils$W32WindowUtils.usingUpdateLayeredWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static void access$600(com.sun.jna.platform.WindowUtils$W32WindowUtils arg0, java.awt.Window arg1, byte arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.WindowUtils$W32WindowUtils.storeAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static byte access$700(com.sun.jna.platform.WindowUtils$W32WindowUtils arg0, java.awt.Window arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.platform.WindowUtils$W32WindowUtils.getAlpha
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
