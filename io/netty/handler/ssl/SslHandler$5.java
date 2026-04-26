package io.netty.handler.ssl;

// Декомпилировано с демаппингом из: io/netty/handler/ssl/SslHandler$5.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class SslHandler$5 implements io.netty.util.concurrent.FutureListener {

    // ========== ПОЛЯ ==========
    final io.netty.util.concurrent.Promise val$newHandshakePromise;
    final io.netty.handler.ssl.SslHandler this$0;

    // ========== МЕТОДЫ ==========

    SslHandler$5(io.netty.handler.ssl.SslHandler arg0, io.netty.util.concurrent.Promise arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.ssl.SslHandler$5.this$0, io.netty.handler.ssl.SslHandler$5.val$newHandshakePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.util.concurrent.Future.isSuccess, io.netty.util.concurrent.Future.getNow, io.netty.util.concurrent.Promise.setSuccess, io.netty.util.concurrent.Future.cause, io.netty.util.concurrent.Promise.setFailure
        // Доступ к полям: io.netty.handler.ssl.SslHandler$5.val$newHandshakePromise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
