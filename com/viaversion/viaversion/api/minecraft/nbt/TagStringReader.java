package com.viaversion.viaversion.api.minecraft.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/nbt/TagStringReader.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class TagStringReader {

    // ========== ПОЛЯ ==========
    private static final int MAX_DEPTH = 512;
    private static final byte[] EMPTY_BYTE_ARRAY;
    private static final int[] EMPTY_INT_ARRAY;
    private static final long[] EMPTY_LONG_ARRAY;
    private final com.viaversion.viaversion.api.minecraft.nbt.CharBuffer buffer;
    private boolean acceptLegacy;
    private int depth;

    // ========== МЕТОДЫ ==========

    TagStringReader(com.viaversion.viaversion.api.minecraft.nbt.CharBuffer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.acceptLegacy, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag compound() throws com.viaversion.viaversion.api.minecraft.nbt.StringTagParseException {
        // Байткод инструкций: 40
        // Строковые константы: "Unterminated compound tag!"
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.expect, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.<init>, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.takeIf, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.hasMore, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.key
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag list() throws com.viaversion.viaversion.api.minecraft.nbt.StringTagParseException {
        // Байткод инструкций: 72
        // Строковые константы: "Reached end of file without en..."
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.builtin.ListTag.<init>, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.expect, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.peek, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.takeIf, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.hasMore и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.buffer, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.acceptLegacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag array(char arg0) throws com.viaversion.viaversion.api.minecraft.nbt.StringTagParseException {
        // Байткод инструкций: 56
        // Строковые константы: "Type ", " is not a valid element type i..."
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.expect, java.lang.Character.toLowerCase, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.byteArray, com.viaversion.viaversion.libs.opennbt.tag.builtin.ByteArrayTag.<init>, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.intArray и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private byte[] byteArray() throws com.viaversion.viaversion.api.minecraft.nbt.StringTagParseException {
        // Байткод инструкций: 75
        // Строковые константы: "All elements of a byte array m...", "Reached end of document withou..."
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.takeIf, com.viaversion.viaversion.libs.fastutil.ints.IntArrayList.<init>, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.hasMore, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.skipWhitespace, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.takeUntil и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.buffer, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.EMPTY_BYTE_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int[] intArray() throws com.viaversion.viaversion.api.minecraft.nbt.StringTagParseException {
        // Байткод инструкций: 49
        // Строковые константы: "All elements of an int array m...", "Reached end of document withou..."
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.takeIf, java.util.stream.IntStream.builder, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.hasMore, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.tag, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.makeError
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.buffer, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.EMPTY_INT_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private long[] longArray() throws com.viaversion.viaversion.api.minecraft.nbt.StringTagParseException {
        // Байткод инструкций: 54
        // Строковые константы: "All elements of a long array m...", "Reached end of document withou..."
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.takeIf, java.util.stream.LongStream.builder, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.hasMore, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.skipWhitespace, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.takeUntil и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.buffer, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.EMPTY_LONG_ARRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String key() throws com.viaversion.viaversion.api.minecraft.nbt.StringTagParseException {
        // Байткод инструкций: 102
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.skipWhitespace, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.peek, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.take, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.takeUntil, java.lang.CharSequence.toString и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.buffer, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.acceptLegacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag tag() throws com.viaversion.viaversion.api.minecraft.nbt.StringTagParseException {
        // Байткод инструкций: 123
        // Строковые константы: "Exceeded maximum allowed depth..."
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.makeError, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.skipWhitespace, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.peek, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.compound, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.hasMore и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.depth, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.viaversion.viaversion.libs.opennbt.tag.builtin.Tag scalar() {
        // Байткод инструкций: 220
        // Строковые константы: "true", "false"
        // Вызовы методов: java.lang.StringBuilder.<init>, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.hasMore, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.peek, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.advance, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.take и другие...
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean separatorOrCompleteWith(char arg0) throws com.viaversion.viaversion.api.minecraft.nbt.StringTagParseException {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.takeIf, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.expect
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.String unescape(java.lang.String arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.String.substring
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void legacy(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.acceptLegacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
