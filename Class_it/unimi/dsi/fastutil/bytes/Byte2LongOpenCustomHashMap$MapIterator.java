package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2LongOpenCustomHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Byte2LongOpenCustomHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.bytes.ByteArrayList wrapped;
    final it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Byte2LongOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.pos, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 98
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteArrayList.getByte, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.c, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 104
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.ByteArrayList.<init>, it.unimi.dsi.fastutil.bytes.ByteArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.bytes.ByteArrayList.getByte, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Byte2LongOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap arg0, it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2LongOpenCustomHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
