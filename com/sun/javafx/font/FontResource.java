package com.sun.javafx.font;

// Декомпилировано с демаппингом из: com/sun/javafx/font/FontResource.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface FontResource {

    // ========== ПОЛЯ ==========
    public static final int AA_GREYSCALE = 0;
    public static final int AA_LCD = 1;
    public static final int KERN = 1;
    public static final int CLIG = 2;
    public static final int DLIG = 4;
    public static final int HLIG = 8;
    public static final int LIGA = 16;
    public static final int RLIG = 32;
    public static final int LIGATURES = 62;
    public static final int SMCP = 64;
    public static final int FRAC = 128;
    public static final int AFRC = 256;
    public static final int ZERO = 512;
    public static final int SWSH = 1024;
    public static final int CSWH = 2048;
    public static final int SALT = 4096;
    public static final int NALT = 8192;
    public static final int RUBY = 16384;
    public static final int SS01 = 32768;
    public static final int SS02 = 65536;
    public static final int SS03 = 131072;
    public static final int SS04 = 262144;
    public static final int SS05 = 524288;
    public static final int SS06 = 1048576;
    public static final int SS07 = 2097152;

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String getFullName();

    public abstract java.lang.String getPSName();

    public abstract java.lang.String getFamilyName();

    public abstract java.lang.String getFileName();

    public abstract java.lang.String getStyleName();

    public abstract java.lang.String getLocaleFullName();

    public abstract java.lang.String getLocaleFamilyName();

    public abstract java.lang.String getLocaleStyleName();

    public abstract int getFeatures();

    public abstract boolean isBold();

    public abstract boolean isItalic();

    public abstract float getAdvance(int arg0, float arg1);

    public abstract float[] getGlyphBoundingBox(int arg0, float arg1, float[] arg2);

    public abstract int getDefaultAAMode();

    public abstract com.sun.javafx.font.CharToGlyphMapper getGlyphMapper();

    public abstract java.util.Map getStrikeMap();

    public abstract com.sun.javafx.font.FontStrike getStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1);

    public abstract com.sun.javafx.font.FontStrike getStrike(float arg0, com.sun.javafx.geom.transform.BaseTransform arg1, int arg2);

    public abstract java.lang.Object getPeer();

    public abstract void setPeer(java.lang.Object arg0);

    public abstract boolean isEmbeddedFont();

}
