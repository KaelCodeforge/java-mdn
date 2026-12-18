---
title: ceil()
compat: java.lang.StrictMath#ceil
---

# ceil()

```java
public static double ceil(double value)
```

## 描述

`StrictMath.ceil` 返回不小于参数的最小 `double` 值，且该值等于某个数学整数，也就是向上取整。

结果是 `double` 而不是整数类型：`ceil(1.2)` 得 `2.0`，保留浮点形式。注意 `StrictMath.ceil(x)` 恰好等于 `-StrictMath.floor(-x)`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要向上取整的 <code>double</code> 值。</dd>
</dl>

## 返回值

返回 `double`，不小于参数的最小整数值。特殊情况：

| `value` | 结果 |
|---|---|
| 已经是数学整数 | 原样返回 |
| `NaN`、无穷、正零或负零 | 原样返回 |
| 大于 `-1.0` 且小于 `0` | 负零 `-0.0` |

## 示例

**基本用法**

<!-- doctest java/lang/StrictMath/StrictMathJob019.java#ceil-basic -->
```java
System.out.println("ceil(1.2)   -> " + StrictMath.ceil(1.2));
// => ceil(1.2)   -> 2.0
System.out.println("ceil(-1.2)  -> " + StrictMath.ceil(-1.2));
// => ceil(-1.2)  -> -1.0
System.out.println("ceil(3.0)   -> " + StrictMath.ceil(3.0));
// => ceil(3.0)   -> 3.0
System.out.println("ceil(-0.5)  -> " + StrictMath.ceil(-0.5));
// => ceil(-0.5)  -> -0.0
System.out.println("ceil(Double.NaN) -> " + StrictMath.ceil(Double.NaN));
// => ceil(Double.NaN) -> NaN
```
<!-- /doctest -->

`ceil(-0.5)` 得到的是 `-0.0` 而不是 `0.0`，这是该方法的特殊值规定。

## 版本兼容性

{{Compat java.lang.StrictMath#ceil}}

## 参见

- {{Jref java.lang.StrictMath#floor}} —— 向下取整
- {{Jref java.lang.StrictMath#rint}} —— 四舍六入五取偶到最近的整数
- {{Jref java.lang.StrictMath#round}} —— 舍入到 int 或 long
- [`StrictMath`](../index.md) —— 这个类型的全部成员
