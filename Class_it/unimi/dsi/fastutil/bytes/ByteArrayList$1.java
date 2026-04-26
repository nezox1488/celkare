package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteArrayList$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ByteArrayList$1 implements it.unimi.dsi.fastutil.bytes.ByteListIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    final int val$index;
    final it.unimi.dsi.fastutil.bytes.ByteArrayList this$0;

    // ========== МЕТОДЫ ==========

    ByteArrayList$1(it.unimi.dsi.fastutil.bytes.ByteArrayList arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayList$1.this$0, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.val$index, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.pos, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 12
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayList$1.pos, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.this$0, it.unimi.dsi.fastutil.bytes.ByteArrayList.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte nextByte() {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayList$1.hasNext, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayList$1.this$0, it.unimi.dsi.fastutil.bytes.ByteArrayList.a, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.pos, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte previousByte() {
        // Байткод инструкций: 23
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayList$1.hasPrevious, java.util.NoSuchElementException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayList$1.this$0, it.unimi.dsi.fastutil.bytes.ByteArrayList.a, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.pos, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void add(byte arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteArrayList.add
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayList$1.this$0, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.pos, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(byte arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.ByteArrayList.set
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayList$1.last, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.ByteArrayList.removeByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrayList$1.last, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.this$0, it.unimi.dsi.fastutil.bytes.ByteArrayList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
