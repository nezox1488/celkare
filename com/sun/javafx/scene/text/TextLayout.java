package com.sun.javafx.scene.text;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/text/TextLayout.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface TextLayout {

    // ========== ПОЛЯ ==========
    public static final int FLAGS_LINES_VALID = 1;
    public static final int FLAGS_ANALYSIS_VALID = 2;
    public static final int FLAGS_HAS_TABS = 4;
    public static final int FLAGS_HAS_BIDI = 8;
    public static final int FLAGS_HAS_COMPLEX = 16;
    public static final int FLAGS_HAS_EMBEDDED = 32;
    public static final int FLAGS_HAS_CJK = 64;
    public static final int FLAGS_WRAPPED = 128;
    public static final int FLAGS_RTL_BASE = 256;
    public static final int FLAGS_CACHED_UNDERLINE = 512;
    public static final int FLAGS_CACHED_STRIKETHROUGH = 1024;
    public static final int FLAGS_LAST = 2048;
    public static final int ANALYSIS_MASK = 2047;
    public static final int ALIGN_LEFT = 262144;
    public static final int ALIGN_CENTER = 524288;
    public static final int ALIGN_RIGHT = 1048576;
    public static final int ALIGN_JUSTIFY = 2097152;
    public static final int ALIGN_MASK = 3932160;
    public static final int DIRECTION_LTR = 1024;
    public static final int DIRECTION_RTL = 2048;
    public static final int DIRECTION_DEFAULT_LTR = 4096;
    public static final int DIRECTION_DEFAULT_RTL = 8192;
    public static final int DIRECTION_MASK = 15360;
    public static final int BOUNDS_CENTER = 16384;
    public static final int BOUNDS_MASK = 16384;
    public static final int TYPE_TEXT = 1;
    public static final int TYPE_UNDERLINE = 2;
    public static final int TYPE_STRIKETHROUGH = 4;
    public static final int TYPE_BASELINE = 8;
    public static final int TYPE_TOP = 16;
    public static final int TYPE_BEARINGS = 32;
    public static final int DEFAULT_TAB_SIZE = 8;

    // ========== МЕТОДЫ ==========

    public abstract boolean setContent(com.sun.javafx.scene.text.TextSpan[] arg0);

    public abstract boolean setContent(java.lang.String arg0, java.lang.Object arg1);

    public abstract boolean setAlignment(int arg0);

    public abstract boolean setWrapWidth(float arg0);

    public abstract boolean setLineSpacing(float arg0);

    public abstract boolean setDirection(int arg0);

    public abstract boolean setBoundsType(int arg0);

    public abstract com.sun.javafx.geom.BaseBounds getBounds();

    public abstract com.sun.javafx.geom.BaseBounds getBounds(com.sun.javafx.scene.text.TextSpan arg0, com.sun.javafx.geom.BaseBounds arg1);

    public abstract com.sun.javafx.geom.BaseBounds getVisualBounds(int arg0);

    public abstract com.sun.javafx.scene.text.TextLine[] getLines();

    public abstract com.sun.javafx.scene.text.GlyphList[] getRuns();

    public abstract com.sun.javafx.geom.Shape getShape(int arg0, com.sun.javafx.scene.text.TextSpan arg1);

    public abstract boolean setTabSize(int arg0);

    public abstract com.sun.javafx.scene.text.TextLayout$Hit getHitInfo(float arg0, float arg1);

    public abstract javafx.scene.shape.PathElement[] getCaretShape(int arg0, boolean arg1, float arg2, float arg3);

    public abstract javafx.scene.shape.PathElement[] getRange(int arg0, int arg1, int arg2, float arg3, float arg4);

}
