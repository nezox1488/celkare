package org.apache.logging.log4j;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/Logger.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Logger {

    // ========== МЕТОДЫ ==========

    public abstract void catching(org.apache.logging.log4j.Level arg0, java.lang.Throwable arg1);

    public abstract void catching(java.lang.Throwable arg0);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1, java.lang.Throwable arg2);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object[] arg2);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Throwable arg2);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2);

    public abstract void debug(org.apache.logging.log4j.message.Message arg0);

    public abstract void debug(org.apache.logging.log4j.message.Message arg0, java.lang.Throwable arg1);

    public abstract void debug(org.apache.logging.log4j.util.MessageSupplier arg0);

    public abstract void debug(org.apache.logging.log4j.util.MessageSupplier arg0, java.lang.Throwable arg1);

    public abstract void debug(java.lang.CharSequence arg0);

    public abstract void debug(java.lang.CharSequence arg0, java.lang.Throwable arg1);

    public abstract void debug(java.lang.Object arg0);

    public abstract void debug(java.lang.Object arg0, java.lang.Throwable arg1);

    public abstract void debug(java.lang.String arg0);

    public abstract void debug(java.lang.String arg0, java.lang.Object[] arg1);

    public abstract void debug(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1);

    public abstract void debug(java.lang.String arg0, java.lang.Throwable arg1);

    public abstract void debug(org.apache.logging.log4j.util.Supplier arg0);

    public abstract void debug(org.apache.logging.log4j.util.Supplier arg0, java.lang.Throwable arg1);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract void debug(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11);

    public abstract void debug(java.lang.String arg0, java.lang.Object arg1);

    public abstract void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void debug(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract void entry();

    public abstract void entry(java.lang.Object[] arg0);

    public abstract void error(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1);

    public abstract void error(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2);

    public abstract void error(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1);

    public abstract void error(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1, java.lang.Throwable arg2);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object[] arg2);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Throwable arg2);

    public abstract void error(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1);

    public abstract void error(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2);

    public abstract void error(org.apache.logging.log4j.message.Message arg0);

    public abstract void error(org.apache.logging.log4j.message.Message arg0, java.lang.Throwable arg1);

    public abstract void error(org.apache.logging.log4j.util.MessageSupplier arg0);

    public abstract void error(org.apache.logging.log4j.util.MessageSupplier arg0, java.lang.Throwable arg1);

    public abstract void error(java.lang.CharSequence arg0);

    public abstract void error(java.lang.CharSequence arg0, java.lang.Throwable arg1);

    public abstract void error(java.lang.Object arg0);

    public abstract void error(java.lang.Object arg0, java.lang.Throwable arg1);

    public abstract void error(java.lang.String arg0);

    public abstract void error(java.lang.String arg0, java.lang.Object[] arg1);

    public abstract void error(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1);

    public abstract void error(java.lang.String arg0, java.lang.Throwable arg1);

    public abstract void error(org.apache.logging.log4j.util.Supplier arg0);

    public abstract void error(org.apache.logging.log4j.util.Supplier arg0, java.lang.Throwable arg1);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract void error(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11);

    public abstract void error(java.lang.String arg0, java.lang.Object arg1);

    public abstract void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void error(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract void exit();

    public abstract java.lang.Object exit(java.lang.Object arg0);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1, java.lang.Throwable arg2);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object[] arg2);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Throwable arg2);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2);

    public abstract void fatal(org.apache.logging.log4j.message.Message arg0);

    public abstract void fatal(org.apache.logging.log4j.message.Message arg0, java.lang.Throwable arg1);

    public abstract void fatal(org.apache.logging.log4j.util.MessageSupplier arg0);

    public abstract void fatal(org.apache.logging.log4j.util.MessageSupplier arg0, java.lang.Throwable arg1);

    public abstract void fatal(java.lang.CharSequence arg0);

    public abstract void fatal(java.lang.CharSequence arg0, java.lang.Throwable arg1);

    public abstract void fatal(java.lang.Object arg0);

    public abstract void fatal(java.lang.Object arg0, java.lang.Throwable arg1);

    public abstract void fatal(java.lang.String arg0);

    public abstract void fatal(java.lang.String arg0, java.lang.Object[] arg1);

    public abstract void fatal(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1);

    public abstract void fatal(java.lang.String arg0, java.lang.Throwable arg1);

    public abstract void fatal(org.apache.logging.log4j.util.Supplier arg0);

    public abstract void fatal(org.apache.logging.log4j.util.Supplier arg0, java.lang.Throwable arg1);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract void fatal(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11);

    public abstract void fatal(java.lang.String arg0, java.lang.Object arg1);

    public abstract void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void fatal(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract org.apache.logging.log4j.Level getLevel();

    public abstract org.apache.logging.log4j.message.MessageFactory getMessageFactory();

    public abstract java.lang.String getName();

    public abstract void info(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1);

    public abstract void info(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2);

    public abstract void info(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1);

    public abstract void info(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1, java.lang.Throwable arg2);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object[] arg2);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Throwable arg2);

    public abstract void info(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1);

    public abstract void info(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2);

    public abstract void info(org.apache.logging.log4j.message.Message arg0);

    public abstract void info(org.apache.logging.log4j.message.Message arg0, java.lang.Throwable arg1);

    public abstract void info(org.apache.logging.log4j.util.MessageSupplier arg0);

    public abstract void info(org.apache.logging.log4j.util.MessageSupplier arg0, java.lang.Throwable arg1);

    public abstract void info(java.lang.CharSequence arg0);

    public abstract void info(java.lang.CharSequence arg0, java.lang.Throwable arg1);

    public abstract void info(java.lang.Object arg0);

    public abstract void info(java.lang.Object arg0, java.lang.Throwable arg1);

    public abstract void info(java.lang.String arg0);

    public abstract void info(java.lang.String arg0, java.lang.Object[] arg1);

    public abstract void info(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1);

    public abstract void info(java.lang.String arg0, java.lang.Throwable arg1);

    public abstract void info(org.apache.logging.log4j.util.Supplier arg0);

    public abstract void info(org.apache.logging.log4j.util.Supplier arg0, java.lang.Throwable arg1);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract void info(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11);

    public abstract void info(java.lang.String arg0, java.lang.Object arg1);

    public abstract void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void info(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract boolean isDebugEnabled();

    public abstract boolean isDebugEnabled(org.apache.logging.log4j.Marker arg0);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0);

    public abstract boolean isEnabled(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1);

    public abstract boolean isErrorEnabled();

    public abstract boolean isErrorEnabled(org.apache.logging.log4j.Marker arg0);

    public abstract boolean isFatalEnabled();

    public abstract boolean isFatalEnabled(org.apache.logging.log4j.Marker arg0);

    public abstract boolean isInfoEnabled();

    public abstract boolean isInfoEnabled(org.apache.logging.log4j.Marker arg0);

    public abstract boolean isTraceEnabled();

    public abstract boolean isTraceEnabled(org.apache.logging.log4j.Marker arg0);

    public abstract boolean isWarnEnabled();

    public abstract boolean isWarnEnabled(org.apache.logging.log4j.Marker arg0);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.message.Message arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.message.Message arg2, java.lang.Throwable arg3);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.util.MessageSupplier arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.util.MessageSupplier arg2, java.lang.Throwable arg3);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.CharSequence arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.CharSequence arg2, java.lang.Throwable arg3);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.Object arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.Object arg2, java.lang.Throwable arg3);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object[] arg3);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, org.apache.logging.log4j.util.Supplier[] arg3);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Throwable arg3);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.util.Supplier arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, org.apache.logging.log4j.util.Supplier arg2, java.lang.Throwable arg3);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.message.Message arg1);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.util.MessageSupplier arg1);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.CharSequence arg1);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.Object arg1);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.Object arg1, java.lang.Throwable arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object[] arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Throwable arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.util.Supplier arg1);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11);

    public abstract void log(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11, java.lang.Object arg12);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract void log(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11);

    public abstract void printf(org.apache.logging.log4j.Level arg0, org.apache.logging.log4j.Marker arg1, java.lang.String arg2, java.lang.Object[] arg3);

    public abstract void printf(org.apache.logging.log4j.Level arg0, java.lang.String arg1, java.lang.Object[] arg2);

    public abstract java.lang.Throwable throwing(org.apache.logging.log4j.Level arg0, java.lang.Throwable arg1);

    public abstract java.lang.Throwable throwing(java.lang.Throwable arg0);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1, java.lang.Throwable arg2);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object[] arg2);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Throwable arg2);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2);

    public abstract void trace(org.apache.logging.log4j.message.Message arg0);

    public abstract void trace(org.apache.logging.log4j.message.Message arg0, java.lang.Throwable arg1);

    public abstract void trace(org.apache.logging.log4j.util.MessageSupplier arg0);

    public abstract void trace(org.apache.logging.log4j.util.MessageSupplier arg0, java.lang.Throwable arg1);

    public abstract void trace(java.lang.CharSequence arg0);

    public abstract void trace(java.lang.CharSequence arg0, java.lang.Throwable arg1);

    public abstract void trace(java.lang.Object arg0);

    public abstract void trace(java.lang.Object arg0, java.lang.Throwable arg1);

    public abstract void trace(java.lang.String arg0);

    public abstract void trace(java.lang.String arg0, java.lang.Object[] arg1);

    public abstract void trace(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1);

    public abstract void trace(java.lang.String arg0, java.lang.Throwable arg1);

    public abstract void trace(org.apache.logging.log4j.util.Supplier arg0);

    public abstract void trace(org.apache.logging.log4j.util.Supplier arg0, java.lang.Throwable arg1);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract void trace(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11);

    public abstract void trace(java.lang.String arg0, java.lang.Object arg1);

    public abstract void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void trace(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract org.apache.logging.log4j.message.EntryMessage traceEntry();

    public abstract org.apache.logging.log4j.message.EntryMessage traceEntry(java.lang.String arg0, java.lang.Object[] arg1);

    public abstract org.apache.logging.log4j.message.EntryMessage traceEntry(org.apache.logging.log4j.util.Supplier[] arg0);

    public abstract org.apache.logging.log4j.message.EntryMessage traceEntry(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1);

    public abstract org.apache.logging.log4j.message.EntryMessage traceEntry(org.apache.logging.log4j.message.Message arg0);

    public abstract void traceExit();

    public abstract java.lang.Object traceExit(java.lang.Object arg0);

    public abstract java.lang.Object traceExit(java.lang.String arg0, java.lang.Object arg1);

    public abstract void traceExit(org.apache.logging.log4j.message.EntryMessage arg0);

    public abstract java.lang.Object traceExit(org.apache.logging.log4j.message.EntryMessage arg0, java.lang.Object arg1);

    public abstract java.lang.Object traceExit(org.apache.logging.log4j.message.Message arg0, java.lang.Object arg1);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.message.Message arg1, java.lang.Throwable arg2);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.MessageSupplier arg1, java.lang.Throwable arg2);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.CharSequence arg1, java.lang.Throwable arg2);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.Object arg1, java.lang.Throwable arg2);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object[] arg2);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, org.apache.logging.log4j.util.Supplier[] arg2);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Throwable arg2);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, org.apache.logging.log4j.util.Supplier arg1, java.lang.Throwable arg2);

    public abstract void warn(org.apache.logging.log4j.message.Message arg0);

    public abstract void warn(org.apache.logging.log4j.message.Message arg0, java.lang.Throwable arg1);

    public abstract void warn(org.apache.logging.log4j.util.MessageSupplier arg0);

    public abstract void warn(org.apache.logging.log4j.util.MessageSupplier arg0, java.lang.Throwable arg1);

    public abstract void warn(java.lang.CharSequence arg0);

    public abstract void warn(java.lang.CharSequence arg0, java.lang.Throwable arg1);

    public abstract void warn(java.lang.Object arg0);

    public abstract void warn(java.lang.Object arg0, java.lang.Throwable arg1);

    public abstract void warn(java.lang.String arg0);

    public abstract void warn(java.lang.String arg0, java.lang.Object[] arg1);

    public abstract void warn(java.lang.String arg0, org.apache.logging.log4j.util.Supplier[] arg1);

    public abstract void warn(java.lang.String arg0, java.lang.Throwable arg1);

    public abstract void warn(org.apache.logging.log4j.util.Supplier arg0);

    public abstract void warn(org.apache.logging.log4j.util.Supplier arg0, java.lang.Throwable arg1);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

    public abstract void warn(org.apache.logging.log4j.Marker arg0, java.lang.String arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10, java.lang.Object arg11);

    public abstract void warn(java.lang.String arg0, java.lang.Object arg1);

    public abstract void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3);

    public abstract void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4);

    public abstract void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5);

    public abstract void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6);

    public abstract void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7);

    public abstract void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8);

    public abstract void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9);

    public abstract void warn(java.lang.String arg0, java.lang.Object arg1, java.lang.Object arg2, java.lang.Object arg3, java.lang.Object arg4, java.lang.Object arg5, java.lang.Object arg6, java.lang.Object arg7, java.lang.Object arg8, java.lang.Object arg9, java.lang.Object arg10);

}
