package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteOpenHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ByteOpenHashSet$SetIterator implements it.unimi.dsi.fastutil.bytes.ByteIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.bytes.ByteArrayList wrapped;
    final it.unimi.dsi.fastutil.bytes.ByteOpenHashSet this$0;

    // ========== МЕТОДЫ ==========

    private ByteOpenHashSet$SetIterator(it.unimi.dsi.fastutil.bytes.ByteOpenHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet.n, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.pos, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte nextByte() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteArrayList.getByte и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.c, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet.n, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 90
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.ByteArrayList.<init>, it.unimi.dsi.fastutil.bytes.ByteArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet.key, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet.mask, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.bytes.ByteArrayList.getByte, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.last, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet.n, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ByteOpenHashSet$SetIterator(it.unimi.dsi.fastutil.bytes.ByteOpenHashSet arg0, it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
