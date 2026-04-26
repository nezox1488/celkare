package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/LinkedHashTreeMap$Node.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class LinkedHashTreeMap$Node implements java.util.Map$Entry {

    // ========== ПОЛЯ ==========
    com.google.gson.internal.LinkedHashTreeMap$Node parent;
    com.google.gson.internal.LinkedHashTreeMap$Node left;
    com.google.gson.internal.LinkedHashTreeMap$Node right;
    com.google.gson.internal.LinkedHashTreeMap$Node next;
    com.google.gson.internal.LinkedHashTreeMap$Node prev;
    final java.lang.Object key;
    final int hash;
    java.lang.Object value;
    int height;

    // ========== МЕТОДЫ ==========

    LinkedHashTreeMap$Node() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.key, com.google.gson.internal.LinkedHashTreeMap$Node.hash, com.google.gson.internal.LinkedHashTreeMap$Node.prev, com.google.gson.internal.LinkedHashTreeMap$Node.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LinkedHashTreeMap$Node(com.google.gson.internal.LinkedHashTreeMap$Node arg0, java.lang.Object arg1, int arg2, com.google.gson.internal.LinkedHashTreeMap$Node arg3, com.google.gson.internal.LinkedHashTreeMap$Node arg4) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.parent, com.google.gson.internal.LinkedHashTreeMap$Node.key, com.google.gson.internal.LinkedHashTreeMap$Node.hash, com.google.gson.internal.LinkedHashTreeMap$Node.height, com.google.gson.internal.LinkedHashTreeMap$Node.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getKey() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object setValue(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.Map$Entry.getKey, java.lang.Object.equals, java.util.Map$Entry.getValue
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.key, com.google.gson.internal.LinkedHashTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.key, com.google.gson.internal.LinkedHashTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.key, com.google.gson.internal.LinkedHashTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.internal.LinkedHashTreeMap$Node first() {
        // Байткод инструкций: 17
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.internal.LinkedHashTreeMap$Node last() {
        // Байткод инструкций: 17
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
