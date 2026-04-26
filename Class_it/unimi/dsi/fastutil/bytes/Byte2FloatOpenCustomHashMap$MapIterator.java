package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2FloatOpenCustomHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Byte2FloatOpenCustomHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.bytes.ByteArrayList wrapped;
    final it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Byte2FloatOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.pos, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 98
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteArrayList.getByte, it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.c, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 104
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.ByteHash$Strategy.hashCode, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.ByteArrayList.<init>, it.unimi.dsi.fastutil.bytes.ByteArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap.strategy, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.wrapped
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.bytes.ByteArrayList.getByte, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.last, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Byte2FloatOpenCustomHashMap$MapIterator(it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap arg0, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenCustomHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
