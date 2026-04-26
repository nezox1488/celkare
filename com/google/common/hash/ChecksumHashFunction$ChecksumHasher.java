package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/ChecksumHashFunction$ChecksumHasher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class ChecksumHashFunction$ChecksumHasher extends com.google.common.hash.AbstractByteHasher {

    // ========== ПОЛЯ ==========
    private final java.util.zip.Checksum checksum;
    final com.google.common.hash.ChecksumHashFunction this$0;

    // ========== МЕТОДЫ ==========

    private ChecksumHashFunction$ChecksumHasher(com.google.common.hash.ChecksumHashFunction arg0, java.util.zip.Checksum arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.hash.ChecksumHashFunction$ChecksumHasher.this$0, com.google.common.hash.ChecksumHashFunction$ChecksumHasher.checksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void update(byte arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.zip.Checksum.update
        // Доступ к полям: com.google.common.hash.ChecksumHashFunction$ChecksumHasher.checksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void update(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.zip.Checksum.update
        // Доступ к полям: com.google.common.hash.ChecksumHashFunction$ChecksumHasher.checksum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.HashCode hash() {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.zip.Checksum.getValue, com.google.common.hash.ChecksumHashFunction.access$100, com.google.common.hash.HashCode.fromInt, com.google.common.hash.HashCode.fromLong
        // Доступ к полям: com.google.common.hash.ChecksumHashFunction$ChecksumHasher.checksum, com.google.common.hash.ChecksumHashFunction$ChecksumHasher.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ChecksumHashFunction$ChecksumHasher(com.google.common.hash.ChecksumHashFunction arg0, java.util.zip.Checksum arg1, com.google.common.hash.ChecksumHashFunction$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.hash.ChecksumHashFunction$ChecksumHasher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
