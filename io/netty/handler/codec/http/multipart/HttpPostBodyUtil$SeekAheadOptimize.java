package io.netty.handler.codec.http.multipart;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http/multipart/HttpPostBodyUtil$SeekAheadOptimize.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class HttpPostBodyUtil$SeekAheadOptimize {

    // ========== ПОЛЯ ==========
    byte[] bytes;
    int readerIndex;
    int pos;
    int origPos;
    int limit;
    io.netty.buffer.ByteBuf buffer;

    // ========== МЕТОДЫ ==========

    HttpPostBodyUtil$SeekAheadOptimize(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "buffer hasn't backing byte arr..."
        // Вызовы методов: java.lang.Object.<init>, io.netty.buffer.ByteBuf.hasArray, java.lang.IllegalArgumentException.<init>, io.netty.buffer.ByteBuf.array, io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.buffer, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.bytes, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.readerIndex, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.pos, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.origPos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setReadPosition(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.getReadPosition, io.netty.buffer.ByteBuf.readerIndex
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.pos, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.readerIndex, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int getReadPosition(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.origPos, io.netty.handler.codec.http.multipart.HttpPostBodyUtil$SeekAheadOptimize.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
