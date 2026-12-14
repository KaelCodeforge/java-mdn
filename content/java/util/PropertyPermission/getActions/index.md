---
title: getActions()
compat: java.util.PropertyPermission#getActions
generated: true
---

# getActions()

`PropertyPermission` 的 `getActions` 是实例方法，不接收参数，返回 `String`。

```java
public String getActions()
```

> 规范原文：Returns the "canonical string representation" of the actions. That is, this method always returns present actions in the following order: read, write. For example, if this PropertyPermission object allows both write and read actions, a call to getActions will return the string "read,write"

## 返回值

the canonical string representation of the actions

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.PropertyPermission#getActions}}

## 参见

- {{Jref java.util.PropertyPermission#equals}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.PropertyPermission#hashCode}} —— 同类的方法，放在一起看更清楚
- [`PropertyPermission`](../index.md) —— 这个类型的全部成员