---
title: remove()
compat: java.util.Deque#remove
generated: true
---

# remove()

删掉头部（空则抛异常），或删掉第一个匹配的元素

`Deque` 的 `remove` 是实例方法，不接收参数，返回 `E`，共 2 个重载。

```java
public abstract E remove()
public abstract boolean remove(Object obj)
```

## 参数

*参数名取自 JDK 源码；javadoc 没写每个参数的说明。*

<dl class="api-list">
<dt><code>obj</code></dt>
<dd>javadoc 里没有这个参数的说明。</dd>
</dl>

## 返回值

返回 `E`。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Deque#remove, java.util.Deque#remove-Object}}

## 参见

- {{Jref java.util.Deque#add}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Deque#addFirst}} —— 同类的方法，放在一起看更清楚
- [`Deque`](../index.md) —— 这个类型的全部成员