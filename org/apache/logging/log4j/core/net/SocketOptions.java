package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/SocketOptions.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SocketOptions implements org.apache.logging.log4j.core.util.Builder, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private java.lang.Boolean keepAlive;
    private java.lang.Boolean oobInline;
    private org.apache.logging.log4j.core.net.SocketPerformancePreferences performancePreferences;
    private java.lang.Integer receiveBufferSize;
    private java.lang.Boolean reuseAddress;
    private org.apache.logging.log4j.core.net.Rfc1349TrafficClass rfc1349TrafficClass;
    private java.lang.Integer sendBufferSize;
    private java.lang.Integer soLinger;
    private java.lang.Integer soTimeout;
    private java.lang.Boolean tcpNoDelay;
    private java.lang.Integer trafficClass;

    // ========== МЕТОДЫ ==========

    public SocketOptions() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.net.SocketOptions newBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.net.SocketOptions.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void apply(java.net.Socket arg0) throws java.net.SocketException {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.Boolean.booleanValue, java.net.Socket.setKeepAlive, java.net.Socket.setOOBInline, java.net.Socket.setReuseAddress, org.apache.logging.log4j.core.net.SocketPerformancePreferences.apply и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.keepAlive, org.apache.logging.log4j.core.net.SocketOptions.oobInline, org.apache.logging.log4j.core.net.SocketOptions.reuseAddress, org.apache.logging.log4j.core.net.SocketOptions.performancePreferences, org.apache.logging.log4j.core.net.SocketOptions.receiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.net.SocketOptions build() {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.clone, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer getActualTrafficClass() {
        // Байткод инструкций: 30
        // Строковые константы: "You MUST not set both customTr..."
        // Вызовы методов: java.lang.IllegalStateException.<init>, org.apache.logging.log4j.core.net.Rfc1349TrafficClass.value, java.lang.Integer.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.trafficClass, org.apache.logging.log4j.core.net.SocketOptions.rfc1349TrafficClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.net.SocketPerformancePreferences getPerformancePreferences() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.performancePreferences
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer getReceiveBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.receiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.net.Rfc1349TrafficClass getRfc1349TrafficClass() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.rfc1349TrafficClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer getSendBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.sendBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer getSoLinger() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.soLinger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer getSoTimeout() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.soTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Integer getTrafficClass() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.trafficClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean isKeepAlive() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.keepAlive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean isOobInline() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.oobInline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean isReuseAddress() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.reuseAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Boolean isTcpNoDelay() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.tcpNoDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setKeepAlive(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Boolean.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.keepAlive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setOobInline(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Boolean.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.oobInline
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPerformancePreferences(org.apache.logging.log4j.core.net.SocketPerformancePreferences arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.performancePreferences
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setReceiveBufferSize(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.receiveBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setReuseAddress(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Boolean.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.reuseAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRfc1349TrafficClass(org.apache.logging.log4j.core.net.Rfc1349TrafficClass arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.rfc1349TrafficClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSendBufferSize(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.sendBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSoLinger(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.soLinger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSoTimeout(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.soTimeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTcpNoDelay(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Boolean.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.tcpNoDelay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTrafficClass(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Integer.valueOf
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.trafficClass
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 62
        // Строковые константы: "SocketOptions [keepAlive=", ", oobInline=", ", performancePreferences=" и еще 9
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.SocketOptions.keepAlive, org.apache.logging.log4j.core.net.SocketOptions.oobInline, org.apache.logging.log4j.core.net.SocketOptions.performancePreferences, org.apache.logging.log4j.core.net.SocketOptions.receiveBufferSize, org.apache.logging.log4j.core.net.SocketOptions.reuseAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.net.SocketOptions.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
