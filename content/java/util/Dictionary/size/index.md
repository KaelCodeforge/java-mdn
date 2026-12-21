---
title: size()
compat: java.util.Dictionary#size
---

# size()

```java
public abstract int size()
```

## 描述

`Dictionary` 的 **`size()`** 返回这个字典中的条目数，也就是不同键的数量。

同一个键被多次 `put` 只会覆盖旧值，不会增加条目数。

## 返回值

返回 `int`：这个字典中键的数量（不同键的个数），没有条目时返回 `0`。

## 示例

<!-- doctest java/util/Dictionary/DictionaryJob079.java#size-count -->
```java
Dictionary<String, Integer> withSize = new MiniDictionary<String, Integer>();
System.out.println("初始大小 -> " + withSize.size());
// => 初始大小 -> 0
withSize.put("a", 1);
withSize.put("b", 2);
withSize.put("a", 3);
System.out.println("3 次 put（其中 1 次覆盖同名键）后大小 -> " + withSize.size());
// => 3 次 put（其中 1 次覆盖同名键）后大小 -> 2
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Dictionary#size}}

## 参见

- {{Jref java.util.Dictionary#isEmpty}}：判断是否为空
- {{Jref java.util.Dictionary#put}}：存入条目
- [`Dictionary`](../index.md)：这个类型的全部成员
