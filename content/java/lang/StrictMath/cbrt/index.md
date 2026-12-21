---
title: cbrt()
compat: java.lang.StrictMath#cbrt
---

# cbrt()

```java
public static double cbrt(double value)
```

## 描述

`StrictMath.cbrt` 返回一个 `double` 值的立方根。

与平方根 {{Jref java.lang.StrictMath#sqrt}} 只接受非负数不同，立方根对所有实数都有定义：对正的有限值 `x`，`cbrt(-x) == -cbrt(x)`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要求立方根的值，可以为负。</dd>
</dl>

## 返回值

返回 `double`，`value` 的立方根。特殊情况：

| `value` | 结果 |
|---|---|
| `NaN` | `NaN` |
| 无穷 | 同号的无穷 |
| 零 | 与参数同号的零 |

## 示例

**正数、负数与特殊值**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#cbrt-basic -->
```java
System.out.println("cbrt(27.0)  -> " + StrictMath.cbrt(27.0));
// => cbrt(27.0)  -> 3.0
System.out.println("cbrt(-27.0) -> " + StrictMath.cbrt(-27.0));
// => cbrt(-27.0) -> -3.0
System.out.println("cbrt(0.0)   -> " + StrictMath.cbrt(0.0));
// => cbrt(0.0)   -> 0.0
System.out.println("cbrt(-0.0)  -> " + StrictMath.cbrt(-0.0));
// => cbrt(-0.0)  -> -0.0
System.out.println("cbrt(Double.NaN) -> " + StrictMath.cbrt(Double.NaN));
// => cbrt(Double.NaN) -> NaN
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StrictMath#cbrt}}

## 参见

- {{Jref java.lang.StrictMath#sqrt}} —— 平方根
- {{Jref java.lang.StrictMath#pow}} —— 一般的幂运算
- {{Jref java.lang.StrictMath#abs}} —— 绝对值
- [`StrictMath`](../index.md) —— 这个类型的全部成员
