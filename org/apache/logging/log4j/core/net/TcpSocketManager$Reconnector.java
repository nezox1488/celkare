package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/TcpSocketManager$Reconnector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class TcpSocketManager$Reconnector extends org.apache.logging.log4j.core.util.Log4jThread {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.CountDownLatch latch;
    private boolean shutdown;
    private final java.lang.Object owner;
    final org.apache.logging.log4j.core.net.TcpSocketManager this$0;

    // ========== МЕТОДЫ ==========

    public TcpSocketManager$Reconnector(org.apache.logging.log4j.core.net.TcpSocketManager arg0, org.apache.logging.log4j.core.appender.OutputStreamManager arg1) {
        // Байткод инструкций: 19
        // Строковые константы: "TcpSocketManager-Reconnector"
        // Вызовы методов: org.apache.logging.log4j.core.util.Log4jThread.<init>, java.util.concurrent.CountDownLatch.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.this$0, org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.latch, org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.shutdown, org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void latch() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.concurrent.CountDownLatch.await
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.latch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void shutdown() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.shutdown
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 164
        // Строковые константы: "Connection to ", " reestablished.", "Reconnection interrupted." и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.net.TcpSocketManager.access$000, org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.sleep, org.apache.logging.log4j.core.net.TcpSocketManager.createSocket, java.net.Socket.getOutputStream, org.apache.logging.log4j.core.net.TcpSocketManager.access$100 и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.shutdown, org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.this$0, org.apache.logging.log4j.core.net.TcpSocketManager.inetAddress, org.apache.logging.log4j.core.net.TcpSocketManager.port, org.apache.logging.log4j.core.net.TcpSocketManager$Reconnector.owner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
