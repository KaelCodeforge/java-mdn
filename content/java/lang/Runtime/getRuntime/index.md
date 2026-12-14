---
title: getRuntime()
compat: java.lang.Runtime#getRuntime
generated: true
---

# getRuntime()

`Runtime` 的 `getRuntime` 是静态方法，不接收参数，返回 `Runtime`。

```java
public static Runtime getRuntime()
```

> 规范原文：Every Java application has a single instance of class Runtime that allows the application to interface with the environment in which the application is running. The current runtime can be obtained from the getRuntime method. An application cannot create its own instance of this class

## 返回值

返回 `Runtime`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Runtime#getRuntime}}

## 参见

- {{Jref java.lang.Runtime#addShutdownHook}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Runtime#availableProcessors}} —— 同类的方法，放在一起看更清楚
- [`Runtime`](../index.md) —— 这个类型的全部成员