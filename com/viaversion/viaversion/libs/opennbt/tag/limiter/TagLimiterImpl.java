package com.viaversion.viaversion.libs.opennbt.tag.limiter;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/opennbt/tag/limiter/TagLimiterImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TagLimiterImpl implements com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter {

    // ========== ПОЛЯ ==========
    private final int maxBytes;
    private final int maxLevels;
    private int bytes;

    // ========== МЕТОДЫ ==========

    TagLimiterImpl(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiterImpl.maxBytes, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiterImpl.maxLevels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void countBytes(int arg0) {
        // Байткод инструкций: 28
        // Строковые константы: "NBT data larger than expected ...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiterImpl.bytes, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiterImpl.maxBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkLevel(int arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "Nesting level higher than expe...", ")"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiterImpl.maxLevels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int maxBytes() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiterImpl.maxBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int maxLevels() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiterImpl.maxLevels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int bytes() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiterImpl.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
