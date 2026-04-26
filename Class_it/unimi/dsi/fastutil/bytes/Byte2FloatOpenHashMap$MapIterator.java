package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2FloatOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Byte2FloatOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.bytes.ByteArrayList wrapped;
    final it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Byte2FloatOpenHashMap$MapIterator(it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 90
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.bytes.ByteArrayList.getByte, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 100
        // Вызовы методов: it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.bytes.ByteArrayList.<init>, it.unimi.dsi.fastutil.bytes.ByteArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap.key, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap.mask, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.bytes.ByteArrayList.getByte, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap.n, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Byte2FloatOpenHashMap$MapIterator(it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap arg0, it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2FloatOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
