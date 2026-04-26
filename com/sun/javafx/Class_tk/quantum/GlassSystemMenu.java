package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/GlassSystemMenu.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class GlassSystemMenu implements com.sun.javafx.tk.TKSystemMenu {

    // ========== ПОЛЯ ==========
    private java.util.List systemMenus;
    private com.sun.glass.ui.MenuBar glassSystemMenuBar;
    private javafx.beans.InvalidationListener visibilityListener;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    GlassSystemMenu() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassSystemMenu.systemMenus, com.sun.javafx.tk.quantum.GlassSystemMenu.glassSystemMenuBar, com.sun.javafx.tk.quantum.GlassSystemMenu.visibilityListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void createMenuBar() {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.createMenuBar, com.sun.glass.ui.Application.installDefaultMenus, com.sun.javafx.tk.quantum.GlassSystemMenu.setMenus
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassSystemMenu.glassSystemMenuBar, com.sun.javafx.tk.quantum.GlassSystemMenu.systemMenus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected com.sun.glass.ui.MenuBar getMenuBar() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassSystemMenu.glassSystemMenuBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isSupported() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.glass.ui.Application.supportsSystemMenu
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setMenus(java.util.List arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.glass.ui.MenuBar.getMenus, java.util.List.size, java.util.List.get, com.sun.javafx.tk.quantum.GlassSystemMenu.clearMenu, com.sun.glass.ui.MenuBar.remove и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassSystemMenu.systemMenus, com.sun.javafx.tk.quantum.GlassSystemMenu.glassSystemMenuBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearMenu(com.sun.glass.ui.Menu arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.glass.ui.Menu.getItems, java.util.List.size, java.util.List.get, com.sun.glass.ui.MenuItem.setCallback, com.sun.javafx.tk.quantum.GlassSystemMenu.clearMenu
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addMenu(com.sun.glass.ui.Menu arg0, com.sun.javafx.menu.MenuBase arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.glass.ui.Menu.getItems, java.util.List.size, com.sun.javafx.tk.quantum.GlassSystemMenu.insertMenu, com.sun.glass.ui.MenuBar.getMenus
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassSystemMenu.glassSystemMenuBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void insertMenu(com.sun.glass.ui.Menu arg0, com.sun.javafx.menu.MenuBase arg1, int arg2) {
        // Байткод инструкций: 98
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.javafx.tk.quantum.GlassSystemMenu.parseText, com.sun.javafx.menu.MenuBase.isDisable, com.sun.glass.ui.Application.createMenu, com.sun.javafx.tk.quantum.GlassMenuEventHandler.<init> и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassSystemMenu.visibilityListener, com.sun.javafx.tk.quantum.GlassSystemMenu.glassSystemMenuBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setMenuBindings(com.sun.glass.ui.Menu arg0, com.sun.javafx.menu.MenuBase arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.javafx.menu.MenuBase.textProperty, javafx.beans.property.StringProperty.addListener, com.sun.javafx.menu.MenuBase.disableProperty, javafx.beans.property.BooleanProperty.addListener, com.sun.javafx.menu.MenuBase.mnemonicParsingProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void addMenuItem(com.sun.glass.ui.Menu arg0, com.sun.javafx.menu.MenuItemBase arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.glass.ui.Menu.getItems, java.util.List.size, com.sun.javafx.tk.quantum.GlassSystemMenu.insertMenuItem
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void insertMenuItem(com.sun.glass.ui.Menu arg0, com.sun.javafx.menu.MenuItemBase arg1, int arg2) {
        // Байткод инструкций: 138
        // Вызовы методов: com.sun.glass.ui.Application.GetApplication, com.sun.javafx.menu.MenuItemBase.visibleProperty, javafx.beans.property.BooleanProperty.removeListener, javafx.beans.property.BooleanProperty.addListener, com.sun.javafx.menu.MenuItemBase.isVisible и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassSystemMenu.visibilityListener, com.sun.glass.ui.MenuItem.Separator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String parseText(com.sun.javafx.menu.MenuItemBase arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "", "_([^_])", "$1"
        // Вызовы методов: com.sun.javafx.menu.MenuItemBase.getText, java.lang.String.isEmpty, com.sun.javafx.menu.MenuItemBase.isMnemonicParsing, java.lang.String.replaceFirst
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.glass.ui.Pixels getPixels(com.sun.javafx.menu.MenuItemBase arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.javafx.menu.MenuItemBase.getGraphic, javafx.scene.image.ImageView.getImage, javafx.scene.image.Image.getUrl, com.sun.javafx.tk.quantum.PixelUtils.supportedFormatType, com.sun.javafx.tk.Toolkit.getImageAccessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void setShortcut(com.sun.glass.ui.MenuItem arg0, com.sun.javafx.menu.MenuItemBase arg1) {
        // Байткод инструкций: 108
        // Вызовы методов: com.sun.javafx.menu.MenuItemBase.getAccelerator, com.sun.glass.ui.MenuItem.setShortcut, javafx.scene.input.KeyCodeCombination.getCode, com.sun.javafx.PlatformUtil.isMac, com.sun.javafx.PlatformUtil.isLinux и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassSystemMenu.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int glassModifiers(javafx.scene.input.KeyCombination arg0) {
        // Байткод инструкций: 78
        // Вызовы методов: javafx.scene.input.KeyCombination.getShift, javafx.scene.input.KeyCombination.getControl, javafx.scene.input.KeyCombination.getAlt, javafx.scene.input.KeyCombination.getShortcut, com.sun.javafx.PlatformUtil.isLinux и другие...
        // Доступ к полям: javafx.scene.input.KeyCombination$ModifierValue.DOWN, javafx.scene.input.KeyCode.F1, javafx.scene.input.KeyCode.F12, javafx.scene.input.KeyCode.F13, javafx.scene.input.KeyCode.F24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static void lambda$insertMenuItem$11(com.sun.glass.ui.MenuItem arg0, com.sun.javafx.menu.RadioMenuItemBase arg1, javafx.beans.Observable arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.menu.RadioMenuItemBase.isSelected, com.sun.glass.ui.MenuItem.setChecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$insertMenuItem$10(com.sun.glass.ui.MenuItem arg0, com.sun.javafx.menu.CheckMenuItemBase arg1, javafx.beans.Observable arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.menu.CheckMenuItemBase.isSelected, com.sun.glass.ui.MenuItem.setChecked
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$insertMenuItem$9(com.sun.glass.ui.MenuItem arg0, com.sun.javafx.menu.MenuItemBase arg1, javafx.beans.Observable arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassSystemMenu.parseText, com.sun.glass.ui.MenuItem.setTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$insertMenuItem$8(com.sun.glass.ui.MenuItem arg0, com.sun.javafx.menu.MenuItemBase arg1, javafx.beans.Observable arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassSystemMenu.setShortcut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$insertMenuItem$7(com.sun.glass.ui.MenuItem arg0, com.sun.javafx.menu.MenuItemBase arg1, javafx.beans.Observable arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.menu.MenuItemBase.isDisable, com.sun.glass.ui.MenuItem.setEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$insertMenuItem$6(com.sun.glass.ui.MenuItem arg0, com.sun.javafx.menu.MenuItemBase arg1, javafx.beans.Observable arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassSystemMenu.getPixels, com.sun.glass.ui.MenuItem.setPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$insertMenuItem$5(com.sun.glass.ui.MenuItem arg0, com.sun.javafx.menu.MenuItemBase arg1, javafx.beans.Observable arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassSystemMenu.parseText, com.sun.glass.ui.MenuItem.setTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$setMenuBindings$4(com.sun.glass.ui.Menu arg0, com.sun.javafx.menu.MenuBase arg1, javafx.beans.Observable arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassSystemMenu.parseText, com.sun.glass.ui.Menu.setTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$setMenuBindings$3(com.sun.glass.ui.Menu arg0, com.sun.javafx.menu.MenuBase arg1, javafx.beans.Observable arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.menu.MenuBase.isDisable, com.sun.glass.ui.Menu.setEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$setMenuBindings$2(com.sun.glass.ui.Menu arg0, com.sun.javafx.menu.MenuBase arg1, javafx.beans.Observable arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassSystemMenu.parseText, com.sun.glass.ui.Menu.setTitle
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$insertMenu$1(com.sun.glass.ui.Menu arg0, javafx.collections.ListChangeListener$Change arg1) {
        // Байткод инструкций: 75
        // Вызовы методов: javafx.collections.ListChangeListener$Change.next, javafx.collections.ListChangeListener$Change.getFrom, javafx.collections.ListChangeListener$Change.getTo, javafx.collections.ListChangeListener$Change.getRemoved, java.util.List.size и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$0(javafx.beans.Observable arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.GlassSystemMenu.setMenus
        // Доступ к полям: com.sun.javafx.tk.quantum.GlassSystemMenu.systemMenus
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
