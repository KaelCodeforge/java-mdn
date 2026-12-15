---
title: containsAll()
compat: java.util.Vector#containsAll
generated: true
---

# containsAll()

`Vector` 的 `containsAll` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean containsAll(java.util.Collection<?> collection)
```

> 规范原文：Returns true if this Vector contains all of the elements in the specified Collection

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>a collection whose elements will be tested for containment in this Vector</dd>
</dl>

## 返回值

true if this Vector contains all of the elements in the specified collection

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if the specified collection is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Vector#containsAll}}

## 参见

- {{Jref java.util.Vector#add-T}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Vector#addAll-Collection}} —— 同类的方法，放在一起看更清楚
- [`Vector`](../index.md) —— 这个类型的全部成员