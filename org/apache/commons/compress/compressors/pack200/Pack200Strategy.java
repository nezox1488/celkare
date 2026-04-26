package org.apache.commons.compress.compressors.pack200;

// Декомпилировано с демаппингом из: org/apache/commons/compress/compressors/pack200/Pack200Strategy.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract enum Pack200Strategy extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final org.apache.commons.compress.compressors.pack200.Pack200Strategy IN_MEMORY;
    public static final org.apache.commons.compress.compressors.pack200.Pack200Strategy TEMP_FILE;
    private static final org.apache.commons.compress.compressors.pack200.Pack200Strategy[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static org.apache.commons.compress.compressors.pack200.Pack200Strategy[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lorg.apache.commons.compress.compressors.pack200.Pack200Strategy;.clone
        // Доступ к полям: org.apache.commons.compress.compressors.pack200.Pack200Strategy.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.compress.compressors.pack200.Pack200Strategy valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Pack200Strategy(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract org.apache.commons.compress.compressors.pack200.StreamBridge newStreamBridge() throws java.io.IOException;

    Pack200Strategy(java.lang.String arg0, int arg1, org.apache.commons.compress.compressors.pack200.Pack200Strategy$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.compressors.pack200.Pack200Strategy.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
