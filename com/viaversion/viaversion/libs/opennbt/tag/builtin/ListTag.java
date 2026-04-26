package com.viaversion.viaversion.libs.opennbt.tag.builtin;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/opennbt/tag/builtin/ListTag.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ListTag extends com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag implements java.lang.Iterable {

    // ========== ПОЛЯ ==========
    public static final int ID = 9;
    private final java.util.List value;
    private java.lang.Class type;

    // ========== МЕТОДЫ ==========

    public ListTag() {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ListTag(java.lang.Class arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.<init>, java.util.ArrayList.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.type, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ListTag(java.util.List arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.<init>, java.util.List.size, java.util.ArrayList.<init>, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.setValue
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setValue(java.util.List arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 27
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.List.clear, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.type, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Class getElementType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean add(com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 28
        // Строковые константы: "Tag type cannot differ from Li..."
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.lang.Object.getClass, java.lang.IllegalArgumentException.<init>, java.util.List.add
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.type, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.List.remove
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag get(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.List.get
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.size
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.List.iterator
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void read(java.io.DataInput arg0, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 75
        // Строковые константы: "Unknown tag ID in ListTag: ", "Failed to create tag."
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.checkLevel, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.countBytes, java.io.DataInput.readByte, com.viaversion.viaversion.libs.opennbt.tag.TagRegistry.getClassFor, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(java.io.DataOutput arg0) throws java.io.IOException {
        // Байткод инструкций: 48
        // Строковые константы: "ListTag contains unregistered ..."
        // Вызовы методов: java.io.DataOutput.writeByte, com.viaversion.viaversion.libs.opennbt.tag.TagRegistry.getIdFor, java.io.IOException.<init>, java.util.List.size, java.io.DataOutput.writeInt
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.type, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag clone() {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.ArrayList.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag.clone
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Object.getClass, java.util.Objects.equals, java.util.List.equals
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.type, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.hashCode, java.util.List.hashCode
        // Доступ к полям: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.type, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getTagId() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag clone() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getValue() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
