package com.viaversion.viaversion.libs.opennbt.tag.builtin;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/opennbt/tag/builtin/IntArrayTag.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class IntArrayTag extends com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag {

    // ========== ПОЛЯ ==========
    public static final int ID = 11;
    private static final int[] EMPTY_ARRAY;
    private int[] value;

    // ========== МЕТОДЫ ==========

    public IntArrayTag() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntArrayTag(int[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int[] getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setValue(int[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getValue(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setValue(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int length() {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void read(java.io.DataInput arg0, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.countInt, java.io.DataInput.readInt, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.countBytes
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: java.io.DataOutput.writeInt
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.getClass, java.util.Arrays.equals
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Arrays.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag clone() {
        // Байткод инструкций: 8
        // Вызовы методов: [I.clone, com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.value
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
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getValue() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
