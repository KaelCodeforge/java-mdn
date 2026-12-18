---
title: doubleValue()
compat: java.lang.Integer#doubleValue
---

# doubleValue()

```java
public double doubleValue()
```

## 描述

继承自 `Number`：把数值放大成 `double`。`double` 有 53 位尾数，**任何 `int` 都能精确表示**——这是 8 个窄化方法里唯一「无损」的方向。

## 返回值

同一个数值的 `double`，任何 `int` 都能精确表示，不损失精度。

## 示例

<!-- doctest java/lang/Integer/IntegerBasics.java#doublevalue -->
```java
System.out.println("16777217 转 double 仍然精确：" + Integer.valueOf(16777217).doubleValue());
// => 16777217 转 double 仍然精确：1.6777217E7
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Integer#doubleValue}}
