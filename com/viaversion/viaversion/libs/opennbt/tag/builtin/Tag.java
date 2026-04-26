package com.viaversion.viaversion.libs.opennbt.tag.builtin;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/opennbt/tag/builtin/Tag.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class Tag implements java.lang.Cloneable {

    // ========== МЕТОДЫ ==========

    public Tag() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.Object getValue();

    public final void read(java.io.DataInput arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.noop, com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void read(java.io.DataInput arg0, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void read(java.io.DataInput arg0, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter arg1, int arg2) throws java.io.IOException;

    public abstract void write(java.io.DataOutput arg0) throws java.io.IOException;

    public abstract int getTagId();

    public abstract com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag clone();

    public java.lang.String toString() {
        // Байткод инструкций: 70
        // Строковые константы: "", "[", ", " и еще 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.getValue, java.lang.Object.toString, java.lang.Object.getClass, java.lang.Class.isArray, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
