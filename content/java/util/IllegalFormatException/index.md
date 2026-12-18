---
title: IllegalFormatException
compat: java.util.IllegalFormatException
---

# IllegalFormatException

**`IllegalFormatException`** 是格式化相关错误的**非受检**异常公共父类：当格式字符串语法非法，或者某个格式说明符与传入的参数不兼容时抛出。它本身不直接实例化，只由对应的具体异常子类表达具体错误。

```java
public class IllegalFormatException extends IllegalArgumentException
```

## 描述

javadoc 对它的定义可以拆成三点：

**什么时候抛出。** 当格式字符串包含非法语法，或者某个格式说明符（format specifier）与给定的参数不兼容时，抛出该未被检查的异常。典型的触发入口是 `String.format`、`Formatter`、`printf` 系列方法，例如用 `%d` 去格式化字符串参数、在格式串里写出不存在的转换符、或者占位符比参数多。

**只实例化具体的子类。** javadoc 明确规定：**只有与该具体错误对应的显式子类才应该被实例化**。`IllegalFormatException` 自身的构造器不是 `public`（包私有），外部代码无法 `new` 它；格式器内部会按错误种类创建对应的子类，调用方通常只负责捕获。

**继承关系。** 它继承自 `IllegalArgumentException`，因此也是 `RuntimeException` 的子类，属于非受检异常：调用 `String.format` 等方法时编译器不强制声明或捕获。捕获时既可以精确捕获某个子类，也可以用 `IllegalFormatException` 一次兜住所有格式错误，或者用更宽的 `IllegalArgumentException`。

**常见子类与触发场景。**

| 子类 | 触发场景 |
|---|---|
| [`IllegalFormatConversionException`](../IllegalFormatConversionException/index.md) | 说明符要求的类型与参数类型不匹配，如 `%d` 配字符串 |
| [`UnknownFormatConversionException`](../UnknownFormatConversionException/index.md) | 出现了不存在的转换符 |
| [`UnknownFormatFlagsException`](../UnknownFormatFlagsException/index.md) | 使用了未知的格式标志 |
| [`IllegalFormatFlagsException`](../IllegalFormatFlagsException/index.md) | 标志组合本身矛盾，如同时指定左对齐和右对齐 |
| [`DuplicateFormatFlagsException`](../DuplicateFormatFlagsException/index.md) | 同一个标志重复出现 |
| [`FormatFlagsConversionMismatchException`](../FormatFlagsConversionMismatchException/index.md) | 标志与转换符不兼容 |
| [`IllegalFormatWidthException`](../IllegalFormatWidthException/index.md) | 宽度非法 |
| [`MissingFormatWidthException`](../MissingFormatWidthException/index.md) | 要求带宽度却没有给出 |
| [`IllegalFormatPrecisionException`](../IllegalFormatPrecisionException/index.md) | 精度非法或用在不适用的转换符上 |
| [`IllegalFormatCodePointException`](../IllegalFormatCodePointException/index.md) | 传入的码点不是合法的 Unicode 码点 |
| [`MissingFormatArgumentException`](../MissingFormatArgumentException/index.md) | 格式说明符找不到对应的参数 |

**怎么用。** 写通用的格式化封装时，可以 `catch (IllegalFormatException e)` 统一处理所有格式错误，再把 `e.getLocalizedMessage()` 或具体子类的 `getMessage()` 反馈给调用方；如果只想区分某一类错误（例如类型不匹配），就先捕获对应子类。`Formatter` 提供了 `format`、`printf` 等入口，它们抛出的都属于这一异常族。

## 示例

**类本身的层次与构造器可见性**

<!-- doctest java/util/IllegalFormatException/IllegalFormatExceptionBasics.java#IllegalFormatException-class -->
```java
System.out.println("是类 -> " + !IllegalFormatException.class.isInterface());
// => 是类 -> true
System.out.println("父类是 IllegalArgumentException -> "
        + (IllegalFormatException.class.getSuperclass() == IllegalArgumentException.class));
// => 父类是 IllegalArgumentException -> true
System.out.println("是 RuntimeException 子类 -> "
        + RuntimeException.class.isAssignableFrom(IllegalFormatException.class));
// => 是 RuntimeException 子类 -> true
System.out.println("public 构造器数量 -> " + IllegalFormatException.class.getConstructors().length);
// => public 构造器数量 -> 0
```
<!-- /doctest -->

**格式说明符与参数类型不匹配**

<!-- doctest java/util/IllegalFormatException/IllegalFormatExceptionBasics.java#IllegalFormatException-conversion -->
```java
try {
    String.format("%d", "not a number");
} catch (IllegalFormatException e) {
    System.out.println("类型 -> " + e.getClass().getSimpleName());
// => 类型 -> IllegalFormatConversionException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> d != java.lang.String
}
```
<!-- /doctest -->

**未知的转换符**

<!-- doctest java/util/IllegalFormatException/IllegalFormatExceptionBasics.java#IllegalFormatException-unknown-conversion -->
```java
try {
    String.format("%q", "abc");
} catch (IllegalFormatException e) {
    System.out.println("类型 -> " + e.getClass().getSimpleName());
// => 类型 -> UnknownFormatConversionException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> Conversion = 'q'
}
```
<!-- /doctest -->

**占位符比参数多**

<!-- doctest java/util/IllegalFormatException/IllegalFormatExceptionBasics.java#IllegalFormatException-missing-argument -->
```java
try {
    String.format("%s %s", "only-one");
} catch (IllegalFormatException e) {
    System.out.println("类型 -> " + e.getClass().getSimpleName());
// => 类型 -> MissingFormatArgumentException
    System.out.println("消息 -> " + e.getMessage());
// => 消息 -> Format specifier '%s'
}
```
<!-- /doctest -->

**作为 IllegalArgumentException 的子类被更宽的 catch 捕获**

<!-- doctest java/util/IllegalFormatException/IllegalFormatExceptionBasics.java#IllegalFormatException-catch-supertype -->
```java
try {
    String.format("%d", "x");
} catch (IllegalArgumentException e) {
    System.out.println("可被 IllegalArgumentException 捕获 -> true");
// => 可被 IllegalArgumentException 捕获 -> true
    System.out.println("捕获到的具体类型 -> " + e.getClass().getSimpleName());
// => 捕获到的具体类型 -> IllegalFormatConversionException
}
System.out.println("格式化正常时不受影响 -> " + String.format("%s=%d", "answer", 42));
// => 格式化正常时不受影响 -> answer=42
```
<!-- /doctest -->

{{Members java.util.IllegalFormatException}}

## 版本兼容性

{{Compat java.util.IllegalFormatException}}

{{MemberCompat java.util.IllegalFormatException}}

## 参见

- [`IllegalArgumentException`](../../lang/IllegalArgumentException/index.md) —— 直接父类
- [`String.format`](../../lang/String/format/index.md) —— 最常用的格式化入口
- [`Formatter`](../Formatter/index.md) —— 格式化器，`format` 与 `printf` 的底层实现
- [`IllegalFormatConversionException`](../IllegalFormatConversionException/index.md) —— 类型不匹配的常见子类
- [`UnknownFormatConversionException`](../UnknownFormatConversionException/index.md) —— 未知转换符的常见子类
- [`java.util`](../index.md) —— 本包全部类型
