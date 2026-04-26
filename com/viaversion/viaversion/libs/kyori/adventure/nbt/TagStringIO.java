package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/TagStringIO.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class TagStringIO {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO INSTANCE;
    private final boolean acceptLegacy;
    private final boolean emitLegacy;
    private final java.lang.String indent;

    // ========== МЕТОДЫ ==========

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO get() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO$Builder builder() {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private TagStringIO(com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO$Builder arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO$Builder.access$000, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO$Builder.access$100, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO$Builder.access$200
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO.acceptLegacy, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO.emitLegacy, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO.indent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag asCompound(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 38
        // Строковые константы: "Document had trailing content ..."
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringReader.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringReader.legacy, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringReader.compound, com.viaversion.viaversion.libs.kyori.adventure.nbt.CharBuffer.skipWhitespace
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO.acceptLegacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String asString(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0) throws java.io.IOException {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.StringBuilder.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.legacy, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.writeTag, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.close
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO.indent, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO.emitLegacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toWriter(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0, java.io.Writer arg1) throws java.io.IOException {
        // Байткод инструкций: 38
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.legacy, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.writeTag, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringWriter.close, java.lang.Throwable.addSuppressed
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO.indent, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO.emitLegacy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    TagStringIO(com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO$Builder arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TagStringIO.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
