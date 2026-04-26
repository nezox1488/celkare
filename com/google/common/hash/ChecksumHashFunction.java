package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/ChecksumHashFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ChecksumHashFunction extends com.google.common.hash.AbstractStreamingHashFunction implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final com.google.common.base.Supplier checksumSupplier;
    private final int bits;
    private final java.lang.String toString;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    ChecksumHashFunction(com.google.common.base.Supplier arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 31
        // Строковые константы: "bits (%s) must be either 32 or..."
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.base.Preconditions.checkArgument
        // Доступ к полям: com.google.common.hash.ChecksumHashFunction.checksumSupplier, com.google.common.hash.ChecksumHashFunction.bits, com.google.common.hash.ChecksumHashFunction.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int bits() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.ChecksumHashFunction.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.google.common.hash.Hasher newHasher() {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.base.Supplier.get, com.google.common.hash.ChecksumHashFunction$ChecksumHasher.<init>
        // Доступ к полям: com.google.common.hash.ChecksumHashFunction.checksumSupplier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.ChecksumHashFunction.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$100(com.google.common.hash.ChecksumHashFunction arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.hash.ChecksumHashFunction.bits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
