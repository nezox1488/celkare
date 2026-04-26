package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/AbstractLongList$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class AbstractLongList$1 implements it.unimi.dsi.fastutil.longs.LongListIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    final int val$index;
    final it.unimi.dsi.fastutil.longs.AbstractLongList this$0;

    // ========== МЕТОДЫ ==========

    AbstractLongList$1(it.unimi.dsi.fastutil.longs.AbstractLongList arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$1.this$0, it.unimi.dsi.fastutil.longs.AbstractLongList$1.val$index, it.unimi.dsi.fastutil.longs.AbstractLongList$1.pos, it.unimi.dsi.fastutil.longs.AbstractLongList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongList.size
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$1.pos, it.unimi.dsi.fastutil.longs.AbstractLongList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long nextLong() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongList$1.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.AbstractLongList.getLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$1.this$0, it.unimi.dsi.fastutil.longs.AbstractLongList$1.pos, it.unimi.dsi.fastutil.longs.AbstractLongList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long previousLong() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongList$1.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.AbstractLongList.getLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$1.this$0, it.unimi.dsi.fastutil.longs.AbstractLongList$1.pos, it.unimi.dsi.fastutil.longs.AbstractLongList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void add(long arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongList.add
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$1.this$0, it.unimi.dsi.fastutil.longs.AbstractLongList$1.pos, it.unimi.dsi.fastutil.longs.AbstractLongList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(long arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.AbstractLongList.set
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$1.last, it.unimi.dsi.fastutil.longs.AbstractLongList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.AbstractLongList.removeLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$1.last, it.unimi.dsi.fastutil.longs.AbstractLongList$1.this$0, it.unimi.dsi.fastutil.longs.AbstractLongList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
