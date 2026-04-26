package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/MenuItem.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class MenuItem {

    // ========== ПОЛЯ ==========
    public static final com.sun.glass.ui.MenuItem Separator;
    private final com.sun.glass.ui.delegate.MenuItemDelegate delegate;
    private java.lang.String title;
    private com.sun.glass.ui.MenuItem$Callback callback;
    private boolean enabled;
    private boolean checked;
    private int shortcutKey;
    private int shortcutModifiers;

    // ========== МЕТОДЫ ==========

    protected MenuItem(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.MenuItem.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MenuItem(java.lang.String arg0, com.sun.glass.ui.MenuItem$Callback arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.MenuItem.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MenuItem(java.lang.String arg0, com.sun.glass.ui.MenuItem$Callback arg1, int arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.MenuItem.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected MenuItem(java.lang.String arg0, com.sun.glass.ui.MenuItem$Callback arg1, int arg2, int arg3, com.sun.glass.ui.Pixels arg4) {
        // Байткод инструкций: 46
        // Строковые константы: "MenuItem creation error."
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.PlatformFactory.getPlatformFactory, com.sun.glass.ui.PlatformFactory.createMenuItemDelegate, com.sun.glass.ui.delegate.MenuItemDelegate.createMenuItem
        // Доступ к полям: com.sun.glass.ui.MenuItem.title, com.sun.glass.ui.MenuItem.callback, com.sun.glass.ui.MenuItem.shortcutKey, com.sun.glass.ui.MenuItem.shortcutModifiers, com.sun.glass.ui.MenuItem.enabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getTitle() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.MenuItem.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTitle(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.delegate.MenuItemDelegate.setTitle
        // Доступ к полям: com.sun.glass.ui.MenuItem.delegate, com.sun.glass.ui.MenuItem.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.MenuItem$Callback getCallback() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.MenuItem.callback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setCallback(com.sun.glass.ui.MenuItem$Callback arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.delegate.MenuItemDelegate.setCallback
        // Доступ к полям: com.sun.glass.ui.MenuItem.delegate, com.sun.glass.ui.MenuItem.callback
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.MenuItem.enabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEnabled(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.delegate.MenuItemDelegate.setEnabled
        // Доступ к полям: com.sun.glass.ui.MenuItem.delegate, com.sun.glass.ui.MenuItem.enabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isChecked() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.MenuItem.checked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setChecked(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.delegate.MenuItemDelegate.setChecked
        // Доступ к полям: com.sun.glass.ui.MenuItem.delegate, com.sun.glass.ui.MenuItem.checked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getShortcutKey() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.MenuItem.shortcutKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getShortcutModifiers() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.MenuItem.shortcutModifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setShortcut(int arg0, int arg1) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.delegate.MenuItemDelegate.setShortcut
        // Доступ к полям: com.sun.glass.ui.MenuItem.delegate, com.sun.glass.ui.MenuItem.shortcutKey, com.sun.glass.ui.MenuItem.shortcutModifiers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean setPixels(com.sun.glass.ui.Pixels arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.delegate.MenuItemDelegate.setPixels
        // Доступ к полям: com.sun.glass.ui.MenuItem.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.sun.glass.ui.delegate.MenuItemDelegate getDelegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.MenuItem.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
