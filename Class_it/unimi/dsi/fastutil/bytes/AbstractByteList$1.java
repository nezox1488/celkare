package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/AbstractByteList$1.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class AbstractByteList$1 implements it.unimi.dsi.fastutil.bytes.ByteListIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    final int val$index;
    final it.unimi.dsi.fastutil.bytes.AbstractByteList this$0;

    // ========== МЕТОДЫ ==========

    AbstractByteList$1(it.unimi.dsi.fastutil.bytes.AbstractByteList arg0, int arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.AbstractByteList$1.this$0, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.val$index, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.pos, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 12
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteList.size
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.AbstractByteList$1.pos, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPrevious() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.AbstractByteList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte nextByte() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteList$1.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.AbstractByteList.getByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.AbstractByteList$1.this$0, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.pos, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte previousByte() {
        // Байткод инструкций: 22
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteList$1.hasPrevious, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.AbstractByteList.getByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.AbstractByteList$1.this$0, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.pos, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int nextIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.AbstractByteList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int previousIndex() {
        // Байткод инструкций: 5
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.AbstractByteList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void add(byte arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByteList.add
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.AbstractByteList$1.this$0, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.pos, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void set(byte arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.AbstractByteList.set
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.AbstractByteList$1.last, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.AbstractByteList.removeByte
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.AbstractByteList$1.last, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.this$0, it.unimi.dsi.fastutil.bytes.AbstractByteList$1.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
