package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2IntOpenHashMap$MapIterator.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class Double2IntOpenHashMap$MapIterator {

    // ========== ПОЛЯ ==========
    int pos;
    int last;
    int field10;
    boolean mustReturnNullKey;
    it.unimi.dsi.fastutil.doubles.DoubleArrayList wrapped;
    final it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap this$0;

    // ========== МЕТОДЫ ==========

    private Double2IntOpenHashMap$MapIterator(it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.pos, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasNext() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.c
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int nextEntry() {
        // Байткод инструкций: 98
        // Числовые константы: -2147483648
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.hasNext, java.util.NoSuchElementException.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrayList.getDouble, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.c, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.mustReturnNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.last
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void shiftKeys(int arg0) {
        // Байткод инструкций: 105
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.doubleToRawLongBits, it.unimi.dsi.fastutil.HashCommon.mix, it.unimi.dsi.fastutil.doubles.DoubleArrayList.<init>, it.unimi.dsi.fastutil.doubles.DoubleArrayList.add и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.key, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.mask, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.wrapped, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove() {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.IllegalStateException.<init>, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.shiftKeys, it.unimi.dsi.fastutil.doubles.DoubleArrayList.getDouble, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.remove и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.last, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.this$0, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.n, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap.containsNullKey, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int skip(int arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.hasNext, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.nextEntry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    Double2IntOpenHashMap$MapIterator(it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap arg0, it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$1 arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2IntOpenHashMap$MapIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
