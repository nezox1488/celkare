package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/MenuBar.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class MenuBar {

    // ========== ПОЛЯ ==========
    private final com.sun.glass.ui.delegate.MenuBarDelegate delegate;
    private final java.util.List menus;

    // ========== МЕТОДЫ ==========

    protected MenuBar() {
        // Байткод инструкций: 24
        // Строковые константы: "MenuBar creation error."
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.PlatformFactory.getPlatformFactory, com.sun.glass.ui.PlatformFactory.createMenuBarDelegate
        // Доступ к полям: com.sun.glass.ui.MenuBar.menus, com.sun.glass.ui.MenuBar.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    long getNativeMenu() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.delegate.MenuBarDelegate.getNativeMenu
        // Доступ к полям: com.sun.glass.ui.MenuBar.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void add(com.sun.glass.ui.Menu arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.List.size, com.sun.glass.ui.MenuBar.insert
        // Доступ к полям: com.sun.glass.ui.MenuBar.menus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void insert(com.sun.glass.ui.Menu arg0, int arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.Menu.getDelegate, com.sun.glass.ui.delegate.MenuBarDelegate.insert, java.util.List.add
        // Доступ к полям: com.sun.glass.ui.MenuBar.menus, com.sun.glass.ui.MenuBar.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(int arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.List.get, com.sun.glass.ui.Menu.getDelegate, com.sun.glass.ui.delegate.MenuBarDelegate.remove, java.util.List.remove
        // Доступ к полям: com.sun.glass.ui.MenuBar.menus, com.sun.glass.ui.MenuBar.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(com.sun.glass.ui.Menu arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.List.indexOf, com.sun.glass.ui.Menu.getDelegate, com.sun.glass.ui.delegate.MenuBarDelegate.remove, java.util.List.remove
        // Доступ к полям: com.sun.glass.ui.MenuBar.menus, com.sun.glass.ui.MenuBar.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getMenus() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.Collections.unmodifiableList
        // Доступ к полям: com.sun.glass.ui.MenuBar.menus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
