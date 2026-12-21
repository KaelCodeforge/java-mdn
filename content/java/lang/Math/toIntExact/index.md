---
title: toIntExact()
compat: java.lang.Math#toIntExact
---

# toIntExact()

```java
public static int toIntExact(long value)
```

## 描述

`Math.toIntExact(long)` 把 `long` 值转换成 `int`，值超出 `int` 范围时抛异常，而不是悄悄截断高位。

直接写 `(int) someLong` 会丢掉高位，得到一个面目全非的数；`toIntExact` 把「装不下」变成一个有明确信号的 `ArithmeticException`，适合在把计数器、下标、文件大小等 `long` 结果收窄为 `int` 时使用。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要转换的 <code>long</code> 值。</dd>
</dl>

## 返回值

参数对应的 `int` 值，类型 `int`。只要 `value` 落在 `Integer.MIN_VALUE` 到 `Integer.MAX_VALUE` 之间就原值返回，两个端点本身都合法。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `value` 超出 `int` 的取值范围（小于 `Integer.MIN_VALUE` 或大于 `Integer.MAX_VALUE`） | `ArithmeticException`，消息为 `"integer overflow"` |

## 示例

**范围内的值原样返回**

<!-- doctest java/lang/Math/MathJob017.java#toIntExact-basic -->
```java
System.out.println("toIntExact(0L)                = " + Math.toIntExact(0L));
// => toIntExact(0L)                = 0
System.out.println("toIntExact(42L)               = " + Math.toIntExact(42L));
// => toIntExact(42L)               = 42
System.out.println("toIntExact(-1L)               = " + Math.toIntExact(-1L));
// => toIntExact(-1L)               = -1
System.out.println("toIntExact(Integer.MAX_VALUE) = " + Math.toIntExact(Integer.MAX_VALUE));
// => toIntExact(Integer.MAX_VALUE) = 2147483647
System.out.println("toIntExact(Integer.MIN_VALUE) = " + Math.toIntExact(Integer.MIN_VALUE));
// => toIntExact(Integer.MIN_VALUE) = -2147483648
```
<!-- /doctest -->

**越界时抛 ArithmeticException**

<!-- doctest java/lang/Math/MathJob017.java#toIntExact-overflow -->
```java
long justOver = (long) Integer.MAX_VALUE + 1L;
try {
    Math.toIntExact(justOver);
} catch (ArithmeticException e) {
    System.out.println("MAX_VALUE + 1 抛: " + e.getClass().getName() + "，消息: " + e.getMessage());
// => MAX_VALUE + 1 抛: java.lang.ArithmeticException，消息: integer overflow
}
long justUnder = (long) Integer.MIN_VALUE - 1L;
try {
    Math.toIntExact(justUnder);
} catch (ArithmeticException e) {
    System.out.println("MIN_VALUE - 1 抛: " + e.getClass().getName() + "，消息: " + e.getMessage());
// => MIN_VALUE - 1 抛: java.lang.ArithmeticException，消息: integer overflow
}
try {
    Math.toIntExact(Long.MAX_VALUE);
} catch (ArithmeticException e) {
    System.out.println("Long.MAX_VALUE 也抛: " + e.getMessage());
// => Long.MAX_VALUE 也抛: integer overflow
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#toIntExact}}

## 参见

- {{Jref java.lang.Math#addExact}} —— 同组的精确运算：加法的溢出检查
- {{Jref java.lang.Math#multiplyExact}} —— 乘法的溢出检查
- {{Jref java.lang.Math#subtractExact}} —— 减法的溢出检查
- [`Math`](../index.md) —— 这个类型的全部成员
