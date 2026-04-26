package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/FileManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class FileManager extends org.apache.logging.log4j.core.appender.OutputStreamManager {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.core.appender.FileManager$FileManagerFactory FACTORY;
    private final boolean isAppend;
    private final boolean createOnDemand;
    private final boolean isLocking;
    private final java.lang.String advertiseURI;
    private final int bufferSize;

    // ========== МЕТОДЫ ==========

    protected FileManager(java.lang.String arg0, java.io.OutputStream arg1, boolean arg2, boolean arg3, java.lang.String arg4, org.apache.logging.log4j.core.Layout arg5, int arg6, boolean arg7) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.ByteBuffer.wrap, org.apache.logging.log4j.core.appender.FileManager.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected FileManager(java.lang.String arg0, java.io.OutputStream arg1, boolean arg2, boolean arg3, java.lang.String arg4, org.apache.logging.log4j.core.Layout arg5, boolean arg6, java.nio.ByteBuffer arg7) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.<init>, java.nio.ByteBuffer.capacity
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileManager.isAppend, org.apache.logging.log4j.core.appender.FileManager.createOnDemand, org.apache.logging.log4j.core.appender.FileManager.isLocking, org.apache.logging.log4j.core.appender.FileManager.advertiseURI, org.apache.logging.log4j.core.appender.FileManager.bufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected FileManager(org.apache.logging.log4j.core.LoggerContext arg0, java.lang.String arg1, java.io.OutputStream arg2, boolean arg3, boolean arg4, boolean arg5, java.lang.String arg6, org.apache.logging.log4j.core.Layout arg7, boolean arg8, java.nio.ByteBuffer arg9) {
        // Байткод инструкций: 26
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.<init>, java.nio.ByteBuffer.capacity
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileManager.isAppend, org.apache.logging.log4j.core.appender.FileManager.createOnDemand, org.apache.logging.log4j.core.appender.FileManager.isLocking, org.apache.logging.log4j.core.appender.FileManager.advertiseURI, org.apache.logging.log4j.core.appender.FileManager.bufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.FileManager getFileManager(java.lang.String arg0, boolean arg1, boolean arg2, boolean arg3, boolean arg4, java.lang.String arg5, org.apache.logging.log4j.core.Layout arg6, int arg7, org.apache.logging.log4j.core.config.Configuration arg8) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileManager$FactoryData.<init>, org.apache.logging.log4j.core.appender.FileManager.getManager
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileManager.FACTORY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.io.OutputStream createOutputStream() throws java.io.FileNotFoundException {
        // Байткод инструкций: 17
        // Строковые константы: "Now writing to {} at {}"
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileManager.getFileName, java.util.Date.<init>, org.apache.logging.log4j.Logger.debug, java.io.FileOutputStream.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileManager.LOGGER, org.apache.logging.log4j.core.appender.FileManager.isAppend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected synchronized void write(byte[] arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 101
        // Строковые константы: "Unable to obtain lock on "
        // Числовые константы: 9223372036854775807
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileManager.getOutputStream, java.io.FileOutputStream.getChannel, java.nio.channels.FileChannel.lock, org.apache.logging.log4j.core.appender.OutputStreamManager.write, java.nio.channels.FileLock.close и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileManager.isLocking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void writeToDestination(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 99
        // Строковые константы: "Unable to obtain lock on "
        // Числовые константы: 9223372036854775807
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileManager.getOutputStream, java.io.FileOutputStream.getChannel, java.nio.channels.FileChannel.lock, org.apache.logging.log4j.core.appender.OutputStreamManager.writeToDestination, java.nio.channels.FileLock.close и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileManager.isLocking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileManager.getName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAppend() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileManager.isAppend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCreateOnDemand() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileManager.createOnDemand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLocking() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileManager.isLocking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int getBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileManager.bufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 14
        // Строковые константы: "fileURI"
        // Вызовы методов: org.apache.logging.log4j.core.appender.OutputStreamManager.getContentFormat, java.util.HashMap.<init>, java.util.Map.put
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileManager.advertiseURI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
