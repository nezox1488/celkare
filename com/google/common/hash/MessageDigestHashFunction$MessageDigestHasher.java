package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/MessageDigestHashFunction$MessageDigestHasher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MessageDigestHashFunction$MessageDigestHasher extends com.google.common.hash.AbstractByteHasher {

    // ========== ПОЛЯ ==========
    private final java.security.MessageDigest digest;
    private final int bytes;
    private boolean done;

    // ========== МЕТОДЫ ==========

    private MessageDigestHashFunction$MessageDigestHasher(java.security.MessageDigest arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.<init>
        // Доступ к полям: com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.digest, com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void update(byte arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.checkNotDone, java.security.MessageDigest.update
        // Доступ к полям: com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void update(byte[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.checkNotDone, java.security.MessageDigest.update
        // Доступ к полям: com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void update(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.checkNotDone, java.security.MessageDigest.update
        // Доступ к полям: com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkNotDone() {
        // Байткод инструкций: 11
        // Строковые константы: "Cannot re-use a Hasher after c..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.done
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.HashCode hash() {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.checkNotDone, java.security.MessageDigest.getDigestLength, java.security.MessageDigest.digest, com.google.common.hash.HashCode.fromBytesNoCopy, java.util.Arrays.copyOf
        // Доступ к полям: com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.done, com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.bytes, com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.digest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    MessageDigestHashFunction$MessageDigestHasher(java.security.MessageDigest arg0, int arg1, com.google.common.hash.MessageDigestHashFunction$1 arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.hash.MessageDigestHashFunction$MessageDigestHasher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
