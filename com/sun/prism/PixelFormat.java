package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/PixelFormat.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final enum PixelFormat extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final com.sun.prism.PixelFormat INT_ARGB_PRE;
    public static final com.sun.prism.PixelFormat BYTE_BGRA_PRE;
    public static final com.sun.prism.PixelFormat BYTE_RGB;
    public static final com.sun.prism.PixelFormat BYTE_GRAY;
    public static final com.sun.prism.PixelFormat BYTE_ALPHA;
    public static final com.sun.prism.PixelFormat MULTI_YCbCr_420;
    public static final com.sun.prism.PixelFormat BYTE_APPLE_422;
    public static final com.sun.prism.PixelFormat FLOAT_XYZW;
    public static final int YCBCR_PLANE_LUMA = 0;
    public static final int YCBCR_PLANE_CHROMARED = 1;
    public static final int YCBCR_PLANE_CHROMABLUE = 2;
    public static final int YCBCR_PLANE_ALPHA = 3;
    private com.sun.prism.PixelFormat$DataType dataType;
    private int elemsPerPixelUnit;
    private boolean rgb;
    private boolean opaque;
    private static final com.sun.prism.PixelFormat[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.sun.prism.PixelFormat[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.sun.prism.PixelFormat;.clone
        // Доступ к полям: com.sun.prism.PixelFormat.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.PixelFormat valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private PixelFormat(java.lang.String arg0, int arg1, com.sun.prism.PixelFormat$DataType arg2, int arg3, boolean arg4, boolean arg5) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.dataType, com.sun.prism.PixelFormat.elemsPerPixelUnit, com.sun.prism.PixelFormat.rgb, com.sun.prism.PixelFormat.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.PixelFormat$DataType getDataType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PixelFormat.dataType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytesPerPixelUnit() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.PixelFormat$DataType.getSizeInBytes
        // Доступ к полям: com.sun.prism.PixelFormat.elemsPerPixelUnit, com.sun.prism.PixelFormat.dataType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getElemsPerPixelUnit() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PixelFormat.elemsPerPixelUnit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isRGB() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PixelFormat.rgb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isOpaque() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.PixelFormat.opaque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static com.sun.prism.PixelFormat[] $values() {
        // Байткод инструкций: 35
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE, com.sun.prism.PixelFormat.BYTE_BGRA_PRE, com.sun.prism.PixelFormat.BYTE_RGB, com.sun.prism.PixelFormat.BYTE_GRAY, com.sun.prism.PixelFormat.BYTE_ALPHA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
