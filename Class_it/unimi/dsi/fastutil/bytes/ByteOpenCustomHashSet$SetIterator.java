package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/ByteOpenCustomHashSet$SetIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class ByteOpenCustomHashSet$SetIterator implements it.unimi.dsi.fastutil.bytes.ByteIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNull;
    it.unimi.dsi.fastutil.bytes.ByteArrayList wrapped;
    final it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet this$0;

    // ========== МЕТОДЫ ==========

    private ByteOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.pos, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte nextByte() {
        // Байткод инструкций: 73
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteArrayList.getByte и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.c, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.mustReturnNull, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private final void shiftKeys(int arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.ByteArrayList.<init>, it.unimi.dsi.fastutil.bytes.ByteArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.key, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.mask, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.strategy, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.shiftKeys, it.unimi.dsi.fastutil.bytes.ByteArrayList.getByte, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.last, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.this$0, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.n, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.containsNull, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    ByteOpenCustomHashSet$SetIterator(it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet arg0, it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteOpenCustomHashSet$SetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
