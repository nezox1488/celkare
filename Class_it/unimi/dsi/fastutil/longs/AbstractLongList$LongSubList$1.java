package it.unimi.dsi.fastutil.longs;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/longs/AbstractLongList$LongSubList$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class AbstractLongList$LongSubList$1 implements it.unimi.dsi.fastutil.longs.LongListIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    static final boolean $assertionsDisabled;
    final int val$index;
    final it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList this$0;

    // ========== МЕТОДЫ ==========

    AbstractLongList$LongSubList$1(it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.this$0, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.val$index, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.pos, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList.size
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.pos, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long nextLong() {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongList.getLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.this$0, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList.l, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList.from, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.pos, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long previousLong() {
        // Байткод инструкций: 27
        // Вызовы методов: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.longs.LongList.getLong
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.this$0, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList.l, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList.from, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.pos, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void add(long arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList.add, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList.access$000, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.last, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.this$0, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.pos, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(long arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList.set
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.last, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList.removeLong, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList.access$000, java.lang.AssertionError.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.last, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.this$0, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.pos, it.unimi.dsi.fastutil.longs.AbstractLongList$LongSubList$1.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
