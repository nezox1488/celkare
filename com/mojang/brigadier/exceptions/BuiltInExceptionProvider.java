package com.mojang.brigadier.exceptions;

// Декомпилировано с демаппингом из: com/mojang/brigadier/exceptions/BuiltInExceptionProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface BuiltInExceptionProvider {

    // ========== МЕТОДЫ ==========

    public abstract com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType doubleTooLow();

    public abstract com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType doubleTooHigh();

    public abstract com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType floatTooLow();

    public abstract com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType floatTooHigh();

    public abstract com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType integerTooLow();

    public abstract com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType integerTooHigh();

    public abstract com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType longTooLow();

    public abstract com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType longTooHigh();

    public abstract com.mojang.brigadier.exceptions.DynamicCommandExceptionType literalIncorrect();

    public abstract com.mojang.brigadier.exceptions.SimpleCommandExceptionType readerExpectedStartOfQuote();

    public abstract com.mojang.brigadier.exceptions.SimpleCommandExceptionType readerExpectedEndOfQuote();

    public abstract com.mojang.brigadier.exceptions.DynamicCommandExceptionType readerInvalidEscape();

    public abstract com.mojang.brigadier.exceptions.DynamicCommandExceptionType readerInvalidBool();

    public abstract com.mojang.brigadier.exceptions.DynamicCommandExceptionType readerInvalidInt();

    public abstract com.mojang.brigadier.exceptions.SimpleCommandExceptionType readerExpectedInt();

    public abstract com.mojang.brigadier.exceptions.DynamicCommandExceptionType readerInvalidLong();

    public abstract com.mojang.brigadier.exceptions.SimpleCommandExceptionType readerExpectedLong();

    public abstract com.mojang.brigadier.exceptions.DynamicCommandExceptionType readerInvalidDouble();

    public abstract com.mojang.brigadier.exceptions.SimpleCommandExceptionType readerExpectedDouble();

    public abstract com.mojang.brigadier.exceptions.DynamicCommandExceptionType readerInvalidFloat();

    public abstract com.mojang.brigadier.exceptions.SimpleCommandExceptionType readerExpectedFloat();

    public abstract com.mojang.brigadier.exceptions.SimpleCommandExceptionType readerExpectedBool();

    public abstract com.mojang.brigadier.exceptions.DynamicCommandExceptionType readerExpectedSymbol();

    public abstract com.mojang.brigadier.exceptions.SimpleCommandExceptionType dispatcherUnknownCommand();

    public abstract com.mojang.brigadier.exceptions.SimpleCommandExceptionType dispatcherUnknownArgument();

    public abstract com.mojang.brigadier.exceptions.SimpleCommandExceptionType dispatcherExpectedArgumentSeparator();

    public abstract com.mojang.brigadier.exceptions.DynamicCommandExceptionType dispatcherParseException();

}
