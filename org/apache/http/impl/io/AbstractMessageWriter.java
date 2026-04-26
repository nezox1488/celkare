package org.apache.http.impl.io;

// Декомпилировано с демаппингом из: org/apache/http/impl/io/AbstractMessageWriter.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public abstract class AbstractMessageWriter implements org.apache.http.io.HttpMessageWriter {

    // ========== ПОЛЯ ==========
    protected final org.apache.http.io.SessionOutputBuffer sessionBuffer;
    protected final org.apache.http.util.CharArrayBuffer lineBuf;
    protected final org.apache.http.message.LineFormatter lineFormatter;

    // ========== МЕТОДЫ ==========

    public AbstractMessageWriter(org.apache.http.io.SessionOutputBuffer arg0, org.apache.http.message.LineFormatter arg1, org.apache.http.params.HttpParams arg2) {
        // Байткод инструкций: 25
        // Строковые константы: "Session input buffer"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.CharArrayBuffer.<init>
        // Доступ к полям: org.apache.http.impl.io.AbstractMessageWriter.sessionBuffer, org.apache.http.impl.io.AbstractMessageWriter.lineBuf, org.apache.http.message.BasicLineFormatter.INSTANCE, org.apache.http.impl.io.AbstractMessageWriter.lineFormatter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AbstractMessageWriter(org.apache.http.io.SessionOutputBuffer arg0, org.apache.http.message.LineFormatter arg1) {
        // Байткод инструкций: 24
        // Строковые константы: "Session input buffer"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.CharArrayBuffer.<init>
        // Доступ к полям: org.apache.http.impl.io.AbstractMessageWriter.sessionBuffer, org.apache.http.message.BasicLineFormatter.INSTANCE, org.apache.http.impl.io.AbstractMessageWriter.lineFormatter, org.apache.http.impl.io.AbstractMessageWriter.lineBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract void writeHeadLine(org.apache.http.HttpMessage arg0) throws java.io.IOException;

    public void write(org.apache.http.HttpMessage arg0) throws java.io.IOException, org.apache.http.HttpException {
        // Байткод инструкций: 37
        // Строковые константы: "HTTP message"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.impl.io.AbstractMessageWriter.writeHeadLine, org.apache.http.HttpMessage.headerIterator, org.apache.http.HeaderIterator.hasNext, org.apache.http.HeaderIterator.nextHeader
        // Доступ к полям: org.apache.http.impl.io.AbstractMessageWriter.sessionBuffer, org.apache.http.impl.io.AbstractMessageWriter.lineFormatter, org.apache.http.impl.io.AbstractMessageWriter.lineBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
