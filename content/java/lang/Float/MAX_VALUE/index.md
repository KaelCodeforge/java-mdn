---
title: MAX_VALUE
compat: java.lang.Float#MAX_VALUE
---

# MAX_VALUE

```java
public static final float MAX_VALUE
```

## 描述

`Float.MAX_VALUE` 是 `float` 类型能表示的**最大正有限值**，数学上等于 `(2 - 2^-23) · 2^127`，十进制约为 `3.4028235E38`。

它等于十六进制浮点字面量 `0x1.fffffeP+127f`，也等于 `Float.intBitsToFloat(0x7f7fffff)`。注意它是有限值：再往上就会溢出为正无穷 `Float.POSITIVE_INFINITY`，例如 `Float.MAX_VALUE * 2` 得到 `Infinity`。

## 字段值

类型 `float`，`static final`，值为 `3.4028235E38`（`0x1.fffffeP+127f`，位模式 `0x7f7fffff`）。

## 示例

<!-- doctest java/lang/Float/FloatJob32.java#field-MAX_VALUE -->
```java
System.out.println("Float.MAX_VALUE = " + Float.MAX_VALUE);
// => Float.MAX_VALUE = 3.4028235E38
System.out.println("等于十六进制字面量 0x1.fffffeP+127f: " + (Float.MAX_VALUE == 0x1.fffffeP+127f));
// => 等于十六进制字面量 0x1.fffffeP+127f: true
System.out.println("等于 intBitsToFloat(0x7f7fffff): "
        + (Float.MAX_VALUE == Float.intBitsToFloat(0x7f7fffff)));
// => 等于 intBitsToFloat(0x7f7fffff): true
System.out.println("乘以 2 = " + (Float.MAX_VALUE * 2));
// => 乘以 2 = Infinity
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Float#MAX_VALUE}}

## 参见

- {{Jref java.lang.Float#MIN_VALUE}}：最小的正非零值
- {{Jref java.lang.Float#POSITIVE_INFINITY}}：溢出后的结果
- {{Jref java.lang.Float#MAX_EXPONENT}}：最大有限值的指数
- {{Jref java.lang.Float#MIN_NORMAL}}：最小的正规格化值
- [`Float`](../index.md) —— 这个类型的全部成员
