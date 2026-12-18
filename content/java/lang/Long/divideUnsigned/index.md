---
title: divideUnsigned()
compat: java.lang.Long#divideUnsigned
---

# divideUnsigned()

```java
public static long divideUnsigned(long dividend, long divisor)
```

## 描述

静态工具：把两个参数都当作**无符号 64 位整数**做除法，返回无符号商。`/` 运算符做的是有符号除法，最高位为 1 的数会被当成负数，结果完全不同。

在二进制补码下，`long` 的加、减、乘运算按有符号和无符号解释得到的位结果完全相同，所以只有除法（以及取余 `remainderUnsigned`）需要专门的「无符号」版本，没有 `addUnsigned` 之类的方法。

例如 `divideUnsigned(-2L, 2L)` 把 `-2L` 看作 `2^64 - 2`，商是 `2^63 - 1`，即 `9223372036854775807`；`divideUnsigned(-1L, 2L)` 同样是 `9223372036854775807`。

## 参数

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>被除数，按无符号数解释。</dd>
<dt><code>divisor</code></dt>
<dd>除数，按无符号数解释，不能为 <code>0</code>。</dd>
</dl>

## 返回值

返回 `long`，其位模式表示无符号商 `dividend ÷ divisor`（结果按无符号解释）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `divisor` 为 `0` | `ArithmeticException` |

## 示例

**无符号商与有符号商的对比**

<!-- doctest java/lang/Long/LongJob24.java#divideUnsigned-basic -->
```java
System.out.println("有符号 -2L / 2L = " + (-2L / 2L));
// => 有符号 -2L / 2L = -1
System.out.println("无符号 divideUnsigned(-2L, 2L) = " + Long.divideUnsigned(-2L, 2L));
// => 无符号 divideUnsigned(-2L, 2L) = 9223372036854775807
System.out.println("divideUnsigned(-1L, 2L) = " + Long.divideUnsigned(-1L, 2L));
// => divideUnsigned(-1L, 2L) = 9223372036854775807
System.out.println("divideUnsigned(Long.MIN_VALUE, -1L) = " + Long.divideUnsigned(Long.MIN_VALUE, -1L));
// => divideUnsigned(Long.MIN_VALUE, -1L) = 0
System.out.println("divideUnsigned(-1L, -1L) = " + Long.divideUnsigned(-1L, -1L));
// => divideUnsigned(-1L, -1L) = 1
```
<!-- /doctest -->

**除数为 0 抛 ArithmeticException**

<!-- doctest java/lang/Long/LongJob24.java#divideUnsigned-zero -->
```java
try {
    Long.divideUnsigned(10L, 0L);
} catch (ArithmeticException ex) {
    System.out.println("divideUnsigned(10L, 0L) -> " + ex.getClass().getName());
// => divideUnsigned(10L, 0L) -> java.lang.ArithmeticException
    System.out.println("message: " + ex.getMessage());
// => message: / by zero
}
try {
    Long.divideUnsigned(-10L, 0L);
} catch (ArithmeticException ex) {
    System.out.println("divideUnsigned(-10L, 0L) -> " + ex.getClass().getName());
// => divideUnsigned(-10L, 0L) -> java.lang.ArithmeticException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#divideUnsigned}}

## 参见

- {{Jref java.lang.Long#remainderUnsigned}}：无符号取余
- {{Jref java.lang.Long#compareUnsigned}}：无符号比较
- {{Jref java.lang.Long#parseUnsignedLong-String}}：按无符号解析文本
- [`Long`](../index.md)：这个类型的全部成员
