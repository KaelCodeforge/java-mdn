---
title: Number
compat: java.lang.Number
---

# Number

**`Number`** 是数值包装类的抽象父类：平台里所有能转换为 `byte`、`double`、`float`、`int`、`long`、`short` 基本类型的数值类都继承它。

## 描述

`Number` 是平台类的超类，这些平台类表示可转换为基本类型 `byte`、`double`、`float`、`int`、`long`、`short` 的数值。`Byte`、`Short`、`Integer`、`Long`、`Float`、`Double` 以及 `AtomicInteger`、`AtomicLong`、`BigDecimal`、`BigInteger` 等数值类型都是它的子类。

从某个具体 `Number` 实现的数值转换到指定基本类型的具体语义，由该 `Number` 实现自己定义。对平台类而言，这种转换通常类似于《Java 语言规范》所定义的窄化基本类型转换或宽化基本类型转换。因此，转换可能丢失数值整体大小的信息、可能丢失精度，甚至可能返回与输入符号不同的结果。各种转换的细节请查阅具体实现的文档。

```java
public abstract class Number implements java.io.Serializable
```

六个转换方法分成两种：

| 方法 | 是否抽象 | 说明 |
|---|---|---|
| {{Jref java.lang.Number#intValue}} | 抽象 | 子类必须实现，返回此数值对应的 `int` |
| {{Jref java.lang.Number#longValue}} | 抽象 | 子类必须实现，返回此数值对应的 `long` |
| {{Jref java.lang.Number#floatValue}} | 抽象 | 子类必须实现，返回此数值对应的 `float` |
| {{Jref java.lang.Number#doubleValue}} | 抽象 | 子类必须实现，返回此数值对应的 `double` |
| {{Jref java.lang.Number#byteValue}} | 有默认实现 | 默认等于 `(byte) intValue()` |
| {{Jref java.lang.Number#shortValue}} | 有默认实现 | 默认等于 `(short) intValue()` |

`Number` 是抽象类，不能直接实例化；它的构造器是无参的，供子类通过 `super()` 调用。自定义数值类型若继承 `Number`，至少要实现四个抽象方法，另外两个转换方法可按需重写。

## 示例

**把 `Number` 当作统一的数值引用**

<!-- doctest java/lang/Number/NumberJob080.java#class-overview -->
```java
Number integer = Integer.valueOf(42);
System.out.println("Integer 作为 Number: int=" + integer.intValue()
        + ", long=" + integer.longValue()
        + ", float=" + integer.floatValue()
        + ", double=" + integer.doubleValue());
// => Integer 作为 Number: int=42, long=42, float=42.0, double=42.0
Number decimal = Double.valueOf(3.75);
System.out.println("Double 作为 Number: intValue=" + decimal.intValue() + "（截断）");
// => Double 作为 Number: intValue=3（截断）
Number custom = new Wrapped(7);
System.out.println("自定义子类: doubleValue=" + custom.doubleValue() + ", byteValue=" + custom.byteValue());
// => 自定义子类: doubleValue=7.0, byteValue=7
```
<!-- /doctest -->

`Integer`、`Double` 和自定义的 `Number` 子类都能以 `Number` 类型统一持有，再按需要的目标类型取出数值；`Double` 转 `int` 会发生截断。

{{Members java.lang.Number}}

## 版本兼容性

{{Compat java.lang.Number}}

{{MemberCompat java.lang.Number}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [Integer](../Integer/index.md) / [Long](../Long/index.md) —— 整数包装类
- [Double](../Double/index.md) / [Float](../Float/index.md) —— 浮点包装类
