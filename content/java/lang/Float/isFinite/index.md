---
title: isFinite()
compat: java.lang.Float#isFinite
---

# isFinite()

```java
public static boolean isFinite(float value)
```

## 描述

`Float` 的静态方法 **`isFinite(float)`** 判断参数是不是有限浮点值：既不是 `NaN`，也不是正、负无穷大时返回 `true`。有限值包括 `0.0f`、`-0.0f`、次正规数（如 `Float.MIN_VALUE`）以及 `Float.MAX_VALUE`；实现上等价于比较绝对值不超过 `Float.MAX_VALUE`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要检查的 <code>float</code> 值。</dd>
</dl>

## 返回值

返回 `boolean`：参数是有限浮点值时返回 `true`；参数为 `NaN`、`Float.POSITIVE_INFINITY` 或 `Float.NEGATIVE_INFINITY` 时返回 `false`。

## 示例

**有限值返回 true**

<!-- doctest java/lang/Float/FloatJob033.java#isFinite-basic -->
```java
System.out.println("Float.isFinite(1.5f) = " + Float.isFinite(1.5f));
// => Float.isFinite(1.5f) = true
System.out.println("Float.isFinite(0.0f) = " + Float.isFinite(0.0f));
// => Float.isFinite(0.0f) = true
System.out.println("Float.isFinite(-0.0f) = " + Float.isFinite(-0.0f));
// => Float.isFinite(-0.0f) = true
System.out.println("Float.isFinite(Float.MIN_VALUE) = " + Float.isFinite(Float.MIN_VALUE));
// => Float.isFinite(Float.MIN_VALUE) = true
System.out.println("Float.isFinite(Float.MAX_VALUE) = " + Float.isFinite(Float.MAX_VALUE));
// => Float.isFinite(Float.MAX_VALUE) = true
```
<!-- /doctest -->

零、负零、最小正数和最大有限值都是有限值。

**NaN 与无穷大返回 false**

<!-- doctest java/lang/Float/FloatJob033.java#isFinite-special -->
```java
System.out.println("NaN -> " + Float.isFinite(Float.NaN));
// => NaN -> false
System.out.println("POSITIVE_INFINITY -> " + Float.isFinite(Float.POSITIVE_INFINITY));
// => POSITIVE_INFINITY -> false
System.out.println("NEGATIVE_INFINITY -> " + Float.isFinite(Float.NEGATIVE_INFINITY));
// => NEGATIVE_INFINITY -> false
System.out.println("Float.MAX_VALUE * 2 -> " + Float.isFinite(Float.MAX_VALUE * 2));
// => Float.MAX_VALUE * 2 -> false
```
<!-- /doctest -->

`Float.MAX_VALUE * 2` 溢出成无穷大，同样返回 `false`。

## 版本兼容性

{{Compat java.lang.Float#isFinite}}

## 参见

- {{Jref java.lang.Float#isInfinite}}：判断是不是无穷大
- {{Jref java.lang.Float#isNaN}}：判断是不是 `NaN`
- {{Jref java.lang.Float#MAX_VALUE}}：有限值的上界
- [`Float`](../index.md)：这个类型的全部成员
