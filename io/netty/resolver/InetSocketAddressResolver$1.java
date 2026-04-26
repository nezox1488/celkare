package io.netty.resolver;

// Декомпилировано с демаппингом из: io/netty/resolver/InetSocketAddressResolver$1.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class InetSocketAddressResolver$1 implements io.netty.util.concurrent.FutureListener {

    // ========== ПОЛЯ ==========
    final io.netty.util.concurrent.Promise val$promise;
    final java.net.InetSocketAddress val$unresolvedAddress;
    final io.netty.resolver.InetSocketAddressResolver this$0;

    // ========== МЕТОДЫ ==========

    InetSocketAddressResolver$1(io.netty.resolver.InetSocketAddressResolver arg0, io.netty.util.concurrent.Promise arg1, java.net.InetSocketAddress arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.resolver.InetSocketAddressResolver$1.this$0, io.netty.resolver.InetSocketAddressResolver$1.val$promise, io.netty.resolver.InetSocketAddressResolver$1.val$unresolvedAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void operationComplete(io.netty.util.concurrent.Future arg0) throws java.lang.Exception {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.util.concurrent.Future.isSuccess, io.netty.util.concurrent.Future.getNow, java.net.InetSocketAddress.getPort, java.net.InetSocketAddress.<init>, io.netty.util.concurrent.Promise.setSuccess
        // Доступ к полям: io.netty.resolver.InetSocketAddressResolver$1.val$promise, io.netty.resolver.InetSocketAddressResolver$1.val$unresolvedAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
