---
title: getDeclaredAnnotationsByType()
compat: java.lang.Package#getDeclaredAnnotationsByType
generated: true
---

# getDeclaredAnnotationsByType()

`Package` 的 `getDeclaredAnnotationsByType` 是实例方法，接收 1 个参数，返回 `A[]`。

```java
public A[] getDeclaredAnnotationsByType(Class<A> annotationClass)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>annotationClass</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `A[]`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| javadoc 只列了类型，没写条件 | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.lang.Package#getDeclaredAnnotationsByType}}

## 参见

- {{Jref java.lang.Package#getAnnotation}} —— 同类的方法，放在一起看更清楚
- {{Jref java.lang.Package#getAnnotations}} —— 同类的方法，放在一起看更清楚
- [`Package`](../index.md) —— 这个类型的全部成员