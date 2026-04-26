package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/LinkedTreeMap$Node.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class LinkedTreeMap$Node implements java.util.Map$Entry {

    // ========== ПОЛЯ ==========
    com.google.gson.internal.LinkedTreeMap$Node parent;
    com.google.gson.internal.LinkedTreeMap$Node left;
    com.google.gson.internal.LinkedTreeMap$Node right;
    com.google.gson.internal.LinkedTreeMap$Node next;
    com.google.gson.internal.LinkedTreeMap$Node prev;
    final java.lang.Object key;
    java.lang.Object value;
    int height;

    // ========== МЕТОДЫ ==========

    LinkedTreeMap$Node() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.key, com.google.gson.internal.LinkedTreeMap$Node.prev, com.google.gson.internal.LinkedTreeMap$Node.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    LinkedTreeMap$Node(com.google.gson.internal.LinkedTreeMap$Node arg0, java.lang.Object arg1, com.google.gson.internal.LinkedTreeMap$Node arg2, com.google.gson.internal.LinkedTreeMap$Node arg3) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.parent, com.google.gson.internal.LinkedTreeMap$Node.key, com.google.gson.internal.LinkedTreeMap$Node.height, com.google.gson.internal.LinkedTreeMap$Node.next, com.google.gson.internal.LinkedTreeMap$Node.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getKey() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object setValue(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.util.Map$Entry.getKey, java.lang.Object.equals, java.util.Map$Entry.getValue
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.key, com.google.gson.internal.LinkedTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.key, com.google.gson.internal.LinkedTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 13
        // Строковые константы: "="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.key, com.google.gson.internal.LinkedTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.internal.LinkedTreeMap$Node first() {
        // Байткод инструкций: 17
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.google.gson.internal.LinkedTreeMap$Node last() {
        // Байткод инструкций: 17
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.right
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
