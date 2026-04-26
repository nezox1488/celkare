package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/CacheBuilderSpec$IntegerParser.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class CacheBuilderSpec$IntegerParser implements com.google.common.cache.CacheBuilderSpec$ValueParser {

    // ========== МЕТОДЫ ==========

    CacheBuilderSpec$IntegerParser() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void parseInteger(com.google.common.cache.CacheBuilderSpec arg0, int arg1);

    public void parse(com.google.common.cache.CacheBuilderSpec arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 42
        // Строковые константы: "value of key %s omitted", "key %s value set to %s, must b..."
        // Вызовы методов: java.lang.String.isEmpty, com.google.common.base.Preconditions.checkArgument, java.lang.Integer.parseInt, com.google.common.cache.CacheBuilderSpec$IntegerParser.parseInteger, com.google.common.cache.CacheBuilderSpec.access$000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
