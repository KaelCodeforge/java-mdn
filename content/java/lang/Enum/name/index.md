---
title: name()
compat: java.lang.Enum#name
generated: true
---

# name()

`Enum` 的 `name` 是实例方法，不接收参数，返回 `String`。

```java
public String name()
```

> 规范原文：The name of this enum constant, as declared in the enum declaration. Most programmers should use the #toString method rather than accessing this field

## 返回值

返回 `String`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Enum#name}}

## 参见

- {{Jref java.lang.Enum#compareTo}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Enum#equals}} —— 同类的方法，放在一起看更清楚
- [`Enum`](../index.md) —— 这个类型的全部成员