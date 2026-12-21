---
title: longValue()
compat: java.lang.Integer#longValue
---

# longValue()

```java
public long longValue()
```

## 描述

继承自 `Number`：**符号扩展**成 `long`。`long` 能装下所有 `int`，方向无损；负数扩展后高 32 位全是 1。

## 返回值

符号扩展后的 `long`，数值与原 `int` 相同（负数的高 32 位全是 1）。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#longvalue -->
```java
System.out.println("-1 符号扩展成 long：" + Integer.valueOf(-1).longValue());
// => -1 符号扩展成 long：-1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#longValue}}
