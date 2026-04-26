package it.unimi.dsi.fastutil.booleans;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/booleans/AbstractBooleanBigList$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class AbstractBooleanBigList$1 implements it.unimi.dsi.fastutil.booleans.BooleanBigListIterator {

    // ========== ПОЛЯ ==========
    long pos;
    long last;
    final long val$index;
    final it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList this$0;

    // ========== МЕТОДЫ ==========

    AbstractBooleanBigList$1(it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList arg0, long arg1) {
        // Байткод инструкций: 16
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.this$0, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.val$index, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.pos, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 13
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList.size64
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.pos, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean nextBoolean() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList.getBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.this$0, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.pos, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean previousBoolean() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList.getBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.this$0, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.pos, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void add(boolean arg0) {
        // Байткод инструкций: 15
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList.add
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.this$0, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.pos, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(boolean arg0) {
        // Байткод инструкций: 18
        // Числовые константы: -1
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList.set
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.last, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 33
        // Числовые константы: -1, -1
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList.removeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.last, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.this$0, it.unimi.dsi.fastutil.booleans.AbstractBooleanBigList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
