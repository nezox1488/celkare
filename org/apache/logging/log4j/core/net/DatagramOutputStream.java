package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/DatagramOutputStream.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DatagramOutputStream extends java.io.OutputStream {

    // ========== ПОЛЯ ==========
    protected static final org.apache.logging.log4j.Logger LOGGER;
    private static final int SHIFT_1 = 8;
    private static final int SHIFT_2 = 16;
    private static final int SHIFT_3 = 24;
    private java.net.DatagramSocket datagramSocket;
    private final java.net.InetAddress inetAddress;
    private final int port;
    private byte[] data;
    private final byte[] header;
    private final byte[] footer;

    // ========== МЕТОДЫ ==========

    public DatagramOutputStream(java.lang.String arg0, int arg1, byte[] arg2, byte[] arg3) {
        // Байткод инструкций: 70
        // Строковые константы: "Could not find host ", "Could not instantiate Datagram..."
        // Вызовы методов: java.io.OutputStream.<init>, java.net.InetAddress.getByName, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.DatagramOutputStream.port, org.apache.logging.log4j.core.net.DatagramOutputStream.header, org.apache.logging.log4j.core.net.DatagramOutputStream.footer, org.apache.logging.log4j.core.net.DatagramOutputStream.inetAddress, org.apache.logging.log4j.core.net.DatagramOutputStream.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.net.DatagramOutputStream.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void write(int arg0) throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.logging.log4j.core.net.DatagramOutputStream.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void write(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.net.DatagramOutputStream.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void flush() throws java.io.IOException {
        // Байткод инструкций: 77
        // Вызовы методов: org.apache.logging.log4j.core.net.DatagramOutputStream.copy, java.net.DatagramPacket.<init>, java.net.DatagramSocket.send и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.DatagramOutputStream.data, org.apache.logging.log4j.core.net.DatagramOutputStream.datagramSocket, org.apache.logging.log4j.core.net.DatagramOutputStream.inetAddress, org.apache.logging.log4j.core.net.DatagramOutputStream.footer, org.apache.logging.log4j.core.net.DatagramOutputStream.port
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void close() throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.core.net.DatagramOutputStream.flush, java.net.DatagramSocket.close
        // Доступ к полям: org.apache.logging.log4j.core.net.DatagramOutputStream.datagramSocket, org.apache.logging.log4j.core.net.DatagramOutputStream.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void copy(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.logging.log4j.core.net.DatagramOutputStream.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
