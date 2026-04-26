package com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/text/serializer/legacy/LegacyComponentSerializerImpl$Cereal.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class LegacyComponentSerializerImpl$Cereal implements com.viaversion.viaversion.libs.kyori.adventure.text.flattener.FlattenerListener {

    // ========== ПОЛЯ ==========
    private final java.lang.StringBuilder field62;
    private final com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal$StyleState style;
    private com.viaversion.viaversion.libs.kyori.adventure.text.format.TextFormat lastWritten;
    private com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal$StyleState[] styles;
    private int head;
    final com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl this$0;

    // ========== МЕТОДЫ ==========

    private LegacyComponentSerializerImpl$Cereal(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal$StyleState.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.this$0, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.sb, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.style, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.styles, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pushStyle(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: java.util.Arrays.copyOf, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal$StyleState.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal$StyleState.set, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal$StyleState.clear, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal$StyleState.apply и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.head, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.styles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void component(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Строковые константы: "No style has been pushed!"
        // Вызовы методов: java.lang.String.isEmpty, java.lang.IllegalStateException.<init>, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal$StyleState.applyFormat, java.lang.StringBuilder.append
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.head, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.styles, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.sb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void popStyle(com.viaversion.viaversion.libs.kyori.adventure.text.format.Style arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "Tried to pop beyond what was p..."
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void append(com.viaversion.viaversion.libs.kyori.adventure.text.format.TextFormat arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.access$400, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl.access$300
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.lastWritten, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.sb, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.sb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    LegacyComponentSerializerImpl$Cereal(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl arg0, com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal$StyleState access$600(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.style
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.viaversion.viaversion.libs.kyori.adventure.text.format.TextFormat access$700(com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializerImpl$Cereal.lastWritten
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
