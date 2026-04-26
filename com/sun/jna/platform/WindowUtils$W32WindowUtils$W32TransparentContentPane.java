package com.sun.jna.platform;

// Декомпилировано с демаппингом из: com/sun/jna/platform/WindowUtils$W32WindowUtils$W32TransparentContentPane.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class WindowUtils$W32WindowUtils$W32TransparentContentPane extends com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private com.sun.jna.platform.win32.WinDef$HDC memDC;
    private com.sun.jna.platform.win32.WinDef$HBITMAP hBitmap;
    private com.sun.jna.Pointer pbits;
    private java.awt.Dimension bitmapSize;
    final com.sun.jna.platform.WindowUtils$W32WindowUtils this$0;

    // ========== МЕТОДЫ ==========

    public WindowUtils$W32WindowUtils$W32TransparentContentPane(com.sun.jna.platform.WindowUtils$W32WindowUtils arg0, java.awt.Container arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.<init>
        // Доступ к полям: com.sun.jna.platform.WindowUtils$W32WindowUtils$W32TransparentContentPane.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void disposeBackingStore() {
        // Байткод инструкций: 27
        // Вызовы методов: com.sun.jna.platform.win32.GDI32.DeleteObject, com.sun.jna.platform.win32.GDI32.DeleteDC
        // Доступ к полям: com.sun.jna.platform.win32.GDI32.INSTANCE, com.sun.jna.platform.WindowUtils$W32WindowUtils$W32TransparentContentPane.hBitmap, com.sun.jna.platform.WindowUtils$W32WindowUtils$W32TransparentContentPane.memDC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeNotify() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.removeNotify, com.sun.jna.platform.WindowUtils$W32WindowUtils$W32TransparentContentPane.disposeBackingStore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransparent(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.setTransparent, com.sun.jna.platform.WindowUtils$W32WindowUtils$W32TransparentContentPane.disposeBackingStore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void paintDirect(java.awt.image.BufferedImage arg0, java.awt.Rectangle arg1) {
        // Байткод инструкций: 365
        // Вызовы методов: javax.swing.SwingUtilities.getWindowAncestor, javax.swing.SwingUtilities.convertPoint, java.awt.Window.getWidth, java.awt.Window.getHeight, com.sun.jna.platform.win32.User32.GetDC и другие...
        // Доступ к полям: com.sun.jna.platform.win32.GDI32.INSTANCE, com.sun.jna.platform.win32.User32.INSTANCE, java.awt.Rectangle.x, java.awt.Rectangle.y, java.awt.Rectangle.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
