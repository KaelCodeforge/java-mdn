---
title: hashCode()
compat: java.lang.Double#hashCode
---

# hashCode()

```java
public int hashCode()
public static int hashCode(double value)
```

## 描述

`hashCode` 有两个重载：实例方法 `hashCode()` 返回这个 `Double` 对象的哈希码；静态方法 `hashCode(double value)` 直接为一个 `double` 值计算哈希码，结果与 `Double.valueOf(value).hashCode()` 兼容。

实例方法的算法是：取该对象 `doubleValue()` 经 `doubleToLongBits(double)` 得到的 `long` 位表示 `v`，把它的高 32 位与低 32 位做异或：

```java
(int)(v ^ (v >>> 32))
```

也就是说，静态重载就是这一公式的封装：`long bits = doubleToLongBits(value); return (int)(bits ^ (bits >>> 32));`。

由于依赖 `doubleToLongBits`，哈希码与 `equals` 保持一致：`NaN` 得到确定的哈希（`Double.NaN` 与任何位模式不同的 `NaN` 对象哈希相同），而 `0.0` 与 `-0.0` 被 `equals` 判为不等，它们的哈希码也不同。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要计算哈希码的 <code>double</code> 值（仅静态重载 <code>hashCode(double)</code> 有参数）。</dd>
</dl>

## 返回值

- 实例方法 `hashCode()`：返回这个对象的哈希码值。
- 静态方法 `hashCode(double value)`：返回该 `double` 值的哈希码，与 `Double.valueOf(value).hashCode()` 相同。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#hashCode-basic -->
```java
Double one3 = new Double(1.0);
System.out.println("new Double(1.0).hashCode() = " + one3.hashCode());
// => new Double(1.0).hashCode() = 1072693248
System.out.println("Double.hashCode(1.0) = " + Double.hashCode(1.0));
// => Double.hashCode(1.0) = 1072693248
System.out.println("两者相等 = " + (one3.hashCode() == Double.hashCode(1.0)));
// => 两者相等 = true
long bits = Double.doubleToLongBits(1.0);
System.out.println("(int)(bits ^ (bits >>> 32)) = " + (int) (bits ^ (bits >>> 32)));
// => (int)(bits ^ (bits >>> 32)) = 1072693248
```
<!-- /doctest -->

`0.0`、`-0.0`、`NaN` 与无穷的哈希码：

<!-- doctest java/lang/Double/DoubleJob31.java#hashCode-special -->
```java
System.out.println("Double.hashCode(0.0) = " + Double.hashCode(0.0));
// => Double.hashCode(0.0) = 0
System.out.println("Double.hashCode(-0.0) = " + Double.hashCode(-0.0));
// => Double.hashCode(-0.0) = -2147483648
System.out.println("Double.hashCode(Double.NaN) = " + Double.hashCode(Double.NaN));
// => Double.hashCode(Double.NaN) = 2146959360
System.out.println("Double.hashCode(Double.POSITIVE_INFINITY) = " + Double.hashCode(Double.POSITIVE_INFINITY));
// => Double.hashCode(Double.POSITIVE_INFINITY) = 2146435072
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#hashCode, java.lang.Double#hashCode-double}}

## 参见

- {{Jref java.lang.Double#equals}}：与哈希码配套的相等判断
- {{Jref java.lang.Double#doubleToLongBits}}：哈希码计算所用的位表示
- [`Double`](../index.md) —— 这个类型的全部成员
