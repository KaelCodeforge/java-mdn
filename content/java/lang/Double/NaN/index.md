---
title: NaN
compat: java.lang.Double#NaN
---

# NaN

```java
public static final double NaN
```

## 描述

`Double.NaN` 是 `double` 类型的 **Not-a-Number（非数）**常量，等于 `0.0d / 0.0`，其位模式等价于 `Double.longBitsToDouble(0x7ff8000000000000L)` 得到的值。

`NaN` 出现在没有实数结果的浮点运算中，例如 `0.0 / 0.0`、`Math.sqrt(-1)`。它的关键规则：

- `NaN == NaN` 的结果是 **`false`**，连和它自己都不相等。因此判断一个值是不是 `NaN` 必须用 `Double.isNaN(x)`（或 `Double.valueOf(x).isNaN()`），不能用 `x == Double.NaN`。
- `NaN` 参与的算术运算结果通常仍是 `NaN`；与任何数做大小比较（`<`、`>`）也都是 `false`。
- 需要把 `NaN` 当作普通值排序或放进集合时，`Double.compare` / `compareTo` / `equals` 有专门规定：`NaN` 被视为等于自身且大于其他所有 `double` 值。

## 字段值

类型 `double`，`static final`，值为 `NaN`（位模式 `0x7ff8000000000000L`）。

## 示例

<!-- doctest java/lang/Double/DoubleJob31.java#field-nan -->
```java
System.out.println("Double.NaN = " + Double.NaN);
// => Double.NaN = NaN
System.out.println("NaN == NaN: " + (Double.NaN == Double.NaN));
// => NaN == NaN: false
System.out.println("Double.isNaN(Double.NaN): " + Double.isNaN(Double.NaN));
// => Double.isNaN(Double.NaN): true
System.out.println("0.0d / 0.0 是 NaN: " + Double.isNaN(0.0d / 0.0));
// => 0.0d / 0.0 是 NaN: true
System.out.println("等于 longBitsToDouble(0x7ff8000000000000L) 的结果: "
        + Double.isNaN(Double.longBitsToDouble(0x7ff8000000000000L)));
// => 等于 longBitsToDouble(0x7ff8000000000000L) 的结果: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Double#NaN}}

## 参见

- {{Jref java.lang.Double#isNaN}}：判断是否为 `NaN`
- {{Jref java.lang.Double#POSITIVE_INFINITY}} / {{Jref java.lang.Double#NEGATIVE_INFINITY}}：无穷常量
- {{Jref java.lang.Double#compare}}：能正确处理 `NaN` 的比较方法
- {{Jref java.lang.Double#doubleToLongBits}}：`NaN` 的规范化位表示
- [`Double`](../index.md) —— 这个类型的全部成员
