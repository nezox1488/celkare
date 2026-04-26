package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/LinkedHashTreeMap$AvlBuilder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class LinkedHashTreeMap$AvlBuilder {

    // ========== ПОЛЯ ==========
    private com.google.gson.internal.LinkedHashTreeMap$Node stack;
    private int leavesToSkip;
    private int leavesSkipped;
    private int size;

    // ========== МЕТОДЫ ==========

    LinkedHashTreeMap$AvlBuilder() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reset(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Integer.highestOneBit
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$AvlBuilder.leavesToSkip, com.google.gson.internal.LinkedHashTreeMap$AvlBuilder.size, com.google.gson.internal.LinkedHashTreeMap$AvlBuilder.leavesSkipped, com.google.gson.internal.LinkedHashTreeMap$AvlBuilder.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void add(com.google.gson.internal.LinkedHashTreeMap$Node arg0) {
        // Байткод инструкций: 176
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.right, com.google.gson.internal.LinkedHashTreeMap$Node.parent, com.google.gson.internal.LinkedHashTreeMap$Node.left, com.google.gson.internal.LinkedHashTreeMap$Node.height, com.google.gson.internal.LinkedHashTreeMap$AvlBuilder.leavesToSkip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.gson.internal.LinkedHashTreeMap$Node root() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$AvlBuilder.stack, com.google.gson.internal.LinkedHashTreeMap$Node.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
