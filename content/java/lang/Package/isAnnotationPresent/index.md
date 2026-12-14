---
title: isAnnotationPresent()
compat: java.lang.Package#isAnnotationPresent
generated: true
---

# isAnnotationPresent()

`Package` 的 `isAnnotationPresent` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean isAnnotationPresent(java.lang.Class<? extends java.lang.annotation.Annotation>)
```

## 返回值

返回 `boolean`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Package#isAnnotationPresent}}

## 参见

- {{Jref java.lang.Package#getAnnotation}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Package#getAnnotations}} —— 同类的方法，放在一起看更清楚
- [`Package`](../index.md) —— 这个类型的全部成员