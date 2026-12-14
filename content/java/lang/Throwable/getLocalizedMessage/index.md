---
title: getLocalizedMessage()
compat: java.lang.Throwable#getLocalizedMessage
generated: true
---

# getLocalizedMessage()

`Throwable` 的 `getLocalizedMessage` 是实例方法，不接收参数，返回 `String`。

```java
public String getLocalizedMessage()
```

> 规范原文：Creates a localized description of this throwable. Subclasses may override this method in order to produce a locale-specific message. For subclasses that do not override this method, the default implementation returns the same result as getMessage()

## 返回值

The localized description of this throwable

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Throwable#getLocalizedMessage}}

## 参见

- {{Jref java.lang.Throwable#addSuppressed}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Throwable#fillInStackTrace}} —— 同类的方法，放在一起看更清楚
- [`Throwable`](../index.md) —— 这个类型的全部成员