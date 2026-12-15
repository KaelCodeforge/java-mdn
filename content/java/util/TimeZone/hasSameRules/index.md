---
title: hasSameRules()
compat: java.util.TimeZone#hasSameRules
generated: true
---

# hasSameRules()

`TimeZone` 的 `hasSameRules` 是实例方法，接收 1 个参数，返回 `boolean`。

```java
public boolean hasSameRules(java.util.TimeZone other)
```

> 规范原文：Returns true if this zone has the same rule and offset as another zone. That is, if this zone differs only in ID, if at all. Returns false if the other zone is null

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>other</code></dt>
<dd>the TimeZone object to be compared with</dd>
</dl>

## 返回值

true if the other zone is not null and is the same as this one, with the possible exception of the ID

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.TimeZone#hasSameRules}}

## 参见

- {{Jref java.util.TimeZone#clone}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.TimeZone#getAvailableIDs}} —— 同类的方法，放在一起看更清楚
- [`TimeZone`](../index.md) —— 这个类型的全部成员