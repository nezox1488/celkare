package com.google.common.cache;

// Декомпилировано с демаппингом из: com/google/common/cache/CacheBuilderSpec$DurationParser.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class CacheBuilderSpec$DurationParser implements com.google.common.cache.CacheBuilderSpec$ValueParser {

    // ========== МЕТОДЫ ==========

    CacheBuilderSpec$DurationParser() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void parseDuration(com.google.common.cache.CacheBuilderSpec arg0, long arg1, java.util.concurrent.TimeUnit arg2);

    public void parse(com.google.common.cache.CacheBuilderSpec arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 93
        // Строковые константы: "value of key %s omitted", "key %s invalid format.  was %s...", "key %s value set to %s, must b..."
        // Вызовы методов: java.lang.String.isEmpty, com.google.common.base.Preconditions.checkArgument, java.lang.String.length, java.lang.String.charAt, com.google.common.cache.CacheBuilderSpec.access$000 и другие...
        // Доступ к полям: java.util.concurrent.TimeUnit.DAYS, java.util.concurrent.TimeUnit.HOURS, java.util.concurrent.TimeUnit.MINUTES, java.util.concurrent.TimeUnit.SECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
