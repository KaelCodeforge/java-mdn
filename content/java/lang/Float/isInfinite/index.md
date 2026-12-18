---
title: isInfinite()
compat: java.lang.Float#isInfinite
---

# isInfinite()

```java
public boolean isInfinite()
public static boolean isInfinite(float value)
```

## 描述

`Float` 的 **`isInfinite`** 判断一个值是不是无穷大（正无穷大或负无穷大）；有检查包装对象的实例重载，也有直接检查原始 `float` 的静态重载。实例重载等价于对内部的值调用静态重载。`NaN` 不是无穷大，所以两个判断分属不同的方法（见 `isNaN`）。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>静态重载要检查的 <code>float</code> 值。实例重载不接受参数，检查自身包装的值。</dd>
</dl>

## 返回值

两个重载都返回 `boolean`：值是正无穷大或负无穷大时返回 `true`，其他情况（包括有限值和 `NaN`）返回 `false`。

## 示例

**实例方法**

<!-- doctest java/lang/Float/FloatJob033.java#isInfinite-instance -->
```java
System.out.println("new Float(Float.POSITIVE_INFINITY).isInfinite() = "
        + new Float(Float.POSITIVE_INFINITY).isInfinite());
// => new Float(Float.POSITIVE_INFINITY).isInfinite() = true
System.out.println("new Float(Float.NEGATIVE_INFINITY).isInfinite() = "
        + new Float(Float.NEGATIVE_INFINITY).isInfinite());
// => new Float(Float.NEGATIVE_INFINITY).isInfinite() = true
System.out.println("new Float(1.0f).isInfinite() = " + new Float(1.0f).isInfinite());
// => new Float(1.0f).isInfinite() = false
System.out.println("new Float(Float.NaN).isInfinite() = " + new Float(Float.NaN).isInfinite());
// => new Float(Float.NaN).isInfinite() = false
```
<!-- /doctest -->

正、负无穷大返回 `true`；普通有限值和 `NaN` 返回 `false`。

**静态方法**

<!-- doctest java/lang/Float/FloatJob033.java#isInfinite-static -->
```java
System.out.println("Float.isInfinite(Float.POSITIVE_INFINITY) = "
        + Float.isInfinite(Float.POSITIVE_INFINITY));
// => Float.isInfinite(Float.POSITIVE_INFINITY) = true
System.out.println("Float.isInfinite(Float.NEGATIVE_INFINITY) = "
        + Float.isInfinite(Float.NEGATIVE_INFINITY));
// => Float.isInfinite(Float.NEGATIVE_INFINITY) = true
System.out.println("Float.isInfinite(Float.MAX_VALUE) = " + Float.isInfinite(Float.MAX_VALUE));
// => Float.isInfinite(Float.MAX_VALUE) = false
System.out.println("Float.isInfinite(Float.NaN) = " + Float.isInfinite(Float.NaN));
// => Float.isInfinite(Float.NaN) = false
System.out.println("Float.MAX_VALUE * 2 = " + (Float.MAX_VALUE * 2));
// => Float.MAX_VALUE * 2 = Infinity
```
<!-- /doctest -->

`Float.MAX_VALUE` 本身是有限的，乘 2 溢出成无穷大后，`isInfinite` 才返回 `true`。

## 版本兼容性

{{Compat java.lang.Float#isInfinite, java.lang.Float#isInfinite-float}}

## 参见

- {{Jref java.lang.Float#isNaN}}：判断 `NaN`
- {{Jref java.lang.Float#isFinite}}：判断有限值
- {{Jref java.lang.Float#POSITIVE_INFINITY}}：正无穷大常量
- {{Jref java.lang.Float#NEGATIVE_INFINITY}}：负无穷大常量
- [`Float`](../index.md)：这个类型的全部成员
