---
title: byteValue()
compat: java.lang.Number#byteValue
---

# byteValue()

```java
public byte byteValue()
```

## 描述

`Number` 的 **`byteValue()`** 返回此数值转换为 `byte` 后的值，转换过程可能涉及舍入或截断。

`Number` 给出的默认实现等价于 `(byte) intValue()`：先通过 [`intValue()`](../intValue/index.md) 得到 `int`，再截成低 8 位的有符号数。因此结果范围固定是 `-128` 到 `127`，超出范围的值会按补码回绕。具体子类可以重写本方法以提供符合自身语义的转换。

## 返回值

返回 `byte`，即此对象表示的数值转换为 `byte` 类型后的结果。默认实现下：

| 原数值 | `intValue()` | `byteValue()` |
|---|---|---|
| `127` | `127` | `127` |
| `200` | `200` | `-56`（低 8 位回绕） |
| `300.9` | `300` | `44` |
| `-1` | `-1` | `-1` |

## 示例

**截断、回绕与负值**

<!-- doctest java/lang/Number/NumberJob080.java#byteValue-basic -->
```java
Number small = Integer.valueOf(127);
System.out.println("127.byteValue() = " + small.byteValue());
// => 127.byteValue() = 127
System.out.println("Wrapped(200).byteValue() = " + new Wrapped(200).byteValue());
// => Wrapped(200).byteValue() = -56
Truncating t = new Truncating(300.9);
System.out.println("Truncating(300.9): intValue=" + t.intValue() + ", byteValue=" + t.byteValue());
// => Truncating(300.9): intValue=300, byteValue=44
System.out.println("Wrapped(-1).byteValue() = " + new Wrapped(-1).byteValue());
// => Wrapped(-1).byteValue() = -1
```
<!-- /doctest -->

`Wrapped(200)` 没有重写 `byteValue`，于是走 `Number` 的默认实现 `(byte) intValue()`，200 截成低 8 位得到 -56；`Truncating(300.9)` 先取整成 300 再收窄，得到 44。

## 版本兼容性

{{Compat java.lang.Number#byteValue}}

## 参见

- {{Jref java.lang.Number#shortValue}} —— 同样基于 `intValue()` 收窄到 `short`
- {{Jref java.lang.Number#intValue}} —— 默认实现的来源
- [`Number`](../index.md) —— 这个类型的全部成员
