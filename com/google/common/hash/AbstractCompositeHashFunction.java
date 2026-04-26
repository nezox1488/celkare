package com.google.common.hash;

// Декомпилировано с демаппингом из: com/google/common/hash/AbstractCompositeHashFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractCompositeHashFunction extends com.google.common.hash.AbstractStreamingHashFunction {

    // ========== ПОЛЯ ==========
    final com.google.common.hash.HashFunction[] functions;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    AbstractCompositeHashFunction(com.google.common.hash.HashFunction[] arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.hash.AbstractStreamingHashFunction.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.hash.AbstractCompositeHashFunction.functions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract com.google.common.hash.HashCode makeHash(com.google.common.hash.Hasher[] arg0);

    public com.google.common.hash.Hasher newHasher() {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.hash.HashFunction.newHasher, com.google.common.hash.AbstractCompositeHashFunction$1.<init>
        // Доступ к полям: com.google.common.hash.AbstractCompositeHashFunction.functions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
