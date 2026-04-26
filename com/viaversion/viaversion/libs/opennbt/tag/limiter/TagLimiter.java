package com.viaversion.viaversion.libs.opennbt.tag.limiter;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/opennbt/tag/limiter/TagLimiter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface TagLimiter {

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter create(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiterImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter noop() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.limiter.NoopTagLimiter.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void countBytes(int arg0);

    public abstract void checkLevel(int arg0);

    public void countByte() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.countBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void countShort() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.countBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void countInt() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.countBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void countFloat() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.countBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void countLong() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.countBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void countDouble() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.countBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int maxBytes();

    public abstract int maxLevels();

    public abstract int bytes();

}
