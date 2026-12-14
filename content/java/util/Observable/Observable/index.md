---
title: Observable(...)
compat: java.util.Observable#Observable
generated: true
---

# Observable(...)

`Observable` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public Observable()
```

> 规范原文：This class represents an observable object, or "data" in the model-view paradigm. It can be subclassed to represent an object that the application wants to have observed. An observable object can have one or more observers. An observer may be any object that implements interface Observer. After an observable instance changes, an application calling the Observable's notifyObservers method causes al…

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Observable#Observable}}

## 参见

- {{Jref java.util.Observable#addObserver}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Observable#countObservers}} —— 同类的方法，放在一起看更清楚
- [`Observable`](../index.md) —— 这个类型的全部成员