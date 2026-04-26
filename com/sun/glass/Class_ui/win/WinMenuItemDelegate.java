package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinMenuItemDelegate.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinMenuItemDelegate implements com.sun.glass.ui.delegate.MenuItemDelegate {

    // ========== ПОЛЯ ==========
    private final com.sun.glass.ui.MenuItem owner;
    private com.sun.glass.ui.win.WinMenuImpl parent;
    private int cmdID;

    // ========== МЕТОДЫ ==========

    public WinMenuItemDelegate(com.sun.glass.ui.MenuItem arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.glass.ui.win.WinMenuItemDelegate.parent, com.sun.glass.ui.win.WinMenuItemDelegate.cmdID, com.sun.glass.ui.win.WinMenuItemDelegate.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.MenuItem getOwner() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinMenuItemDelegate.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean createMenuItem(java.lang.String arg0, com.sun.glass.ui.MenuItem$Callback arg1, int arg2, int arg3, com.sun.glass.ui.Pixels arg4, boolean arg5, boolean arg6) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setTitle(java.lang.String arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.win.WinMenuItemDelegate.getOwner, com.sun.glass.ui.MenuItem.getShortcutKey, com.sun.glass.ui.MenuItem.getShortcutModifiers, com.sun.glass.ui.win.WinMenuItemDelegate.getTitle, com.sun.glass.ui.win.WinMenuImpl.setItemTitle
        // Доступ к полям: com.sun.glass.ui.win.WinMenuItemDelegate.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setCallback(com.sun.glass.ui.MenuItem$Callback arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setShortcut(int arg0, int arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.glass.ui.win.WinMenuItemDelegate.getOwner, com.sun.glass.ui.MenuItem.getTitle, com.sun.glass.ui.win.WinMenuItemDelegate.getTitle, com.sun.glass.ui.win.WinMenuImpl.setItemTitle
        // Доступ к полям: com.sun.glass.ui.win.WinMenuItemDelegate.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setPixels(com.sun.glass.ui.Pixels arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setEnabled(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.win.WinMenuImpl.enableItem
        // Доступ к полям: com.sun.glass.ui.win.WinMenuItemDelegate.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean setChecked(boolean arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.win.WinMenuImpl.checkItem
        // Доступ к полям: com.sun.glass.ui.win.WinMenuItemDelegate.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String getTitle(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.sun.glass.ui.win.WinMenuImpl getParent() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinMenuItemDelegate.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setParent(com.sun.glass.ui.win.WinMenuImpl arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.glass.ui.win.WinMenuItemDelegate$CommandIDManager.freeID, com.sun.glass.ui.win.WinMenuItemDelegate$CommandIDManager.getID
        // Доступ к полям: com.sun.glass.ui.win.WinMenuItemDelegate.parent, com.sun.glass.ui.win.WinMenuItemDelegate.cmdID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getCmdID() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.win.WinMenuItemDelegate.cmdID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
