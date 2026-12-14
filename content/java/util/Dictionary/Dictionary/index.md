---
title: Dictionary(...)
compat: java.util.Dictionary#Dictionary
generated: true
---

# Dictionary(...)

`Dictionary` 的构造器重载组，只有一个重载，参数形状见下面的签名块。

```java
public Dictionary()
```

> 规范原文：The Dictionary class is the abstract parent of any class, such as Hashtable, which maps keys to values. Every key and every value is an object. In any one Dictionary object, every key is associated with at most one value. Given a Dictionary and a key, the associated element can be looked up. Any non-null object can be used as a key and as a value. As a rule, the equals method should be used by imp…

## 返回值

返回 ``。javadoc 没单独写 `@return`，语义见上面的规范原文。

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.Dictionary#Dictionary}}

## 参见

- {{Jref java.util.Dictionary#elements}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.Dictionary#get}} —— 同类的方法，放在一起看更清楚
- [`Dictionary`](../index.md) —— 这个类型的全部成员