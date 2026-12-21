---
title: rehash()
compat: java.util.Hashtable#rehash
---

# rehash()

```java
protected void rehash()
```

## 描述

`Hashtable` 的 **`rehash`** 扩大内部桶数组的容量并重新排列所有条目，让存取更高效。它由 `Hashtable` 在键的数量超过「容量乘以加载因子」时自动调用，一般不需要手动调用。

`protected` 可见性意味着只有 `Hashtable` 自身及其子类能调用它。默认实现会分配一个两倍再加一的新数组，把所有现有条目按新容量重新计算桶下标后搬过去，条目本身（键值对）不变。

## 返回值

没有返回值。

## 示例

**通过子类触发重新哈希**

<!-- doctest java/util/Hashtable/HashtableJob037.java#rehash-basic -->
```java
ExposedHashtable table = new ExposedHashtable();
table.put("a", 1);
table.put("b", 2);
table.put("c", 3);
table.forceRehash();
System.out.println("rehash 后 size：" + table.size() + "，a=" + table.get("a") + "，c=" + table.get("c"));
// => rehash 后 size：3，a=1，c=3
ExposedHashtable empty = new ExposedHashtable();
empty.forceRehash();
System.out.println("空表 rehash 后 size：" + empty.size());
// => 空表 rehash 后 size：0
```
<!-- /doctest -->

`rehash` 前后条目数和键值对应关系保持不变；空表调用也安全。

## 版本兼容性

{{Compat java.util.Hashtable#rehash}}

## 参见

- [`Hashtable`](../index.md) —— 这个类型的全部成员
- {{Jref java.util.Hashtable#size}} —— 查看当前条目数
- {{Jref java.util.Hashtable#put}} —— 插入条目时可能自动触发扩容
