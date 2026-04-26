package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/CharBuffer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class CharBuffer {

    // ========== ПОЛЯ ==========
    private final java.lang.CharSequence sequence;
    private int index;

    // ========== МЕТОДЫ ==========

    CharBuffer(java.lang.CharSequence arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.sequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public char peek() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.CharSequence.charAt
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.sequence, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char peek(int arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.CharSequence.charAt
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.sequence, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public char take() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.CharSequence.charAt
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.sequence, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public boolean advance() {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.hasMore
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasMore() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.CharSequence.length
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.index, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.sequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasMore(int arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.CharSequence.length
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.index, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.sequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.CharSequence takeUntil(char arg0) throws com.viaversion.viaversion.libs.kyori.adventure.nbt.StringTagParseException {
        // Байткод инструкций: 68
        // Строковые константы: "No occurrence of ", " was found"
        // Вызовы методов: java.lang.Character.toLowerCase, java.lang.CharSequence.length, java.lang.CharSequence.charAt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.index, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.sequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer expect(char arg0) throws com.viaversion.viaversion.libs.kyori.adventure.nbt.StringTagParseException {
        // Байткод инструкций: 48
        // Строковые константы: "Expected character '", "' but got EOF", "Expected character '" и еще 2
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.skipWhitespace, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.hasMore, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean takeIf(char arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.skipWhitespace, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.hasMore, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.peek, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.advance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer skipWhitespace() {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.hasMore, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.peek, java.lang.Character.isWhitespace, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.advance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.StringTagParseException makeError(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.StringTagParseException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.sequence, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
