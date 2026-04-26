package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/RollingFileManager.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RollingFileManager extends org.apache.logging.log4j.core.appender.FileManager {

    // ========== ПОЛЯ ==========
    private static org.apache.logging.log4j.core.appender.rolling.RollingFileManager$RollingFileManagerFactory factory;
    private static final int MAX_TRIES = 3;
    private static final int MIN_DURATION = 100;
    protected long size;
    private long initialTime;
    private final org.apache.logging.log4j.core.appender.rolling.PatternProcessor patternProcessor;
    private final java.util.concurrent.Semaphore semaphore;
    private final org.apache.logging.log4j.core.util.Log4jThreadFactory threadFactory;
    private volatile org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy triggeringPolicy;
    private volatile org.apache.logging.log4j.core.appender.rolling.RolloverStrategy rolloverStrategy;
    private volatile boolean renameEmptyFiles;
    private volatile boolean initialized;
    private volatile java.lang.String fileName;
    private org.apache.logging.log4j.core.appender.rolling.FileExtension fileExtension;
    private java.util.concurrent.ExecutorService asyncExecutor;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater triggeringPolicyUpdater;
    private static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater rolloverStrategyUpdater;

    // ========== МЕТОДЫ ==========

    protected RollingFileManager(java.lang.String arg0, java.lang.String arg1, java.io.OutputStream arg2, boolean arg3, long arg4, long arg5, org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy arg6, org.apache.logging.log4j.core.appender.rolling.RolloverStrategy arg7, java.lang.String arg8, org.apache.logging.log4j.core.Layout arg9, int arg10, boolean arg11) {
        // Байткод инструкций: 17
        // Вызовы методов: java.nio.ByteBuffer.wrap, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.Constants.ENCODER_BYTE_BUFFER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected RollingFileManager(java.lang.String arg0, java.lang.String arg1, java.io.OutputStream arg2, boolean arg3, long arg4, long arg5, org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy arg6, org.apache.logging.log4j.core.appender.rolling.RolloverStrategy arg7, java.lang.String arg8, org.apache.logging.log4j.core.Layout arg9, boolean arg10, java.nio.ByteBuffer arg11) {
        // Байткод инструкций: 70
        // Строковые константы: "RollingFileManager"
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileManager.<init>, java.util.concurrent.Semaphore.<init>, org.apache.logging.log4j.core.util.Log4jThreadFactory.createThreadFactory, org.apache.logging.log4j.core.appender.rolling.RollingFileManager$EmptyQueue.<init>, java.util.concurrent.ThreadPoolExecutor.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.semaphore, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.threadFactory, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.renameEmptyFiles, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.initialized, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected RollingFileManager(org.apache.logging.log4j.core.LoggerContext arg0, java.lang.String arg1, java.lang.String arg2, java.io.OutputStream arg3, boolean arg4, boolean arg5, long arg6, long arg7, org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy arg8, org.apache.logging.log4j.core.appender.rolling.RolloverStrategy arg9, java.lang.String arg10, org.apache.logging.log4j.core.Layout arg11, boolean arg12, java.nio.ByteBuffer arg13) {
        // Байткод инструкций: 72
        // Строковые константы: "RollingFileManager"
        // Числовые константы: 2147483647
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileManager.<init>, java.util.concurrent.Semaphore.<init>, org.apache.logging.log4j.core.util.Log4jThreadFactory.createThreadFactory, org.apache.logging.log4j.core.appender.rolling.RollingFileManager$EmptyQueue.<init>, java.util.concurrent.ThreadPoolExecutor.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.semaphore, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.threadFactory, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.renameEmptyFiles, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.initialized, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initialize() {
        // Байткод инструкций: 25
        // Строковые константы: "Initializing triggering policy..."
        // Вызовы методов: org.apache.logging.log4j.Logger.debug, org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy.initialize, org.apache.logging.log4j.core.LifeCycle.start
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.initialized, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.LOGGER, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.triggeringPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.appender.rolling.RollingFileManager getFileManager(java.lang.String arg0, java.lang.String arg1, boolean arg2, boolean arg3, org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy arg4, org.apache.logging.log4j.core.appender.rolling.RolloverStrategy arg5, java.lang.String arg6, org.apache.logging.log4j.core.Layout arg7, int arg8, boolean arg9, boolean arg10, org.apache.logging.log4j.core.config.Configuration arg11) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager$FactoryData.<init>, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getManager
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.factory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.DirectFileRolloverStrategy.getCurrentFileName
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.rolloverStrategy, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.fileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.rolling.FileExtension getFileExtension() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.fileExtension
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected synchronized void write(byte[] arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileManager.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected synchronized void writeToDestination(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileManager.writeToDestination
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRenameEmptyFiles() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.renameEmptyFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setRenameEmptyFiles(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.renameEmptyFiles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getFileSize() {
        // Байткод инструкций: 8
        // Вызовы методов: java.nio.ByteBuffer.position
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.size, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.byteBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long getFileTime() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.initialTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public synchronized void checkRollover(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy.isTriggeringEvent, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.rollover
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.triggeringPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean releaseSub(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 173
        // Строковые константы: "Shutting down RollingFileManag...", "All asynchronous threads have ...", "All asynchronous threads have ..." и еще 5
        // Числовые константы: 100, 100
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getName, java.lang.StringBuilder.toString, org.apache.logging.log4j.Logger.debug и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.LOGGER, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.triggeringPolicy, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.asyncExecutor, java.util.concurrent.TimeUnit.MILLISECONDS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public synchronized void rollover() {
        // Байткод инструкций: 29
        // Строковые константы: "Failed to create file after ro..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.hasOutputStream, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.rollover, java.lang.System.currentTimeMillis, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.createFileAfterRollover, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.logError
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.rolloverStrategy, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.size, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.initialTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void createFileAfterRollover() throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.createOutputStream, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.setOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.appender.rolling.PatternProcessor getPatternProcessor() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.patternProcessor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setTriggeringPolicy(org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy.initialize, java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet, org.apache.logging.log4j.core.LifeCycle.start, org.apache.logging.log4j.core.LifeCycle.stop
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.triggeringPolicy, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.triggeringPolicyUpdater
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRolloverStrategy(org.apache.logging.log4j.core.appender.rolling.RolloverStrategy arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.atomic.AtomicReferenceFieldUpdater.compareAndSet
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.rolloverStrategyUpdater, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.rolloverStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy getTriggeringPolicy() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.triggeringPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.rolling.RolloverStrategy getRolloverStrategy() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.rolloverStrategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean rollover(org.apache.logging.log4j.core.appender.rolling.RolloverStrategy arg0) {
        // Байткод инструкций: 113
        // Строковые константы: "Thread interrupted while attem...", "RollingFileManager executing s...", "Caught error in synchronous ta..." и еще 1
        // Вызовы методов: java.util.concurrent.Semaphore.acquire, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.logError, org.apache.logging.log4j.core.appender.rolling.RolloverStrategy.rollover, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.writeFooter, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.closeOutputStream и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.semaphore, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.LOGGER, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.asyncExecutor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void updateData(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager$FactoryData.getRolloverStrategy, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.setRolloverStrategy, org.apache.logging.log4j.core.appender.rolling.RollingFileManager$FactoryData.getTriggeringPolicy, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.setTriggeringPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.concurrent.Semaphore access$100(org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.semaphore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$500() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$600() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$1400() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.rolling.RollingFileManager.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
