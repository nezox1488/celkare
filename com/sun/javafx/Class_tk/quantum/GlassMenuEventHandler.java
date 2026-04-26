package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/GlassMenuEventHandler.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class GlassMenuEventHandler extends com.sun.glass.ui.Menu$EventHandler {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.menu.MenuBase menuBase;
    private boolean menuOpen;

    // ========== МЕТОДЫ ==========

    public GlassMenuEventHandler(com.sun.javafx.menu.MenuBase arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Menu$EventHandler.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassMenuEventHandler.menuBase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleMenuOpening(com.sun.glass.ui.Menu arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.menu.MenuBase.show
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassMenuEventHandler.menuBase, com.sun.javafx.tk.quantum.GlassMenuEventHandler.menuOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleMenuClosed(com.sun.glass.ui.Menu arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.menu.MenuBase.hide
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassMenuEventHandler.menuBase, com.sun.javafx.tk.quantum.GlassMenuEventHandler.menuOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean isMenuOpen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassMenuEventHandler.menuOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
