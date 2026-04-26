package org.apache.http.entity;

// Декомпилировано с демаппингом из: org/apache/http/entity/SerializableEntity.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class SerializableEntity extends org.apache.http.entity.AbstractHttpEntity {

    // ========== ПОЛЯ ==========
    private byte[] objSer;
    private java.io.Serializable objRef;

    // ========== МЕТОДЫ ==========

    public SerializableEntity(java.io.Serializable arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 18
        // Строковые константы: "Source object"
        // Вызовы методов: org.apache.http.entity.AbstractHttpEntity.<init>, org.apache.http.util.Args.notNull, org.apache.http.entity.SerializableEntity.createBytes
        // Доступ к полям: org.apache.http.entity.SerializableEntity.objRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SerializableEntity(java.io.Serializable arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Source object"
        // Вызовы методов: org.apache.http.entity.AbstractHttpEntity.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.entity.SerializableEntity.objRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void createBytes(java.io.Serializable arg0) throws java.io.IOException {
        // Байткод инструкций: 19
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, java.io.ObjectOutputStream.<init>, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.flush, java.io.ByteArrayOutputStream.toByteArray
        // Доступ к полям: org.apache.http.entity.SerializableEntity.objSer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.InputStream getContent() throws java.io.IOException, java.lang.IllegalStateException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.entity.SerializableEntity.createBytes, java.io.ByteArrayInputStream.<init>
        // Доступ к полям: org.apache.http.entity.SerializableEntity.objSer, org.apache.http.entity.SerializableEntity.objRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public long getContentLength() {
        // Байткод инструкций: 11
        // Числовые константы: -1
        // Доступ к полям: org.apache.http.entity.SerializableEntity.objSer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isRepeatable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isStreaming() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.http.entity.SerializableEntity.objSer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void writeTo(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Строковые константы: "Output stream"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.io.ObjectOutputStream.<init>, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.flush, java.io.OutputStream.write
        // Доступ к полям: org.apache.http.entity.SerializableEntity.objSer, org.apache.http.entity.SerializableEntity.objRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
