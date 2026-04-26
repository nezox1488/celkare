package org.apache.http.impl.conn;

// Декомпилировано с демаппингом из: org/apache/http/impl/conn/Wire.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Wire {

    // ========== ПОЛЯ ==========
    private final org.apache.commons.logging.Log log;
    private final java.lang.String field4;

    // ========== МЕТОДЫ ==========

    public Wire(org.apache.commons.logging.Log arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.conn.Wire.log, org.apache.http.impl.conn.Wire.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Wire(org.apache.commons.logging.Log arg0) {
        // Байткод инструкций: 5
        // Строковые константы: ""
        // Вызовы методов: org.apache.http.impl.conn.Wire.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void wire(java.lang.String arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 120
        // Строковые константы: "[\r]", "[\n]"", """ и еще 4
        // Вызовы методов: java.lang.StringBuilder.<init>, java.io.InputStream.read, java.lang.StringBuilder.append, java.lang.StringBuilder.insert, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.http.impl.conn.Wire.log, org.apache.http.impl.conn.Wire.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean enabled() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.commons.logging.Log.isDebugEnabled
        // Доступ к полям: org.apache.http.impl.conn.Wire.log
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void output(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Строковые константы: "Output", ">> "
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.Wire.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void input(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Строковые константы: "Input", "<< "
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.conn.Wire.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void output(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 14
        // Строковые константы: "Output", ">> "
        // Вызовы методов: org.apache.http.util.Args.notNull, java.io.ByteArrayInputStream.<init>, org.apache.http.impl.conn.Wire.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void input(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 14
        // Строковые константы: "Input", "<< "
        // Вызовы методов: org.apache.http.util.Args.notNull, java.io.ByteArrayInputStream.<init>, org.apache.http.impl.conn.Wire.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void output(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Строковые константы: "Output", ">> "
        // Вызовы методов: org.apache.http.util.Args.notNull, java.io.ByteArrayInputStream.<init>, org.apache.http.impl.conn.Wire.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void input(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Строковые константы: "Input", "<< "
        // Вызовы методов: org.apache.http.util.Args.notNull, java.io.ByteArrayInputStream.<init>, org.apache.http.impl.conn.Wire.wire
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void output(int arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.conn.Wire.output
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void input(int arg0) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.http.impl.conn.Wire.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void output(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Строковые константы: "Output"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.getBytes, org.apache.http.impl.conn.Wire.output
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void input(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 9
        // Строковые константы: "Input"
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.getBytes, org.apache.http.impl.conn.Wire.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
