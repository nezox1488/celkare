package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/GelfLayout$CompressionType.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract enum GelfLayout$CompressionType extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.core.layout.GelfLayout$CompressionType GZIP;
    public static final org.apache.logging.log4j.core.layout.GelfLayout$CompressionType ZLIB;
    public static final org.apache.logging.log4j.core.layout.GelfLayout$CompressionType OFF;
    private static final org.apache.logging.log4j.core.layout.GelfLayout$CompressionType[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.layout.GelfLayout$CompressionType[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.logging.log4j.core.layout.GelfLayout$CompressionType;.clone
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$CompressionType.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.GelfLayout$CompressionType valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private GelfLayout$CompressionType(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.util.zip.DeflaterOutputStream createDeflaterOutputStream(java.io.OutputStream arg0) throws java.io.IOException;

    GelfLayout$CompressionType(java.lang.String arg0, int arg1, org.apache.logging.log4j.core.layout.GelfLayout$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout$CompressionType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
