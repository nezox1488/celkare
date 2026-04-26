package com.sun.jna.platform.dnd;

// Декомпилировано с демаппингом из: com/sun/jna/platform/dnd/GhostedDragImage.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class GhostedDragImage {

    // ========== ПОЛЯ ==========
    private static final float DEFAULT_ALPHA = 0.5;
    private java.awt.Window dragImage;
    private java.awt.Point origin;
    private static final int SLIDE_INTERVAL = 33;

    // ========== МЕТОДЫ ==========

    public GhostedDragImage(java.awt.Component arg0, javax.swing.Icon arg1, java.awt.Point arg2, java.awt.Point arg3) {
        // Байткод инструкций: 59
        // Строковые константы: "###overrideRedirect###"
        // Числовые константы: 0.5
        // Вызовы методов: java.lang.Object.<init>, javax.swing.SwingUtilities.getWindowAncestor, java.awt.Window.getGraphicsConfiguration, javax.swing.JOptionPane.getRootFrame, com.sun.jna.platform.dnd.GhostedDragImage$1.<init> и другие...
        // Доступ к полям: com.sun.jna.platform.dnd.GhostedDragImage.dragImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAlpha(float arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.WindowUtils.setWindowAlpha
        // Доступ к полям: com.sun.jna.platform.dnd.GhostedDragImage.dragImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 7
        // Вызовы методов: java.awt.Window.dispose
        // Доступ к полям: com.sun.jna.platform.dnd.GhostedDragImage.dragImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void move(java.awt.Point arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.awt.Window.setLocation
        // Доступ к полям: com.sun.jna.platform.dnd.GhostedDragImage.origin, com.sun.jna.platform.dnd.GhostedDragImage.dragImage, java.awt.Point.x, java.awt.Point.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void returnToOrigin() {
        // Байткод инструкций: 19
        // Вызовы методов: javax.swing.Timer.<init>, com.sun.jna.platform.dnd.GhostedDragImage$3.<init>, javax.swing.Timer.addActionListener, javax.swing.Timer.setInitialDelay, javax.swing.Timer.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.awt.Window access$000(com.sun.jna.platform.dnd.GhostedDragImage arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.dnd.GhostedDragImage.dragImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.awt.Point access$100(com.sun.jna.platform.dnd.GhostedDragImage arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.dnd.GhostedDragImage.origin
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
