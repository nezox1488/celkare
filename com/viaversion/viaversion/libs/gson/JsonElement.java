package com.viaversion.viaversion.libs.gson;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/JsonElement.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class JsonElement {

    // ========== МЕТОДЫ ==========

    public JsonElement() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract com.viaversion.viaversion.libs.gson.JsonElement deepCopy();

    public boolean isJsonArray() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isJsonObject() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isJsonPrimitive() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isJsonNull() {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.libs.gson.JsonObject getAsJsonObject() {
        // Байткод инструкций: 19
        // Строковые константы: "Not a JSON Object: "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonElement.isJsonObject, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.JsonArray getAsJsonArray() {
        // Байткод инструкций: 19
        // Строковые константы: "Not a JSON Array: "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonElement.isJsonArray, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.JsonPrimitive getAsJsonPrimitive() {
        // Байткод инструкций: 19
        // Строковые константы: "Not a JSON Primitive: "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonElement.isJsonPrimitive, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.gson.JsonNull getAsJsonNull() {
        // Байткод инструкций: 19
        // Строковые константы: "Not a JSON Null: "
        // Вызовы методов: com.viaversion.viaversion.libs.gson.JsonElement.isJsonNull, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getAsBoolean() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Number getAsNumber() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getAsString() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getAsDouble() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public float getAsFloat() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public long getAsLong() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int getAsInt() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte getAsByte() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public char getAsCharacter() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public java.math.BigDecimal getAsBigDecimal() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.math.BigInteger getAsBigInteger() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public short getAsShort() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.getClass, java.lang.Class.getSimpleName, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.StringWriter.<init>, com.viaversion.viaversion.libs.gson.stream.JsonWriter.<init>, com.viaversion.viaversion.libs.gson.stream.JsonWriter.setLenient, com.viaversion.viaversion.libs.gson.internal.Streams.write, java.io.StringWriter.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
