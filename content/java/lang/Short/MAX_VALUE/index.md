---
title: MAX_VALUE
compat: java.lang.Short#MAX_VALUE
---

# MAX_VALUE

```java
public static final short MAX_VALUE
```

## 描述

`Short` 的 **`MAX_VALUE`** 常量保存 `short` 能表示的最大值，即 2<sup>15</sup> - 1，等于 `32767`。

## 字段值

类型 `short`，值为 `32767`。标记为 `static final`，属于类本身，是编译期常量。它与 {{Jref java.lang.Short#MIN_VALUE}} 一起界定了 `short` 的取值范围 `-32768` 到 `32767`。

`short` 的算术会回绕：`MAX_VALUE + 1` 以 `int` 计算得到 `32768`，强转回 `short` 后变成 `MIN_VALUE`，不抛异常。

## 示例

<!-- doctest java/lang/Short/ShortJob046.java#MAX_VALUE-basic -->
```java
System.out.println("Short.MAX_VALUE = " + Short.MAX_VALUE);
// => Short.MAX_VALUE = 32767
short wrappedMax = (short) (Short.MAX_VALUE + 1);
System.out.println("(short) (MAX_VALUE + 1) = " + wrappedMax);
// => (short) (MAX_VALUE + 1) = -32768
System.out.println("回绕后等于 MIN_VALUE: " + (wrappedMax == Short.MIN_VALUE));
// => 回绕后等于 MIN_VALUE: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Short#MAX_VALUE}}

## 参见

- {{Jref java.lang.Short#MIN_VALUE}} —— `short` 的最小值
- {{Jref java.lang.Short#SIZE}} —— 位数
- [`Short`](../index.md) —— 这个类型的全部成员
