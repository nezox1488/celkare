package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/TagStringWriter.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TagStringWriter implements java.lang.AutoCloseable {

    // ========== ПОЛЯ ==========
    private final java.lang.Appendable out;
    private final java.lang.String indent;
    private int level;
    private boolean needsSeparator;
    private boolean legacy;

    // ========== МЕТОДЫ ==========

    TagStringWriter(java.lang.Appendable arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter legacy(boolean arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.legacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter writeTag(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag arg0) throws java.io.IOException {
        // Байткод инструкций: 144
        // Строковые константы: "Unknown tag type: "
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTag.type, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.writeCompound, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.writeList, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.writeByteArray, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.writeIntArray и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.COMPOUND, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LIST, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.BYTE_ARRAY, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.INT_ARRAY, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LONG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter writeCompound(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0) throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.beginCompound, com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter writeList(com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag arg0) throws java.io.IOException {
        // Байткод инструкций: 71
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.beginList, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.prettyPrinting, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.elementType, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.breakListElement, com.viaversion.viaversion.libs.kyori.adventure.nbt.ListBinaryTag.iterator и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.legacy, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter writeByteArray(com.viaversion.viaversion.libs.kyori.adventure.nbt.ByteArrayBinaryTag arg0) throws java.io.IOException {
        // Байткод инструкций: 47
        // Строковые константы: "Legacy Mojangson only supports..."
        // Вызовы методов: java.io.IOException.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.beginArray, java.lang.Character.toUpperCase, com.viaversion.viaversion.libs.kyori.adventure.nbt.ByteArrayBinaryTagImpl.value, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.printAndResetSeparator
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.legacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter writeIntArray(com.viaversion.viaversion.libs.kyori.adventure.nbt.IntArrayBinaryTag arg0) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.beginList, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.beginArray, com.viaversion.viaversion.libs.kyori.adventure.nbt.IntArrayBinaryTagImpl.value, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.printAndResetSeparator, java.lang.Integer.toString
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.legacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter writeLongArray(com.viaversion.viaversion.libs.kyori.adventure.nbt.LongArrayBinaryTag arg0) throws java.io.IOException {
        // Байткод инструкций: 44
        // Строковые константы: "Legacy Mojangson only supports..."
        // Вызовы методов: java.io.IOException.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.beginArray, com.viaversion.viaversion.libs.kyori.adventure.nbt.LongArrayBinaryTagImpl.value, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.printAndResetSeparator, java.lang.Long.toString
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.legacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter beginCompound() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.printAndResetSeparator, java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.level, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter endCompound() throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.newlineIndent, java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.level, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.needsSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter key(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.printAndResetSeparator, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.newlineIndent, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.writeMaybeQuoted, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.appendSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter value(java.lang.String arg0, char arg1) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.writeMaybeQuoted, java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.needsSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter beginList() throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.printAndResetSeparator, java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.level, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter endList(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.newlineIndent, java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.level, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.needsSeparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter beginArray(char arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.beginList, java.lang.Character.toUpperCase, java.lang.Appendable.append, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.prettyPrinting
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter endArray() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.endList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeMaybeQuoted(java.lang.String arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 49
        // Вызовы методов: java.lang.String.length, java.lang.String.charAt, com.viaversion.viaversion.libs.kyori.adventure.nbt.Tokens.id, java.lang.Appendable.append, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.escape
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out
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

    private void printAndResetSeparator(boolean arg0) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Appendable.append, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.prettyPrinting
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.needsSeparator, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean breakListElement(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg0) {
        // Байткод инструкций: 22
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.COMPOUND, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LIST, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.BYTE_ARRAY, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.INT_ARRAY, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.LONG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean prettyPrinting() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.length
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void newlineIndent() throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.prettyPrinting, java.lang.Appendable.append
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out, com.viaversion.viaversion.libs.kyori.adventure.nbt.Tokens.NEWLINE, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.level, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Appendable appendSeparator(char arg0) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Appendable.append, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.prettyPrinting
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 19
        // Строковые константы: "Document finished with unbalan..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, java.io.Writer.flush
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.level, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
