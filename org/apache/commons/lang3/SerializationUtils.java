package org.apache.commons.lang3;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/SerializationUtils.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class SerializationUtils {

    // ========== МЕТОДЫ ==========

    public SerializationUtils() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.io.Serializable clone(java.io.Serializable arg0) {
        // Байткод инструкций: 84
        // Строковые константы: "IOException on closing cloned ...", "ClassNotFoundException while r...", "IOException while reading clon..." и еще 1
        // Вызовы методов: org.apache.commons.lang3.SerializationUtils.serialize, java.io.ByteArrayInputStream.<init>, java.lang.Object.getClass, java.lang.Class.getClassLoader, org.apache.commons.lang3.SerializationUtils$ClassLoaderAwareObjectInputStream.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.Serializable roundtrip(java.io.Serializable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.lang3.SerializationUtils.serialize, org.apache.commons.lang3.SerializationUtils.deserialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void serialize(java.io.Serializable arg0, java.io.OutputStream arg1) {
        // Байткод инструкций: 52
        // Строковые константы: "The OutputStream must not be n..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.io.ObjectOutputStream.<init>, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.close, org.apache.commons.lang3.SerializationException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static byte[] serialize(java.io.Serializable arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, org.apache.commons.lang3.SerializationUtils.serialize, java.io.ByteArrayOutputStream.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object deserialize(java.io.InputStream arg0) {
        // Байткод инструкций: 61
        // Строковые константы: "The InputStream must not be nu..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.io.ObjectInputStream.<init>, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.close, org.apache.commons.lang3.SerializationException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.Object deserialize(byte[] arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "The byte[] must not be null"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.io.ByteArrayInputStream.<init>, org.apache.commons.lang3.SerializationUtils.deserialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
