package com.sun.jna.platform;

// Декомпилировано с демаппингом из: com/sun/jna/platform/WindowUtils$NativeWindowUtils$TransparentContentPane.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class WindowUtils$NativeWindowUtils$TransparentContentPane extends javax.swing.JPanel implements java.awt.event.AWTEventListener {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private boolean transparent;
    final com.sun.jna.platform.WindowUtils$NativeWindowUtils this$0;

    // ========== МЕТОДЫ ==========

    public WindowUtils$NativeWindowUtils$TransparentContentPane(com.sun.jna.platform.WindowUtils$NativeWindowUtils arg0, java.awt.Container arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "Center"
        // Вызовы методов: java.awt.BorderLayout.<init>, javax.swing.JPanel.<init>, com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.add, com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.setTransparent, javax.swing.JComponent.setOpaque
        // Доступ к полям: com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addNotify() {
        // Байткод инструкций: 7
        // Числовые константы: 2
        // Вызовы методов: javax.swing.JPanel.addNotify, java.awt.Toolkit.getDefaultToolkit, java.awt.Toolkit.addAWTEventListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeNotify() {
        // Байткод инструкций: 6
        // Вызовы методов: java.awt.Toolkit.getDefaultToolkit, java.awt.Toolkit.removeAWTEventListener, javax.swing.JPanel.removeNotify
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransparent(boolean arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.setOpaque, com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.setDoubleBuffered, com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.repaint
        // Доступ к полям: com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.transparent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void eventDispatched(java.awt.AWTEvent arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.awt.AWTEvent.getID, java.awt.event.ContainerEvent.getChild, javax.swing.SwingUtilities.isDescendingFrom, com.sun.jna.platform.WindowUtils$NativeWindowUtils.setDoubleBuffered
        // Доступ к полям: com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void paint(java.awt.Graphics arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: java.awt.Graphics.getClipBounds, com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.getWidth, com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.getHeight, java.awt.image.BufferedImage.<init>, java.awt.image.BufferedImage.createGraphics и другие...
        // Доступ к полям: com.sun.jna.platform.WindowUtils$NativeWindowUtils$TransparentContentPane.transparent, java.awt.Rectangle.width, java.awt.Rectangle.height, java.awt.AlphaComposite.Clear, java.awt.Rectangle.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void paintDirect(java.awt.image.BufferedImage arg0, java.awt.Rectangle arg1);

}
