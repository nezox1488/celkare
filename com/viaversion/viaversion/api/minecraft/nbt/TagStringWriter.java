package com.viaversion.viaversion.api.minecraft.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/nbt/TagStringWriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TagStringWriter implements java.lang.AutoCloseable {

    // ========== ПОЛЯ ==========
    private final java.lang.Appendable out;
    private int level;
    private boolean needsSeparator;

    // ========== МЕТОДЫ ==========

    public TagStringWriter(java.lang.Appendable arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter writeTag(com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag arg0) throws java.io.IOException {
        // Байткод инструкций: 143
        // Строковые константы: "Unknown tag type: "
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.writeCompound, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.writeList, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.writeByteArray, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.writeIntArray, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.writeLongArray и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter writeCompound(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.beginCompound, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter writeList(com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.beginList, com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.printAndResetSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter writeByteArray(com.viaversion.viaversion.libs.opennbt.tag.builtin.ByteArrayTag arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.beginArray, com.viaversion.viaversion.libs.opennbt.tag.builtin.ByteArrayTag.getValue, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.printAndResetSeparator, java.lang.Byte.toString, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter writeIntArray(com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.beginArray, com.viaversion.viaversion.libs.opennbt.tag.builtin.IntArrayTag.getValue, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.printAndResetSeparator, java.lang.Integer.toString, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter writeLongArray(com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.beginArray, com.viaversion.viaversion.libs.opennbt.tag.builtin.LongArrayTag.getValue, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.printAndResetSeparator, java.lang.Long.toString, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter beginCompound() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.printAndResetSeparator, java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.level, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter endCompound() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.out, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.level, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.needsSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter key(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.printAndResetSeparator, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.writeMaybeQuoted, java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter value(java.lang.String arg0, char arg1) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.writeMaybeQuoted, java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.out, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.needsSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter beginList() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.printAndResetSeparator, java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.level, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter endList() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.out, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.level, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.needsSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter beginArray(char arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.beginList, java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter endArray() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.endList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeMaybeQuoted(java.lang.String arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.viaversion.viaversion.api.minecraft.nbt.Tokens.id, java.lang.Appendable.append, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.escape
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String escape(java.lang.String arg0, char arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.String.charAt, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void printAndResetSeparator() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.needsSeparator, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 19
        // Строковые константы: "Document finished with unbalan..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.io.Writer.flush
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.level, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
