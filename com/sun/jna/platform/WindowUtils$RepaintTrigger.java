package com.sun.jna.platform;

// Декомпилировано с демаппингом из: com/sun/jna/platform/WindowUtils$RepaintTrigger.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class WindowUtils$RepaintTrigger extends javax.swing.JComponent {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private final com.sun.jna.platform.WindowUtils$RepaintTrigger$Listener listener;
    private final javax.swing.JComponent content;
    private java.awt.Rectangle dirty;

    // ========== МЕТОДЫ ==========

    public WindowUtils$RepaintTrigger(javax.swing.JComponent arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: javax.swing.JComponent.<init>, com.sun.jna.platform.WindowUtils$RepaintTrigger.createListener
        // Доступ к полям: com.sun.jna.platform.WindowUtils$RepaintTrigger.listener, com.sun.jna.platform.WindowUtils$RepaintTrigger.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addNotify() {
        // Байткод инструкций: 24
        // Числовые константы: 48
        // Вызовы методов: javax.swing.JComponent.addNotify, javax.swing.SwingUtilities.getWindowAncestor, com.sun.jna.platform.WindowUtils$RepaintTrigger.getParent, java.awt.Container.getSize, com.sun.jna.platform.WindowUtils$RepaintTrigger.setSize
        // Доступ к полям: com.sun.jna.platform.WindowUtils$RepaintTrigger.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeNotify() {
        // Байткод инструкций: 18
        // Вызовы методов: java.awt.Toolkit.getDefaultToolkit, java.awt.Toolkit.removeAWTEventListener, javax.swing.SwingUtilities.getWindowAncestor, java.awt.Window.removeComponentListener, java.awt.Window.removeWindowListener
        // Доступ к полям: com.sun.jna.platform.WindowUtils$RepaintTrigger.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void paintComponent(java.awt.Graphics arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.awt.Graphics.getClipBounds, java.awt.Rectangle.contains, java.awt.Rectangle.union, javax.swing.JComponent.repaint
        // Доступ к полям: com.sun.jna.platform.WindowUtils$RepaintTrigger.dirty, com.sun.jna.platform.WindowUtils$RepaintTrigger.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.jna.platform.WindowUtils$RepaintTrigger$Listener createListener() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.WindowUtils$RepaintTrigger$Listener.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javax.swing.JComponent access$000(com.sun.jna.platform.WindowUtils$RepaintTrigger arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.WindowUtils$RepaintTrigger.content
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
