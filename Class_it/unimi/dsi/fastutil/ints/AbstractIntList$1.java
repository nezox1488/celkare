package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/AbstractIntList$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class AbstractIntList$1 implements it.unimi.dsi.fastutil.ints.IntListIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    final int val$index;
    final it.unimi.dsi.fastutil.ints.AbstractIntList this$0;

    // ========== МЕТОДЫ ==========

    AbstractIntList$1(it.unimi.dsi.fastutil.ints.AbstractIntList arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.AbstractIntList$1.this$0, it.unimi.dsi.fastutil.ints.AbstractIntList$1.val$index, it.unimi.dsi.fastutil.ints.AbstractIntList$1.pos, it.unimi.dsi.fastutil.ints.AbstractIntList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.size
        // Доступ к полям: it.unimi.dsi.fastutil.ints.AbstractIntList$1.pos, it.unimi.dsi.fastutil.ints.AbstractIntList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.AbstractIntList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextInt() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList$1.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.AbstractIntList.getInt
        // Доступ к полям: it.unimi.dsi.fastutil.ints.AbstractIntList$1.this$0, it.unimi.dsi.fastutil.ints.AbstractIntList$1.pos, it.unimi.dsi.fastutil.ints.AbstractIntList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousInt() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList$1.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.ints.AbstractIntList.getInt
        // Доступ к полям: it.unimi.dsi.fastutil.ints.AbstractIntList$1.this$0, it.unimi.dsi.fastutil.ints.AbstractIntList$1.pos, it.unimi.dsi.fastutil.ints.AbstractIntList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.AbstractIntList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.ints.AbstractIntList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void add(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractIntList.add
        // Доступ к полям: it.unimi.dsi.fastutil.ints.AbstractIntList$1.this$0, it.unimi.dsi.fastutil.ints.AbstractIntList$1.pos, it.unimi.dsi.fastutil.ints.AbstractIntList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.ints.AbstractIntList.set
        // Доступ к полям: it.unimi.dsi.fastutil.ints.AbstractIntList$1.last, it.unimi.dsi.fastutil.ints.AbstractIntList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.ints.AbstractIntList.removeInt
        // Доступ к полям: it.unimi.dsi.fastutil.ints.AbstractIntList$1.last, it.unimi.dsi.fastutil.ints.AbstractIntList$1.this$0, it.unimi.dsi.fastutil.ints.AbstractIntList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
