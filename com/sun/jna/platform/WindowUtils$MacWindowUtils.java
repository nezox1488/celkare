package com.sun.jna.platform;

// Декомпилировано с демаппингом из: com/sun/jna/platform/WindowUtils$MacWindowUtils.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class WindowUtils$MacWindowUtils extends com.sun.jna.platform.WindowUtils$NativeWindowUtils {

    // ========== ПОЛЯ ==========
    private static final java.lang.String WDRAG = "apple.awt.draggableWindowBackground";

    // ========== МЕТОДЫ ==========

    private WindowUtils$MacWindowUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.WindowUtils$NativeWindowUtils.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isWindowAlphaSupported() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private com.sun.jna.platform.WindowUtils$MacWindowUtils$OSXMaskingContentPane installMaskingPane(java.awt.Window arg0) {
        // Байткод инструкций: 59
        // Вызовы методов: javax.swing.RootPaneContainer.getContentPane, com.sun.jna.platform.WindowUtils$MacWindowUtils$OSXMaskingContentPane.<init>, javax.swing.RootPaneContainer.setContentPane, java.awt.Window.getComponentCount, java.awt.Window.getComponent и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setWindowTransparent(java.awt.Window arg0, boolean arg1) {
        // Байткод инструкций: 23
        // Строковые константы: "setWindowTransparent"
        // Вызовы методов: java.awt.Window.getBackground, java.awt.Color.getAlpha, com.sun.jna.platform.WindowUtils$MacWindowUtils.setBackgroundTransparent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void fixWindowDragging(java.awt.Window arg0, java.lang.String arg1) {
        // Байткод инструкций: 49
        // Строковые константы: "apple.awt.draggableWindowBackg...", "apple.awt.draggableWindowBackg...", "(): To avoid content dragging,..." и еще 6
        // Вызовы методов: javax.swing.RootPaneContainer.getRootPane, javax.swing.JRootPane.getClientProperty, javax.swing.JRootPane.putClientProperty, java.awt.Window.isDisplayable, java.lang.StringBuilder.<init>
        // Доступ к полям: java.lang.Boolean.FALSE, java.lang.System.err
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWindowAlpha(java.awt.Window arg0, float arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Window.alpha", "setWindowAlpha"
        // Вызовы методов: javax.swing.RootPaneContainer.getRootPane, java.lang.Float.<init>, javax.swing.JRootPane.putClientProperty, com.sun.jna.platform.WindowUtils$MacWindowUtils.fixWindowDragging, com.sun.jna.platform.WindowUtils$MacWindowUtils$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setWindowMask(java.awt.Component arg0, java.awt.image.Raster arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.jna.platform.WindowUtils$MacWindowUtils.toShape, com.sun.jna.platform.WindowUtils$MacWindowUtils.setWindowMask, java.awt.Component.getWidth, java.awt.Component.getHeight, java.awt.Rectangle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWindowMask(java.awt.Component arg0, java.awt.Shape arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "setWindowMask"
        // Вызовы методов: com.sun.jna.platform.WindowUtils$MacWindowUtils.installMaskingPane, com.sun.jna.platform.WindowUtils$MacWindowUtils$OSXMaskingContentPane.setMask, com.sun.jna.platform.WindowUtils$MacWindowUtils.setBackgroundTransparent
        // Доступ к полям: com.sun.jna.platform.WindowUtils.MASK_NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setBackgroundTransparent(java.awt.Window arg0, boolean arg1, java.lang.String arg2) {
        // Байткод инструкций: 72
        // Строковые константы: "transparent-old-bg", "transparent-old-bg", "transparent-old-bg"
        // Вызовы методов: javax.swing.RootPaneContainer.getRootPane, java.awt.Window.getBackground, javax.swing.JRootPane.putClientProperty, java.awt.Color.<init>, java.awt.Window.setBackground и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    WindowUtils$MacWindowUtils(com.sun.jna.platform.WindowUtils$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.WindowUtils$MacWindowUtils.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
