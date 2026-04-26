package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/FontFactory.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface FontFactory {

    // ========== ПОЛЯ ==========
    public static final java.lang.String DEFAULT_FULLNAME = "System Regular";

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.font.PGFont createFont(java.lang.String arg0, float arg1);

    public abstract com.sun.javafx.font.PGFont createFont(java.lang.String arg0, boolean arg1, boolean arg2, float arg3);

    public abstract com.sun.javafx.font.PGFont deriveFont(com.sun.javafx.font.PGFont arg0, boolean arg1, boolean arg2, float arg3);

    public abstract java.lang.String[] getFontFamilyNames();

    public abstract java.lang.String[] getFontFullNames();

    public abstract java.lang.String[] getFontFullNames(java.lang.String arg0);

    public abstract boolean hasPermission();

    public abstract com.sun.javafx.font.PGFont[] loadEmbeddedFont(java.lang.String arg0, java.io.InputStream arg1, float arg2, boolean arg3, boolean arg4);

    public abstract com.sun.javafx.font.PGFont[] loadEmbeddedFont(java.lang.String arg0, java.lang.String arg1, float arg2, boolean arg3, boolean arg4);

    public abstract boolean isPlatformFont(java.lang.String arg0);

}
