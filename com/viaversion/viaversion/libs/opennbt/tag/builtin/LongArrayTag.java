package com.viaversion.viaversion.libs.opennbt.tag.builtin;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/opennbt/tag/builtin/LongArrayTag.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class LongArrayTag extends com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag {

    // ========== ПОЛЯ ==========
    public static final int ID = 12;
    private static final long[] EMPTY_ARRAY;
    private long[] value;

    // ========== МЕТОДЫ ==========

    public LongArrayTag() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.EMPTY_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LongArrayTag(long[] arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long[] getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setValue(long[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getValue(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setValue(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int length() {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void read(java.io.DataInput arg0, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 32
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.countInt, java.io.DataInput.readInt, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.countBytes, java.io.DataInput.readLong
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Вызовы методов: java.io.DataOutput.writeInt, java.io.DataOutput.writeLong
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.getClass, java.util.Arrays.equals
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Arrays.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag clone() {
        // Байткод инструкций: 8
        // Вызовы методов: [J.clone, com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.value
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
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getValue() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
