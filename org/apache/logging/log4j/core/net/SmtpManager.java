package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/SmtpManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SmtpManager extends org.apache.logging.log4j.core.appender.AbstractManager {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.net.SmtpManager$SMTPManagerFactory FACTORY;
    private final javax.mail.Session session;
    private final org.apache.logging.log4j.core.util.CyclicBuffer buffer;
    private volatile javax.mail.internet.MimeMessage message;
    private final org.apache.logging.log4j.core.net.SmtpManager$FactoryData data;

    // ========== МЕТОДЫ ==========

    private static javax.mail.internet.MimeMessage createMimeMessage(org.apache.logging.log4j.core.net.SmtpManager$FactoryData arg0, javax.mail.Session arg1, org.apache.logging.log4j.core.LogEvent arg2) throws javax.mail.MessagingException {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.logging.log4j.core.net.MimeMessageBuilder.<init>, org.apache.logging.log4j.core.net.SmtpManager$FactoryData.access$600, org.apache.logging.log4j.core.net.MimeMessageBuilder.setFrom, org.apache.logging.log4j.core.net.SmtpManager$FactoryData.access$500, org.apache.logging.log4j.core.net.MimeMessageBuilder.setReplyTo
        // Доступ к полям: javax.mail.Message$RecipientType.TO, javax.mail.Message$RecipientType.CC, javax.mail.Message$RecipientType.BCC
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected SmtpManager(java.lang.String arg0, javax.mail.Session arg1, javax.mail.internet.MimeMessage arg2, org.apache.logging.log4j.core.net.SmtpManager$FactoryData arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractManager.<init>, org.apache.logging.log4j.core.net.SmtpManager$FactoryData.access$700, org.apache.logging.log4j.core.util.CyclicBuffer.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.SmtpManager.session, org.apache.logging.log4j.core.net.SmtpManager.message, org.apache.logging.log4j.core.net.SmtpManager.data, org.apache.logging.log4j.core.net.SmtpManager.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.core.LogEvent.getMessage, org.apache.logging.log4j.core.impl.Log4jLogEvent.makeMessageImmutable, org.apache.logging.log4j.core.impl.MutableLogEvent.createMemento, org.apache.logging.log4j.core.util.CyclicBuffer.add
        // Доступ к полям: org.apache.logging.log4j.core.net.SmtpManager.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.net.SmtpManager getSmtpManager(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6, java.lang.String arg7, java.lang.String arg8, int arg9, java.lang.String arg10, java.lang.String arg11, boolean arg12, java.lang.String arg13, int arg14) {
        // Байткод инструкций: 161
        // Строковые константы: "smtp", "port", ":debug:" и еще 2
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.util.NameUtil.md5 и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.SmtpManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void sendEvents(org.apache.logging.log4j.core.Layout arg0, org.apache.logging.log4j.core.LogEvent arg1) {
        // Байткод инструкций: 62
        // Строковые константы: "Caught exception while sending...", "Error occurred while sending e..."
        // Вызовы методов: org.apache.logging.log4j.core.net.SmtpManager.connect, org.apache.logging.log4j.core.util.CyclicBuffer.removeAll, org.apache.logging.log4j.core.net.SmtpManager.formatContentToBytes, org.apache.logging.log4j.core.Layout.getContentType, org.apache.logging.log4j.core.net.SmtpManager.getEncoding и другие...
        // Доступ к полям: org.apache.logging.log4j.core.net.SmtpManager.message, org.apache.logging.log4j.core.net.SmtpManager.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected byte[] formatContentToBytes(org.apache.logging.log4j.core.LogEvent[] arg0, org.apache.logging.log4j.core.LogEvent arg1, org.apache.logging.log4j.core.Layout arg2) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, org.apache.logging.log4j.core.net.SmtpManager.writeContent, java.io.ByteArrayOutputStream.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeContent(org.apache.logging.log4j.core.LogEvent[] arg0, org.apache.logging.log4j.core.LogEvent arg1, org.apache.logging.log4j.core.Layout arg2, java.io.ByteArrayOutputStream arg3) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.net.SmtpManager.writeHeader, org.apache.logging.log4j.core.net.SmtpManager.writeBuffer, org.apache.logging.log4j.core.net.SmtpManager.writeFooter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeHeader(org.apache.logging.log4j.core.Layout arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.Layout.getHeader, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeBuffer(org.apache.logging.log4j.core.LogEvent[] arg0, org.apache.logging.log4j.core.LogEvent arg1, org.apache.logging.log4j.core.Layout arg2, java.io.OutputStream arg3) throws java.io.IOException {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.logging.log4j.core.Layout.toByteArray, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeFooter(org.apache.logging.log4j.core.Layout arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.Layout.getFooter, java.io.OutputStream.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.String getEncoding(byte[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javax.mail.util.ByteArrayDataSource.<init>, javax.mail.internet.MimeUtility.getEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected byte[] encodeContentToBytes(byte[] arg0, java.lang.String arg1) throws javax.mail.MessagingException, java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, org.apache.logging.log4j.core.net.SmtpManager.encodeContent, java.io.ByteArrayOutputStream.toByteArray
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void encodeContent(byte[] arg0, java.lang.String arg1, java.io.ByteArrayOutputStream arg2) throws javax.mail.MessagingException, java.io.IOException {
        // Байткод инструкций: 62
        // Вызовы методов: javax.mail.internet.MimeUtility.encode, java.io.OutputStream.write, java.io.OutputStream.close, java.lang.Throwable.addSuppressed и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected javax.mail.internet.InternetHeaders getHeaders(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "Content-Type", "; charset=UTF-8", "Content-Transfer-Encoding"
        // Вызовы методов: javax.mail.internet.InternetHeaders.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, javax.mail.internet.InternetHeaders.setHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected javax.mail.internet.MimeMultipart getMimeMultipart(byte[] arg0, javax.mail.internet.InternetHeaders arg1) throws javax.mail.MessagingException {
        // Байткод инструкций: 15
        // Вызовы методов: javax.mail.internet.MimeMultipart.<init>, javax.mail.internet.MimeBodyPart.<init>, javax.mail.internet.MimeMultipart.addBodyPart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void sendMultipartMessage(javax.mail.internet.MimeMessage arg0, javax.mail.internet.MimeMultipart arg1) throws javax.mail.MessagingException {
        // Байткод инструкций: 28
        // Вызовы методов: javax.mail.internet.MimeMessage.setContent, java.util.Date.<init>, javax.mail.internet.MimeMessage.setSentDate, javax.mail.Transport.send
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private synchronized void connect(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "Could not set SmtpAppender mes..."
        // Вызовы методов: org.apache.logging.log4j.core.net.SmtpManager.createMimeMessage, org.apache.logging.log4j.core.net.SmtpManager.logError
        // Доступ к полям: org.apache.logging.log4j.core.net.SmtpManager.message, org.apache.logging.log4j.core.net.SmtpManager.data, org.apache.logging.log4j.core.net.SmtpManager.session
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
