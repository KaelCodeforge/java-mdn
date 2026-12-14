---
title: propertyNames()
compat: java.util.Properties#propertyNames
generated: true
---

# propertyNames()

`Properties` 的 `propertyNames` 是实例方法，不接收参数，返回 `Enumeration<?>`。

```java
public Enumeration<?> propertyNames()
```

> 规范原文：Returns an enumeration of all the keys in this property list, including distinct keys in the default property list if a key of the same name has not already been found from the main properties list

## 返回值

an enumeration of all the keys in this property list, including the keys in the default property list

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if any key in this property list is not a string | `ClassCastException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Properties#propertyNames}}

## 参见

- {{Jref java.util.Properties#getProperty-String}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Properties#list-PrintStream}} —— 同类的方法，放在一起看更清楚
- [`Properties`](../index.md) —— 这个类型的全部成员