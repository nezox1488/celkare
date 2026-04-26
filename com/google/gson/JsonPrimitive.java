package com.google.gson;

// Декомпилировано с демаппингом из: com/google/gson/JsonPrimitive.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class JsonPrimitive extends com.google.gson.JsonElement {

    // ========== ПОЛЯ ==========
    private static final java.lang.Class[] PRIMITIVE_TYPES;
    private java.lang.Object value;

    // ========== МЕТОДЫ ==========

    public JsonPrimitive(java.lang.Boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.JsonElement.<init>, com.google.gson.JsonPrimitive.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JsonPrimitive(java.lang.Number arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.JsonElement.<init>, com.google.gson.JsonPrimitive.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JsonPrimitive(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.JsonElement.<init>, com.google.gson.JsonPrimitive.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JsonPrimitive(java.lang.Character arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.JsonElement.<init>, com.google.gson.JsonPrimitive.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    JsonPrimitive(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.gson.JsonElement.<init>, com.google.gson.JsonPrimitive.setValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.gson.JsonPrimitive deepCopy() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void setValue(java.lang.Object arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Character.charValue, java.lang.String.valueOf, com.google.gson.JsonPrimitive.isPrimitiveOrString, com.google.gson.internal.$Gson$Preconditions.checkArgument
        // Доступ к полям: com.google.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isBoolean() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.lang.Boolean getAsBooleanWrapper() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getAsBoolean() {
        // Байткод инструкций: 12
        // Вызовы методов: com.google.gson.JsonPrimitive.isBoolean, com.google.gson.JsonPrimitive.getAsBooleanWrapper, java.lang.Boolean.booleanValue, com.google.gson.JsonPrimitive.getAsString, java.lang.Boolean.parseBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNumber() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Number getAsNumber() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.gson.internal.LazilyParsedNumber.<init>
        // Доступ к полям: com.google.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isString() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getAsString() {
        // Байткод инструкций: 20
        // Вызовы методов: com.google.gson.JsonPrimitive.isNumber, com.google.gson.JsonPrimitive.getAsNumber, java.lang.Object.toString, com.google.gson.JsonPrimitive.isBoolean, com.google.gson.JsonPrimitive.getAsBooleanWrapper
        // Доступ к полям: com.google.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getAsDouble() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.JsonPrimitive.isNumber, com.google.gson.JsonPrimitive.getAsNumber, java.lang.Number.doubleValue, com.google.gson.JsonPrimitive.getAsString, java.lang.Double.parseDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.math.BigDecimal getAsBigDecimal() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.toString, java.math.BigDecimal.<init>
        // Доступ к полям: com.google.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.math.BigInteger getAsBigInteger() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.toString, java.math.BigInteger.<init>
        // Доступ к полям: com.google.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getAsFloat() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.JsonPrimitive.isNumber, com.google.gson.JsonPrimitive.getAsNumber, java.lang.Number.floatValue, com.google.gson.JsonPrimitive.getAsString, java.lang.Float.parseFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public long getAsLong() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.JsonPrimitive.isNumber, com.google.gson.JsonPrimitive.getAsNumber, java.lang.Number.longValue, com.google.gson.JsonPrimitive.getAsString, java.lang.Long.parseLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public short getAsShort() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.JsonPrimitive.isNumber, com.google.gson.JsonPrimitive.getAsNumber, java.lang.Number.shortValue, com.google.gson.JsonPrimitive.getAsString, java.lang.Short.parseShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getAsInt() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.JsonPrimitive.isNumber, com.google.gson.JsonPrimitive.getAsNumber, java.lang.Number.intValue, com.google.gson.JsonPrimitive.getAsString, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getAsByte() {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.JsonPrimitive.isNumber, com.google.gson.JsonPrimitive.getAsNumber, java.lang.Number.byteValue, com.google.gson.JsonPrimitive.getAsString, java.lang.Byte.parseByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char getAsCharacter() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.gson.JsonPrimitive.getAsString, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private static boolean isPrimitiveOrString(java.lang.Object arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.isAssignableFrom
        // Доступ к полям: com.google.gson.JsonPrimitive.PRIMITIVE_TYPES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 42
        // Вызовы методов: com.google.gson.JsonPrimitive.isIntegral, com.google.gson.JsonPrimitive.getAsNumber, java.lang.Number.longValue, java.lang.Number.doubleValue, java.lang.Double.doubleToLongBits
        // Доступ к полям: com.google.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: java.lang.Object.getClass, com.google.gson.JsonPrimitive.isIntegral, com.google.gson.JsonPrimitive.getAsNumber, java.lang.Number.longValue, java.lang.Number.doubleValue и другие...
        // Доступ к полям: com.google.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isIntegral(com.google.gson.JsonPrimitive arg0) {
        // Байткод инструкций: 33
        // Доступ к полям: com.google.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    com.google.gson.JsonElement deepCopy() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.gson.JsonPrimitive.deepCopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
