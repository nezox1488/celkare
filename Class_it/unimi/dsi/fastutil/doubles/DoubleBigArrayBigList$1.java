package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/DoubleBigArrayBigList$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class DoubleBigArrayBigList$1 implements it.unimi.dsi.fastutil.doubles.DoubleBigListIterator {

    // ========== ПОЛЯ ==========
    long pos;
    long last;
    final long val$index;
    final it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList this$0;

    // ========== МЕТОДЫ ==========

    DoubleBigArrayBigList$1(it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList arg0, long arg1) {
        // Байткод инструкций: 16
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.this$0, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.val$index, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.pos, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 13
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.pos, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.this$0, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 11
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double nextDouble() {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.this$0, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.pos, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double previousDouble() {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.DoubleBigArrays.get
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.this$0, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.a, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.pos, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void add(double arg0) {
        // Байткод инструкций: 15
        // Числовые константы: -1
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.add
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.this$0, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.pos, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(double arg0) {
        // Байткод инструкций: 18
        // Числовые константы: -1
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.set
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.last, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 33
        // Числовые константы: -1, -1
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList.removeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.last, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.this$0, it.unimi.dsi.fastutil.doubles.DoubleBigArrayBigList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
