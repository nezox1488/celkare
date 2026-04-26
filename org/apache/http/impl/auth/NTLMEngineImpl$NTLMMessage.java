package org.apache.http.impl.auth;

// Декомпилировано с демаппингом из: org/apache/http/impl/auth/NTLMEngineImpl$NTLMMessage.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class NTLMEngineImpl$NTLMMessage {

    // ========== ПОЛЯ ==========
    private byte[] messageContents;
    private int currentOutputPosition;

    // ========== МЕТОДЫ ==========

    NTLMEngineImpl$NTLMMessage() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.messageContents, org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.currentOutputPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    NTLMEngineImpl$NTLMMessage(java.lang.String arg0, int arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 83
        // Строковые константы: "ASCII", "NTLM message decoding error - ...", "NTLM message expected - instea..." и еще 2
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.EncodingUtils.getBytes, org.apache.commons.codec.binary.Base64.decodeBase64, org.apache.http.impl.auth.NTLMEngineImpl.access$1000, org.apache.http.impl.auth.NTLMEngineException.<init> и другие...
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.messageContents, org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.currentOutputPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int getPreambleLength() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.access$1000
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getMessageLength() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.currentOutputPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected byte readByte(int arg0) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 18
        // Строковые константы: "NTLM: Message too short"
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineException.<init>
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.messageContents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void readBytes(byte[] arg0, int arg1) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 23
        // Строковые константы: "NTLM: Message too short"
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineException.<init>, java.lang.System.arraycopy
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.messageContents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int readUShort(int arg0) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.access$1100
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.messageContents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int readULong(int arg0) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.access$1200
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.messageContents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected byte[] readSecurityBuffer(int arg0) throws org.apache.http.impl.auth.NTLMEngineException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.access$1300
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.messageContents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void prepareResponse(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl.access$1000, org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.addBytes, org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.addULong
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.messageContents, org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.currentOutputPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addByte(byte arg0) {
        // Байткод инструкций: 13
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.messageContents, org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.currentOutputPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addBytes(byte[] arg0) {
        // Байткод инструкций: 35
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.messageContents, org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.currentOutputPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addUShort(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.addByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void addULong(int arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.addByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.lang.String getResponse() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.System.arraycopy, org.apache.commons.codec.binary.Base64.encodeBase64, org.apache.http.util.EncodingUtils.getAsciiString
        // Доступ к полям: org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.messageContents, org.apache.http.impl.auth.NTLMEngineImpl$NTLMMessage.currentOutputPosition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
