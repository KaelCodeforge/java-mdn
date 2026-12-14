---
title: stringPropertyNames()
compat: java.util.Properties#stringPropertyNames
generated: true
---

# stringPropertyNames()

`Properties` 的 `stringPropertyNames` 是实例方法，不接收参数，返回 `Set<String>`。

```java
public Set<String> stringPropertyNames()
```

> 规范原文：Returns a set of keys in this property list where the key and its corresponding value are strings, including distinct keys in the default property list if a key of the same name has not already been found from the main properties list. Properties whose key or value is not of type String are omitted. The returned set is not backed by the Properties object. Changes to this Properties are not reflect…

## 返回值

a set of keys in this property list where the key and its corresponding value are strings, including the keys in the default property list

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Properties#stringPropertyNames}}

## 参见

- {{Jref java.util.Properties#getProperty-String}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Properties#list-PrintStream}} —— 同类的方法，放在一起看更清楚
- [`Properties`](../index.md) —— 这个类型的全部成员