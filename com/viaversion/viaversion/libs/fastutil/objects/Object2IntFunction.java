package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/Object2IntFunction.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface Object2IntFunction implements com.viaversion.viaversion.libs.fastutil.Function, java.util.function.ToIntFunction {

    // ========== МЕТОДЫ ==========

    public int applyAsInt(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int put(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public abstract int getInt(java.lang.Object arg0);

    public int getOrDefault(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.defaultReturnValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int removeInt(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Integer put(java.lang.Object arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.containsKey, java.lang.Integer.intValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.put, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer get(java.lang.Object arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.defaultReturnValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.containsKey, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer getOrDefault(java.lang.Object arg0, java.lang.Integer arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.defaultReturnValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.containsKey, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer remove(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.containsKey, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.removeInt, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void defaultReturnValue(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int defaultReturnValue() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.function.Function andThen(java.util.function.Function arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.Function.andThen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2ByteFunction andThenByte(com.viaversion.viaversion.libs.fastutil.ints.Int2ByteFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.bytes.Byte2IntFunction composeByte(com.viaversion.viaversion.libs.fastutil.bytes.Byte2ObjectFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2ShortFunction andThenShort(com.viaversion.viaversion.libs.fastutil.ints.Int2ShortFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.shorts.Short2IntFunction composeShort(com.viaversion.viaversion.libs.fastutil.shorts.Short2ObjectFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction andThenInt(com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction composeInt(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2LongFunction andThenLong(com.viaversion.viaversion.libs.fastutil.ints.Int2LongFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.longs.Long2IntFunction composeLong(com.viaversion.viaversion.libs.fastutil.longs.Long2ObjectFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2CharFunction andThenChar(com.viaversion.viaversion.libs.fastutil.ints.Int2CharFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.chars.Char2IntFunction composeChar(com.viaversion.viaversion.libs.fastutil.chars.Char2ObjectFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2FloatFunction andThenFloat(com.viaversion.viaversion.libs.fastutil.ints.Int2FloatFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.floats.Float2IntFunction composeFloat(com.viaversion.viaversion.libs.fastutil.floats.Float2ObjectFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2DoubleFunction andThenDouble(com.viaversion.viaversion.libs.fastutil.ints.Int2DoubleFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.doubles.Double2IntFunction composeDouble(com.viaversion.viaversion.libs.fastutil.doubles.Double2ObjectFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectFunction andThenObject(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction composeObject(com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2ReferenceFunction andThenReference(com.viaversion.viaversion.libs.fastutil.ints.Int2ReferenceFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Reference2IntFunction composeReference(com.viaversion.viaversion.libs.fastutil.objects.Reference2ObjectFunction arg0) {
        // Байткод инструкций: 4
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getOrDefault(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int lambda$composeReference$17(com.viaversion.viaversion.libs.fastutil.objects.Reference2ObjectFunction arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Reference2ObjectFunction.get, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.Object lambda$andThenReference$16(com.viaversion.viaversion.libs.fastutil.ints.Int2ReferenceFunction arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.ints.Int2ReferenceFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int lambda$composeObject$15(com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectFunction arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectFunction.get, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private java.lang.Object lambda$andThenObject$14(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int lambda$composeDouble$13(com.viaversion.viaversion.libs.fastutil.doubles.Double2ObjectFunction arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.doubles.Double2ObjectFunction.get, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private double lambda$andThenDouble$12(com.viaversion.viaversion.libs.fastutil.ints.Int2DoubleFunction arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.ints.Int2DoubleFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private int lambda$composeFloat$11(com.viaversion.viaversion.libs.fastutil.floats.Float2ObjectFunction arg0, float arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.floats.Float2ObjectFunction.get, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private float lambda$andThenFloat$10(com.viaversion.viaversion.libs.fastutil.ints.Int2FloatFunction arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.ints.Int2FloatFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    private int lambda$composeChar$9(com.viaversion.viaversion.libs.fastutil.chars.Char2ObjectFunction arg0, char arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.chars.Char2ObjectFunction.get, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private char lambda$andThenChar$8(com.viaversion.viaversion.libs.fastutil.ints.Int2CharFunction arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.ints.Int2CharFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private int lambda$composeLong$7(com.viaversion.viaversion.libs.fastutil.longs.Long2ObjectFunction arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.longs.Long2ObjectFunction.get, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private long lambda$andThenLong$6(com.viaversion.viaversion.libs.fastutil.ints.Int2LongFunction arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.ints.Int2LongFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private int lambda$composeInt$5(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectFunction.get, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int lambda$andThenInt$4(com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int lambda$composeShort$3(com.viaversion.viaversion.libs.fastutil.shorts.Short2ObjectFunction arg0, short arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.shorts.Short2ObjectFunction.get, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private short lambda$andThenShort$2(com.viaversion.viaversion.libs.fastutil.ints.Int2ShortFunction arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.ints.Int2ShortFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int lambda$composeByte$1(com.viaversion.viaversion.libs.fastutil.bytes.Byte2ObjectFunction arg0, byte arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.bytes.Byte2ObjectFunction.get, com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte lambda$andThenByte$0(com.viaversion.viaversion.libs.fastutil.ints.Int2ByteFunction arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntFunction.getInt, com.viaversion.viaversion.libs.fastutil.ints.Int2ByteFunction.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
