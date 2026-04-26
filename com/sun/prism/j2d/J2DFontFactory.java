package com.sun.prism.j2d;

// Декомпилировано с демаппингом из: com/sun/prism/j2d/J2DFontFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class J2DFontFactory implements com.sun.javafx.font.FontFactory {

    // ========== ПОЛЯ ==========
    com.sun.javafx.font.FontFactory prismFontFactory;
    private static boolean compositeFontMethodsInitialized;
    private static java.lang.reflect.Method getCompositeFontUIResource;

    // ========== МЕТОДЫ ==========

    J2DFontFactory(com.sun.javafx.font.FontFactory arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.prismFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.font.PGFont createFont(java.lang.String arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.font.FontFactory.createFont
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.prismFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.font.PGFont createFont(java.lang.String arg0, boolean arg1, boolean arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.FontFactory.createFont
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.prismFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized com.sun.javafx.font.PGFont deriveFont(com.sun.javafx.font.PGFont arg0, boolean arg1, boolean arg2, float arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.font.FontFactory.deriveFont
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.prismFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getFontFamilyNames() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontFactory.getFontFamilyNames
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.prismFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getFontFullNames() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontFactory.getFontFullNames
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.prismFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getFontFullNames(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.FontFactory.getFontFullNames
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.prismFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isPlatformFont(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.font.FontFactory.isPlatformFont
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.prismFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean hasPermission() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.font.FontFactory.hasPermission
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.prismFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.font.PGFont[] loadEmbeddedFont(java.lang.String arg0, java.io.InputStream arg1, float arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 46
        // Строковые константы: "System Regular"
        // Вызовы методов: com.sun.prism.j2d.J2DFontFactory.hasPermission, com.sun.prism.j2d.J2DFontFactory.createFont, com.sun.javafx.font.FontFactory.loadEmbeddedFont, com.sun.javafx.font.PGFont.getFontResource, com.sun.prism.j2d.J2DFontFactory.registerFont
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.prismFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void registerFont(com.sun.javafx.font.FontResource arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.security.AccessController.doPrivileged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.font.PGFont[] loadEmbeddedFont(java.lang.String arg0, java.lang.String arg1, float arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 48
        // Строковые константы: "System Regular"
        // Вызовы методов: com.sun.prism.j2d.J2DFontFactory.hasPermission, com.sun.prism.j2d.J2DFontFactory.createFont, com.sun.javafx.font.FontFactory.loadEmbeddedFont, com.sun.javafx.font.PGFont.getFontResource, com.sun.prism.j2d.J2DFontFactory$1.<init>
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.prismFontFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.awt.Font getCompositeFont(java.awt.Font arg0) {
        // Байткод инструкций: 52
        // Вызовы методов: com.sun.javafx.PlatformUtil.isMac, java.security.AccessController.doPrivileged, java.lang.reflect.Method.invoke и другие...
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.compositeFontMethodsInitialized, com.sun.prism.j2d.J2DFontFactory.getCompositeFontUIResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Void lambda$getCompositeFont$1() {
        // Байткод инструкций: 42
        // Строковые константы: "sun.font.FontUtilities", "sun.font.FontManager", "getCompositeFontUIResource"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getMethod
        // Доступ к полям: com.sun.prism.j2d.J2DFontFactory.compositeFontMethodsInitialized, com.sun.prism.j2d.J2DFontFactory.getCompositeFontUIResource
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$registerFont$0(com.sun.javafx.font.FontResource arg0) {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.javafx.font.FontResource.getFileName, java.io.File.<init>, java.io.FileInputStream.<init>, java.awt.Font.createFont, com.sun.javafx.font.FontResource.setPeer и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
