package org.apache.logging.log4j.core.net;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/MimeMessageBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MimeMessageBuilder implements org.apache.logging.log4j.core.util.Builder {

    // ========== ПОЛЯ ==========
    private final javax.mail.internet.MimeMessage message;

    // ========== МЕТОДЫ ==========

    public MimeMessageBuilder(javax.mail.Session arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, javax.mail.internet.MimeMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.core.net.MimeMessageBuilder.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.net.MimeMessageBuilder setFrom(java.lang.String arg0) throws javax.mail.MessagingException {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.logging.log4j.core.net.MimeMessageBuilder.parseAddress, javax.mail.internet.MimeMessage.setFrom
        // Доступ к полям: org.apache.logging.log4j.core.net.MimeMessageBuilder.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.net.MimeMessageBuilder setReplyTo(java.lang.String arg0) throws javax.mail.MessagingException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.net.MimeMessageBuilder.parseAddresses, javax.mail.internet.MimeMessage.setReplyTo
        // Доступ к полям: org.apache.logging.log4j.core.net.MimeMessageBuilder.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.net.MimeMessageBuilder setRecipients(javax.mail.Message$RecipientType arg0, java.lang.String arg1) throws javax.mail.MessagingException {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.net.MimeMessageBuilder.parseAddresses, javax.mail.internet.MimeMessage.setRecipients
        // Доступ к полям: org.apache.logging.log4j.core.net.MimeMessageBuilder.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.net.MimeMessageBuilder setSubject(java.lang.String arg0) throws javax.mail.MessagingException {
        // Байткод инструкций: 11
        // Вызовы методов: java.nio.charset.Charset.name, javax.mail.internet.MimeMessage.setSubject
        // Доступ к полям: org.apache.logging.log4j.core.net.MimeMessageBuilder.message, java.nio.charset.StandardCharsets.UTF_8
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.mail.internet.MimeMessage getMimeMessage() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.net.MimeMessageBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javax.mail.internet.MimeMessage build() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.net.MimeMessageBuilder.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javax.mail.internet.InternetAddress parseAddress(java.lang.String arg0) throws javax.mail.internet.AddressException {
        // Байткод инструкций: 11
        // Вызовы методов: javax.mail.internet.InternetAddress.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javax.mail.internet.InternetAddress[] parseAddresses(java.lang.String arg0) throws javax.mail.internet.AddressException {
        // Байткод инструкций: 10
        // Вызовы методов: javax.mail.internet.InternetAddress.parse
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.net.MimeMessageBuilder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
