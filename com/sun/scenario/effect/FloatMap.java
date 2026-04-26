package com.sun.scenario.effect;

// Декомпилировано с демаппингом из: com/sun/scenario/effect/FloatMap.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class FloatMap {

    // ========== ПОЛЯ ==========
    private final int width;
    private final int height;
    private final java.nio.FloatBuffer buf;
    private boolean cacheValid;
    private java.util.Map cache;

    // ========== МЕТОДЫ ==========

    public FloatMap(int arg0, int arg1) {
        // Байткод инструкций: 37
        // Строковые константы: "Width and height must be in th..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.nio.FloatBuffer.wrap
        // Доступ к полям: com.sun.scenario.effect.FloatMap.width, com.sun.scenario.effect.FloatMap.height, com.sun.scenario.effect.FloatMap.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.FloatMap.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.FloatMap.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float[] getData() {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.FloatBuffer.array
        // Доступ к полям: com.sun.scenario.effect.FloatMap.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.FloatBuffer getBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.effect.FloatMap.buf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getSample(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: java.nio.FloatBuffer.get
        // Доступ к полям: com.sun.scenario.effect.FloatMap.buf, com.sun.scenario.effect.FloatMap.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setSample(int arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 19
        // Вызовы методов: java.nio.FloatBuffer.put
        // Доступ к полям: com.sun.scenario.effect.FloatMap.buf, com.sun.scenario.effect.FloatMap.width, com.sun.scenario.effect.FloatMap.cacheValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSamples(int arg0, int arg1, float arg2) {
        // Байткод инструкций: 21
        // Вызовы методов: java.nio.FloatBuffer.put
        // Доступ к полям: com.sun.scenario.effect.FloatMap.width, com.sun.scenario.effect.FloatMap.buf, com.sun.scenario.effect.FloatMap.cacheValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSamples(int arg0, int arg1, float arg2, float arg3) {
        // Байткод инструкций: 29
        // Вызовы методов: java.nio.FloatBuffer.put
        // Доступ к полям: com.sun.scenario.effect.FloatMap.width, com.sun.scenario.effect.FloatMap.buf, com.sun.scenario.effect.FloatMap.cacheValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSamples(int arg0, int arg1, float arg2, float arg3, float arg4) {
        // Байткод инструкций: 37
        // Вызовы методов: java.nio.FloatBuffer.put
        // Доступ к полям: com.sun.scenario.effect.FloatMap.width, com.sun.scenario.effect.FloatMap.buf, com.sun.scenario.effect.FloatMap.cacheValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSamples(int arg0, int arg1, float arg2, float arg3, float arg4, float arg5) {
        // Байткод инструкций: 45
        // Вызовы методов: java.nio.FloatBuffer.put
        // Доступ к полям: com.sun.scenario.effect.FloatMap.width, com.sun.scenario.effect.FloatMap.buf, com.sun.scenario.effect.FloatMap.cacheValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void put(float[] arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.FloatBuffer.rewind, java.nio.FloatBuffer.put
        // Доступ к полям: com.sun.scenario.effect.FloatMap.buf, com.sun.scenario.effect.FloatMap.cacheValid
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.scenario.effect.LockableResource getAccelData(com.sun.scenario.effect.FilterContext arg0) {
        // Байткод инструкций: 100
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.sun.scenario.effect.FloatMap.cache, com.sun.scenario.effect.FloatMap.cacheValid, com.sun.scenario.effect.FloatMap$Entry.valid, com.sun.scenario.effect.FloatMap$Entry.texture, com.sun.scenario.effect.FloatMap.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
