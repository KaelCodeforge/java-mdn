---
title: longValue()
compat: java.lang.Long#longValue
---

# longValue()

```java
public long longValue()
```

## 描述

返回这个 `Long` 对象包装的原始 `long` 值，是 `Number` 抽象方法的实现，不会做任何转换或截断。

## 返回值

返回 `long`，就是构造或装箱时传入的那个值本身，包括 `Long.MIN_VALUE`、`Long.MAX_VALUE` 等边界值。

## 示例

<!-- doctest java/lang/Long/LongJob24.java#longValue-basic -->
```java
Long boxed = Long.valueOf(42L);
Long minBoxed = Long.valueOf(Long.MIN_VALUE);
System.out.println("boxed.longValue() = " + boxed.longValue());
// => boxed.longValue() = 42
System.out.println("boxed.longValue() + 1 = " + (boxed.longValue() + 1));
// => boxed.longValue() + 1 = 43
System.out.println("minBoxed.longValue() == Long.MIN_VALUE: " + (minBoxed.longValue() == Long.MIN_VALUE));
// => minBoxed.longValue() == Long.MIN_VALUE: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Long#longValue}}

## 参见

- {{Jref java.lang.Long#intValue}}：窄化为 `int`
- {{Jref java.lang.Long#doubleValue}}：转为 `double`
- {{Jref java.lang.Long#valueOf-long}}：基本类型装箱成 `Long`
- [`Long`](../index.md)：这个类型的全部成员
