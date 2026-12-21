---
title: remainderUnsigned()
compat: java.lang.Long#remainderUnsigned
---

# remainderUnsigned()

```java
public static long remainderUnsigned(long dividend, long divisor)
```

## 描述

把两个参数都当作无符号数，返回第一个参数除以第二个参数的余数。它不是 `dividend % divisor`：后者按有符号数运算，这一条把两个操作数以及结果的 64 位模式都解释成无符号值。

补码运算里加法、减法、乘法在有符号和无符号解释下位模式完全相同，所以没有单独的 `addUnsigned` 之类的方法；除法和取余不同，才需要这一对无符号方法（另一个是 `divideUnsigned`）。

典型的差别：`-1L % 10L` 得到 `-1`，而 `remainderUnsigned(-1L, 10L)` 把 `-1L` 看作 18446744073709551615，得到 `5`。余数大于 `Long.MAX_VALUE` 时，返回的 `long` 在有符号视图下是负数；打印成无符号文本用 `Long.toUnsignedString`。

## 参数

<dl class="api-list">
<dt><code>dividend</code></dt>
<dd>被除数，按无符号值解释。</dd>
<dt><code>divisor</code></dt>
<dd>除数，按无符号值解释。</dd>
</dl>

## 返回值

返回无符号意义下 `dividend` 除以 `divisor` 的余数的 `long` 位模式。余数小于无符号除数，但当它大于 `Long.MAX_VALUE` 时，返回的 `long` 在有符号视图下是负数。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `divisor` 为 0 | `ArithmeticException`（与 `%` 除零一致） |

## 示例

<!-- doctest java/lang/Long/LongExtrasMath.java#remainder-unsigned -->
```java
System.out.println("remainderUnsigned(17, 5) = " + Long.remainderUnsigned(17L, 5L));
// => remainderUnsigned(17, 5) = 2
System.out.println("有符号的 -1 % 10 = " + (-1L % 10L));
// => 有符号的 -1 % 10 = -1
System.out.println("-1 当成无符号数是 " + Long.toUnsignedString(-1L));
// => -1 当成无符号数是 18446744073709551615
System.out.println("remainderUnsigned(-1, 10) = " + Long.remainderUnsigned(-1L, 10L));
// => remainderUnsigned(-1, 10) = 5
try {
    Long.remainderUnsigned(1L, 0L);
} catch (ArithmeticException e) {
    System.out.println("除数为 0 抛：" + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => 除数为 0 抛：ArithmeticException，消息 BigInteger divide by zero
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#remainderUnsigned}}

## 参见

- {{Jref java.lang.Long#divideUnsigned}}：无符号除法，配套的商
- {{Jref java.lang.Long#compareUnsigned}}：无符号比较
- {{Jref java.lang.Long#toUnsignedString}}：把结果按无符号打印出来
- [`Long`](../index.md) —— 这个类型的全部成员
