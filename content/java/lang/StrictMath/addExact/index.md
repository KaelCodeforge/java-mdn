---
title: addExact()
compat: java.lang.StrictMath#addExact
---

# addExact()

```java
public static int addExact(int value, int other)
public static long addExact(long value, long other)
```

## 描述

`StrictMath.addExact` 返回两个参数之和；结果超出 `int` 或 `long` 的表示范围时抛 `ArithmeticException`，而不是像 `+` 那样静默回绕。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个加数。</dd>
<dt><code>other</code></dt>
<dd>第二个加数。</dd>
</dl>

## 返回值

返回两数之和，类型与参数一致（`int` 重载返回 `int`，`long` 重载返回 `long`）。结果能装进对应类型时精确返回；溢出时不返回，直接抛异常。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `int` 重载的结果溢出 `int` | `ArithmeticException` |
| `long` 重载的结果溢出 `long` | `ArithmeticException` |

## 示例

**正常求和**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#addExact-basic -->
```java
System.out.println("addExact(2, 3)   -> " + StrictMath.addExact(2, 3));
// => addExact(2, 3)   -> 5
System.out.println("addExact(2L, 3L) -> " + StrictMath.addExact(2L, 3L));
// => addExact(2L, 3L) -> 5
System.out.println("addExact(Integer.MAX_VALUE, 0) -> " + StrictMath.addExact(Integer.MAX_VALUE, 0));
// => addExact(Integer.MAX_VALUE, 0) -> 2147483647
```
<!-- /doctest -->

**溢出时抛异常**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#addExact-overflow -->
```java
try {
    StrictMath.addExact(Integer.MAX_VALUE, 1);
} catch (ArithmeticException ex) {
    System.out.println("addExact(Integer.MAX_VALUE, 1) -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => addExact(Integer.MAX_VALUE, 1) -> java.lang.ArithmeticException: integer overflow
}
try {
    StrictMath.addExact(Long.MAX_VALUE, 1L);
} catch (ArithmeticException ex) {
    System.out.println("addExact(Long.MAX_VALUE, 1L)    -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => addExact(Long.MAX_VALUE, 1L)    -> java.lang.ArithmeticException: long overflow
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#addExact-int-int, java.lang.StrictMath#addExact-long-long}}

## 参见

- {{Jref java.lang.StrictMath#subtractExact}} —— 带溢出检查的减法
- {{Jref java.lang.StrictMath#multiplyExact}} —— 带溢出检查的乘法
- {{Jref java.lang.StrictMath#abs}} —— 绝对值
- [`StrictMath`](../index.md) —— 这个类型的全部成员
