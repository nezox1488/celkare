package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/MacHashFunction$MacHasher.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class MacHashFunction$MacHasher extends com.google.common.hash.AbstractByteHasher {

    // ========== ПОЛЯ ==========
    private final javax.crypto.Mac mac;
    private boolean done;

    // ========== МЕТОДЫ ==========

    private MacHashFunction$MacHasher(javax.crypto.Mac arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.hash.AbstractByteHasher.<init>
        // Доступ к полям: com.google.common.hash.MacHashFunction$MacHasher.mac
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void update(byte arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.MacHashFunction$MacHasher.checkNotDone, javax.crypto.Mac.update
        // Доступ к полям: com.google.common.hash.MacHashFunction$MacHasher.mac
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void update(byte[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.hash.MacHashFunction$MacHasher.checkNotDone, javax.crypto.Mac.update
        // Доступ к полям: com.google.common.hash.MacHashFunction$MacHasher.mac
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void update(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.hash.MacHashFunction$MacHasher.checkNotDone, javax.crypto.Mac.update
        // Доступ к полям: com.google.common.hash.MacHashFunction$MacHasher.mac
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void checkNotDone() {
        // Байткод инструкций: 11
        // Строковые константы: "Cannot re-use a Hasher after c..."
        // Вызовы методов: com.google.common.base.Preconditions.checkState
        // Доступ к полям: com.google.common.hash.MacHashFunction$MacHasher.done
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.google.common.hash.HashCode hash() {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.common.hash.MacHashFunction$MacHasher.checkNotDone, javax.crypto.Mac.doFinal, com.google.common.hash.HashCode.fromBytesNoCopy
        // Доступ к полям: com.google.common.hash.MacHashFunction$MacHasher.done, com.google.common.hash.MacHashFunction$MacHasher.mac
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    MacHashFunction$MacHasher(javax.crypto.Mac arg0, com.google.common.hash.MacHashFunction$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.hash.MacHashFunction$MacHasher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
