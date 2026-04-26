package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/Menu.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Menu {

    // ========== ПОЛЯ ==========
    private final com.sun.glass.ui.delegate.MenuDelegate delegate;
    private java.lang.String title;
    private boolean enabled;
    private final java.util.List items;
    private com.sun.glass.ui.Menu$EventHandler eventHandler;

    // ========== МЕТОДЫ ==========

    public com.sun.glass.ui.Menu$EventHandler getEventHandler() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Menu.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setEventHandler(com.sun.glass.ui.Menu$EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Menu.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Menu(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Menu.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected Menu(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "Menu creation error."
        // Вызовы методов: java.lang.Object.<init>, java.util.ArrayList.<init>, com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.PlatformFactory.getPlatformFactory, com.sun.glass.ui.PlatformFactory.createMenuDelegate
        // Доступ к полям: com.sun.glass.ui.Menu.items, com.sun.glass.ui.Menu.title, com.sun.glass.ui.Menu.enabled, com.sun.glass.ui.Menu.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getTitle() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Menu.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTitle(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.delegate.MenuDelegate.setTitle
        // Доступ к полям: com.sun.glass.ui.Menu.delegate, com.sun.glass.ui.Menu.title
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEnabled() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.Menu.enabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setEnabled(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.delegate.MenuDelegate.setEnabled
        // Доступ к полям: com.sun.glass.ui.Menu.delegate, com.sun.glass.ui.Menu.enabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean setPixels(com.sun.glass.ui.Pixels arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.delegate.MenuDelegate.setPixels
        // Доступ к полям: com.sun.glass.ui.Menu.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List getItems() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.Collections.unmodifiableList
        // Доступ к полям: com.sun.glass.ui.Menu.items
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void add(com.sun.glass.ui.Menu arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.List.size, com.sun.glass.ui.Menu.insert
        // Доступ к полям: com.sun.glass.ui.Menu.items
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(com.sun.glass.ui.MenuItem arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.List.size, com.sun.glass.ui.Menu.insert
        // Доступ к полям: com.sun.glass.ui.Menu.items
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void insert(com.sun.glass.ui.Menu arg0, int arg1) throws java.lang.IndexOutOfBoundsException {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.lang.IllegalArgumentException.<init>, java.util.List.size, java.lang.IndexOutOfBoundsException.<init>, com.sun.glass.ui.Menu.getDelegate и другие...
        // Доступ к полям: com.sun.glass.ui.Menu.items, com.sun.glass.ui.Menu.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void insert(com.sun.glass.ui.MenuItem arg0, int arg1) throws java.lang.IndexOutOfBoundsException {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.List.size, java.lang.IndexOutOfBoundsException.<init>, com.sun.glass.ui.MenuItem.getDelegate, com.sun.glass.ui.delegate.MenuDelegate.insert и другие...
        // Доступ к полям: com.sun.glass.ui.Menu.items, com.sun.glass.ui.Menu.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(int arg0) throws java.lang.IndexOutOfBoundsException {
        // Байткод инструкций: 69
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, java.util.List.get, com.sun.glass.ui.delegate.MenuDelegate.remove, com.sun.glass.ui.MenuItem.getDelegate, com.sun.glass.ui.Menu.getDelegate и другие...
        // Доступ к полям: com.sun.glass.ui.Menu.items, com.sun.glass.ui.MenuItem.Separator, com.sun.glass.ui.Menu.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.glass.ui.delegate.MenuDelegate getDelegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.glass.ui.Menu.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void notifyMenuOpening() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.Menu$EventHandler.handleMenuOpening
        // Доступ к полям: com.sun.glass.ui.Menu.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void notifyMenuClosed() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.System.nanoTime, com.sun.glass.ui.Menu$EventHandler.handleMenuClosed
        // Доступ к полям: com.sun.glass.ui.Menu.eventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
