package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/PlatformFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class PlatformFactory {

    // ========== ПОЛЯ ==========
    private static com.sun.glass.ui.PlatformFactory instance;

    // ========== МЕТОДЫ ==========

    public PlatformFactory() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static synchronized com.sun.glass.ui.PlatformFactory getPlatformFactory() {
        // Байткод инструкций: 35
        // Строковые константы: "Failed to load Glass factory c..."
        // Вызовы методов: com.sun.glass.ui.Platform.determinePlatform, java.lang.String.toLowerCase, java.lang.Class.forName, java.lang.Class.getDeclaredConstructor, java.lang.reflect.Constructor.newInstance
        // Доступ к полям: com.sun.glass.ui.PlatformFactory.instance, java.util.Locale.ROOT, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.glass.ui.Application createApplication();

    public abstract com.sun.glass.ui.delegate.MenuBarDelegate createMenuBarDelegate(com.sun.glass.ui.MenuBar arg0);

    public abstract com.sun.glass.ui.delegate.MenuDelegate createMenuDelegate(com.sun.glass.ui.Menu arg0);

    public abstract com.sun.glass.ui.delegate.MenuItemDelegate createMenuItemDelegate(com.sun.glass.ui.MenuItem arg0);

    public abstract com.sun.glass.ui.delegate.ClipboardDelegate createClipboardDelegate();

}
