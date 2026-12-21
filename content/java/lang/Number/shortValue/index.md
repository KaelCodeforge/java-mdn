---
title: shortValue()
compat: java.lang.Number#shortValue
---

# shortValue()

```java
public short shortValue()
```

## 描述

`Number` 的 **`shortValue()`** 返回此数值转换为 `short` 后的值，转换过程可能涉及舍入或截断。

`Number` 给出的默认实现等价于 `(short) intValue()`：先通过 [`intValue()`](../intValue/index.md) 取整为 `int`，再截成低 16 位的有符号数。结果范围固定是 `-32768` 到 `32767`，超出范围的值按补码回绕。具体子类可以重写本方法。

## 返回值

返回 `short`，即此对象表示的数值转换为 `short` 类型后的结果。默认实现下：

| 原数值 | `intValue()` | `shortValue()` |
|---|---|---|
| `7` | `7` | `7` |
| `300` | `300` | `300` |
| `70000.5` | `70000` | `4464`（回绕） |
| `-1` | `-1` | `-1` |

## 示例

**默认实现先取整再收窄到 16 位**

<!-- doctest java/lang/Number/NumberJob080.java#shortValue-basic -->
```java
Number s = Short.valueOf((short) 7);
System.out.println("Short(7).shortValue() = " + s.shortValue());
// => Short(7).shortValue() = 7
System.out.println("Wrapped(300).shortValue() = " + new Wrapped(300).shortValue());
// => Wrapped(300).shortValue() = 300
Truncating st = new Truncating(70000.5);
System.out.println("Truncating(70000.5): intValue=" + st.intValue() + ", shortValue=" + st.shortValue());
// => Truncating(70000.5): intValue=70000, shortValue=4464
System.out.println("Wrapped(-1).shortValue() = " + new Wrapped(-1).shortValue());
// => Wrapped(-1).shortValue() = -1
```
<!-- /doctest -->

`Wrapped(300)` 没有重写 `shortValue`，走默认的 `(short) intValue()`，300 仍在 `short` 范围内所以原样返回；`Truncating(70000.5)` 先取整为 70000，再截成低 16 位得到 4464。

## 版本兼容性

{{Compat java.lang.Number#shortValue}}

## 参见

- {{Jref java.lang.Number#byteValue}} —— 同样基于 `intValue()` 收窄到 `byte`
- {{Jref java.lang.Number#intValue}} —— 默认实现的来源
- [`Number`](../index.md) —— 这个类型的全部成员
