package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/Hashing$ChecksumType.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract enum Hashing$ChecksumType extends java.lang.Enum implements com.google.common.base.Supplier {

    // ========== ПОЛЯ ==========
    public static final com.google.common.hash.Hashing$ChecksumType CRC_32;
    public static final com.google.common.hash.Hashing$ChecksumType ADLER_32;
    private final int bits;
    private static final com.google.common.hash.Hashing$ChecksumType[] $VALUES;

    // ========== МЕТОДЫ ==========

    public static com.google.common.hash.Hashing$ChecksumType[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lcom.google.common.hash.Hashing$ChecksumType;.clone
        // Доступ к полям: com.google.common.hash.Hashing$ChecksumType.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.google.common.hash.Hashing$ChecksumType valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Hashing$ChecksumType(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: com.google.common.hash.Hashing$ChecksumType.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.util.zip.Checksum get();

    public java.lang.Object get() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.hash.Hashing$ChecksumType.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(com.google.common.hash.Hashing$ChecksumType arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.Hashing$ChecksumType.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Hashing$ChecksumType(java.lang.String arg0, int arg1, int arg2, com.google.common.hash.Hashing$1 arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.Hashing$ChecksumType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
