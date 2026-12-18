---
title: max()
compat: java.lang.Float#max
---

# max()

```java
public static float max(float value, float other)
```

## 描述

`Float` 的静态方法 **`max(float, float)`** 返回两个 `float` 值中较大的一个，行为与调用 `Math.max(float, float)` 相同。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>第一个操作数。</dd>
<dt><code>other</code></dt>
<dd>第二个操作数。</dd>
</dl>

## 返回值

返回 `value` 与 `other` 中较大的那个 `float`。特殊值规则与 `Math.max` 一致：

- 任一参数为 `NaN` 时结果为 `NaN`；
- `-0.0f` 严格小于 `0.0f`，所以 `max(-0.0f, 0.0f)` 返回正零 `0.0f`；
- 两个参数相等时返回该值。

## 示例

**基本比较**

<!-- doctest java/lang/Float/FloatJob033.java#max-basic -->
```java
System.out.println("Float.max(1.5f, 2.5f) = " + Float.max(1.5f, 2.5f));
// => Float.max(1.5f, 2.5f) = 2.5
System.out.println("Float.max(-1.5f, -2.5f) = " + Float.max(-1.5f, -2.5f));
// => Float.max(-1.5f, -2.5f) = -1.5
System.out.println("Float.max(3.0f, 3.0f) = " + Float.max(3.0f, 3.0f));
// => Float.max(3.0f, 3.0f) = 3.0
```
<!-- /doctest -->

**NaN 与正负零**

<!-- doctest java/lang/Float/FloatJob033.java#max-special -->
```java
System.out.println("Float.max(Float.NaN, 1.0f) = " + Float.max(Float.NaN, 1.0f));
// => Float.max(Float.NaN, 1.0f) = NaN
System.out.println("Float.max(1.0f, Float.NaN) = " + Float.max(1.0f, Float.NaN));
// => Float.max(1.0f, Float.NaN) = NaN
System.out.println("Float.max(-0.0f, 0.0f) = " + Float.max(-0.0f, 0.0f));
// => Float.max(-0.0f, 0.0f) = 0.0
System.out.println("Float.max(-0.0f, 0.0f) 的符号: 1.0f / 结果 = "
        + (1.0f / Float.max(-0.0f, 0.0f)));
// => Float.max(-0.0f, 0.0f) 的符号: 1.0f / 结果 = Infinity
```
<!-- /doctest -->

`NaN` 参与比较时结果仍是 `NaN`（与数值比较运算符不同）；正零比负零大，可以用 `1.0f / 结果` 是正无穷大来确认返回的是正零。

## 版本兼容性

{{Compat java.lang.Float#max}}

## 参见

- {{Jref java.lang.Float#min}}：取较小值
- {{Jref java.lang.Float#compare}}：完整的三路比较，包括 `NaN` 与正负零的顺序
- {{Jref java.lang.Float#sum}}：把两个值相加
- [`Float`](../index.md)：这个类型的全部成员
