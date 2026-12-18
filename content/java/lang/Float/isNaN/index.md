---
title: isNaN()
compat: java.lang.Float#isNaN
---

# isNaN()

```java
public boolean isNaN()
public static boolean isNaN(float value)
```

## 描述

`Float` 的 **`isNaN`** 判断一个值是不是 Not-a-Number（`NaN`）；有检查包装对象的实例重载，也有直接检查原始 `float` 的静态重载。`NaN` 与任何值都不相等，连 `NaN == NaN` 也是 `false`，所以判断 `NaN` 必须用它（或 `Float.isNaN`），不能拿 `Float.NaN` 做等值比较。`0.0f / 0.0f` 这类无效运算的结果也是 `NaN`。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>静态重载要检查的 <code>float</code> 值。实例重载不接受参数，检查自身包装的值。</dd>
</dl>

## 返回值

两个重载都返回 `boolean`：值是 `NaN` 时返回 `true`，其他情况（有限值和正、负无穷大）返回 `false`。

## 示例

**实例方法**

<!-- doctest java/lang/Float/FloatJob033.java#isNaN-instance -->
```java
System.out.println("new Float(Float.NaN).isNaN() = " + new Float(Float.NaN).isNaN());
// => new Float(Float.NaN).isNaN() = true
System.out.println("new Float(\"NaN\").isNaN() = " + new Float("NaN").isNaN());
// => new Float("NaN").isNaN() = true
System.out.println("new Float(1.0f).isNaN() = " + new Float(1.0f).isNaN());
// => new Float(1.0f).isNaN() = false
System.out.println("new Float(Float.POSITIVE_INFINITY).isNaN() = "
        + new Float(Float.POSITIVE_INFINITY).isNaN());
// => new Float(Float.POSITIVE_INFINITY).isNaN() = false
```
<!-- /doctest -->

`new Float(Float.NaN)` 和 `new Float("NaN")` 都判断为 `NaN`；有限值与无穷大不是 `NaN`。

**静态方法**

<!-- doctest java/lang/Float/FloatJob033.java#isNaN-static -->
```java
System.out.println("Float.isNaN(Float.NaN) = " + Float.isNaN(Float.NaN));
// => Float.isNaN(Float.NaN) = true
System.out.println("Float.isNaN(0.0f / 0.0f) = " + Float.isNaN(0.0f / 0.0f));
// => Float.isNaN(0.0f / 0.0f) = true
System.out.println("Float.isNaN(Float.POSITIVE_INFINITY) = "
        + Float.isNaN(Float.POSITIVE_INFINITY));
// => Float.isNaN(Float.POSITIVE_INFINITY) = false
System.out.println("NaN == NaN -> " + (Float.NaN == Float.NaN));
// => NaN == NaN -> false
```
<!-- /doctest -->

`0.0f / 0.0f` 产生 `NaN`，`Float.isNaN` 返回 `true`；而 `Float.NaN == Float.NaN` 永远是 `false`。

## 版本兼容性

{{Compat java.lang.Float#isNaN, java.lang.Float#isNaN-float}}

## 参见

- {{Jref java.lang.Float#isInfinite}}：判断无穷大
- {{Jref java.lang.Float#isFinite}}：判断有限值
- {{Jref java.lang.Float#NaN}}：`NaN` 常量
- [`Float`](../index.md)：这个类型的全部成员
