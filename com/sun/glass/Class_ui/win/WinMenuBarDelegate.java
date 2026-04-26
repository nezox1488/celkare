package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinMenuBarDelegate.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinMenuBarDelegate extends com.sun.glass.ui.win.WinMenuImpl implements com.sun.glass.ui.delegate.MenuBarDelegate {

    // ========== ПОЛЯ ==========
    private final com.sun.glass.ui.MenuBar owner;

    // ========== МЕТОДЫ ==========

    WinMenuBarDelegate(com.sun.glass.ui.MenuBar arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.win.WinMenuImpl.<init>
        // Доступ к полям: com.sun.glass.ui.win.WinMenuBarDelegate.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.MenuBar getOwner() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinMenuBarDelegate.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean createMenuBar() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.win.WinMenuBarDelegate.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean insert(com.sun.glass.ui.delegate.MenuDelegate arg0, int arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.win.WinMenuDelegate.getParent, com.sun.glass.ui.win.WinMenuBarDelegate.insertSubmenu
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(com.sun.glass.ui.delegate.MenuDelegate arg0, int arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.win.WinMenuBarDelegate.removeMenu
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getNativeMenu() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.win.WinMenuBarDelegate.getHMENU
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
