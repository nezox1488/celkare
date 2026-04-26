package com.viaversion.viaversion.libs.opennbt.tag.builtin;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/opennbt/tag/builtin/StringTag.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class StringTag extends com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag {

    // ========== ПОЛЯ ==========
    public static final int ID = 8;
    private java.lang.String value;

    // ========== МЕТОДЫ ==========

    public StringTag() {
        // Байткод инструкций: 4
        // Строковые константы: ""
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringTag(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setValue(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(java.io.DataInput arg0, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.DataInput.readUTF, java.lang.String.length, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.countBytes
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.DataOutput.writeUTF
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.getClass, java.lang.String.equals
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag clone() {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getTagId() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag clone() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getValue() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.StringTag.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
