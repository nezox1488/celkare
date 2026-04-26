package com.viaversion.viaversion.libs.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/JsonPrimitive.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class JsonPrimitive extends com.viaversion.viaversion.libs.gson.JsonElement {

    // ========== ПОЛЯ ==========
    private final java.lang.Object value;

    // ========== МЕТОДЫ ==========

    public JsonPrimitive(java.lang.Boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonElement.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JsonPrimitive(java.lang.Number arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonElement.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JsonPrimitive(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonElement.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JsonPrimitive(java.lang.Character arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonElement.<init>, java.util.Objects.requireNonNull, java.lang.Character.toString
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.gson.JsonPrimitive deepCopy() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isBoolean() {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean getAsBoolean() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.isBoolean, java.lang.Boolean.booleanValue, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsString, java.lang.Boolean.parseBoolean
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isNumber() {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Number getAsNumber() {
        // Байткод инструкций: 26
        // Строковые константы: "Primitive is neither a number ..."
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LazilyParsedNumber.<init>, java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isString() {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String getAsString() {
        // Байткод инструкций: 40
        // Строковые константы: "Unexpected value type: "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.isNumber, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsNumber, java.lang.Object.toString, com.viaversion.viaversion.libs.gson.JsonPrimitive.isBoolean, java.lang.Boolean.toString
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getAsDouble() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.isNumber, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsNumber, java.lang.Number.doubleValue, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsString, java.lang.Double.parseDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.math.BigDecimal getAsBigDecimal() {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsString, java.math.BigDecimal.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.math.BigInteger getAsBigInteger() {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsString, java.math.BigInteger.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public float getAsFloat() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.isNumber, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsNumber, java.lang.Number.floatValue, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsString, java.lang.Float.parseFloat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public long getAsLong() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.isNumber, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsNumber, java.lang.Number.longValue, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsString, java.lang.Long.parseLong
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public short getAsShort() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.isNumber, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsNumber, java.lang.Number.shortValue, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsString, java.lang.Short.parseShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getAsInt() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.isNumber, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsNumber, java.lang.Number.intValue, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsString, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getAsByte() {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.isNumber, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsNumber, java.lang.Number.byteValue, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsString, java.lang.Byte.parseByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char getAsCharacter() {
        // Байткод инструкций: 16
        // Строковые константы: "String value is empty"
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsString, java.lang.String.isEmpty, java.lang.UnsupportedOperationException.<init>, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int hashCode() {
        // Байткод инструкций: 42
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.isIntegral, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsNumber, java.lang.Number.longValue, java.lang.Number.doubleValue, java.lang.Double.doubleToLongBits
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 94
        // Вызовы методов: java.lang.Object.getClass, com.viaversion.viaversion.libs.gson.JsonPrimitive.isIntegral, com.viaversion.viaversion.libs.gson.JsonPrimitive.getAsNumber, java.lang.Number.longValue, java.lang.Number.doubleValue и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean isIntegral(com.viaversion.viaversion.libs.gson.JsonPrimitive arg0) {
        // Байткод инструкций: 33
        // Доступ к полям: com.viaversion.viaversion.libs.gson.JsonPrimitive.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.gson.JsonElement deepCopy() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonPrimitive.deepCopy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
