package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/IntImmutableList$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class IntImmutableList$1 implements com.viaversion.viaversion.libs.fastutil.ints.IntListIterator {

    // ========== ПОЛЯ ==========
    int pos;
    final int val$index;
    final com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList this$0;

    // ========== МЕТОДЫ ==========

    IntImmutableList$1(com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList arg0, int arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.val$index, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.access$000
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.pos, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.hasNext, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.access$000
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousInt() {
        // Байткод инструкций: 20
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.hasPrevious, java.util.NoSuchElementException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.access$000
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.util.function.IntConsumer arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.access$000, java.util.function.IntConsumer.accept
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.pos, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int back(int arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.access$000
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int skip(int arg0) {
        // Байткод инструкций: 45
        // Строковые константы: "Argument must be nonnegative: "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList.access$000
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.this$0, com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEachRemaining(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntImmutableList$1.forEachRemaining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
