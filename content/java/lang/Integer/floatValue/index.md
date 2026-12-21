---
title: floatValue()
compat: java.lang.Integer#floatValue
---

# floatValue()

```java
public float floatValue()
```

## 描述

继承自 `Number`：把数值转 `float`。**`float` 尾数只有 24 位，16777217（2²⁴+1）就存不准了**，会舍入到 16777216——钱数、ID 转成 `float` 必然踩坑。

## 返回值

同一个数值的 `float`，超过 2²⁴ 的部分会被舍入（16777217 变成 1.6777216E7）。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#floatvalue -->
```java
System.out.println("16777217 转 float：" + Integer.valueOf(16777217).floatValue());
// => 16777217 转 float：1.6777216E7
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#floatValue}}
