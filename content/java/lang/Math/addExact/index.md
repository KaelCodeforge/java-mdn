---
title: addExact()
compat: java.lang.Math#addExact
---

# addExact()

```java
public static int addExact(int value, int other)
public static long addExact(long value, long other)
```

## 描述

返回两个参数之和，并在结果溢出时抛出 `ArithmeticException`。有 `int` 和 `long` 两个重载，用来替代可能悄悄溢出的 `+` 运算。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个加数。</dd>
<dt><code>other</code></dt>
<dd>第二个加数。</dd>
</dl>

## 返回值

返回两数之和，`int` 重载返回 `int`，`long` 重载返回 `long`。结果在对应类型取值范围内时与 `+` 完全一致；溢出时不回绕，抛 `ArithmeticException`（消息分别是 `integer overflow` 和 `long overflow`）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `int` 重载的结果超出 `int` 范围 | `ArithmeticException` |
| `long` 重载的结果超出 `long` 范围 | `ArithmeticException` |

## 示例

**正常相加**

<!-- doctest java/lang/Math/MathJob015.java#addExact-basic -->
```java
{
    System.out.println("addExact(1, 2) -> " + Math.addExact(1, 2));
// => addExact(1, 2) -> 3
    System.out.println("addExact(-10, 3) -> " + Math.addExact(-10, 3));
// => addExact(-10, 3) -> -7
    System.out.println("addExact(1L, 2L) -> " + Math.addExact(1L, 2L));
// => addExact(1L, 2L) -> 3
    System.out.println("addExact(Integer.MAX_VALUE, 0) -> " + Math.addExact(Integer.MAX_VALUE, 0));
// => addExact(Integer.MAX_VALUE, 0) -> 2147483647
}
```
<!-- /doctest -->

**溢出抛异常**

<!-- doctest java/lang/Math/MathJob015.java#addExact-overflow -->
```java
{
    try {
        Math.addExact(Integer.MAX_VALUE, 1);
        System.out.println("未抛异常");
// => int 溢出 -> java.lang.ArithmeticException: integer overflow
    } catch (ArithmeticException ex) {
        System.out.println("int 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => long 溢出 -> java.lang.ArithmeticException: long overflow
    }
    try {
        Math.addExact(Long.MAX_VALUE, 1L);
        System.out.println("未抛异常");
// => 溢出边界往下一位 -> 2147483647
    } catch (ArithmeticException ex) {
        System.out.println("long 溢出 -> " + ex.getClass().getName() + ": " + ex.getMessage());
    }
    System.out.println("溢出边界往下一位 -> " + Math.addExact(Integer.MAX_VALUE - 1, 1));
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Math#addExact-int-int, java.lang.Math#addExact-long-long}}

## 参见

- {{Jref java.lang.Math#subtractExact-int-int}} —— 溢出时抛异常的减法
- {{Jref java.lang.Math#multiplyExact-int-int}} —— 溢出时抛异常的乘法
- {{Jref java.lang.Math#toIntExact}} —— 转 `int` 时检查溢出
- [`Math`](../index.md) —— 这个类型的全部成员
