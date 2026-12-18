---
title: isEmpty()
compat: java.util.Dictionary#isEmpty
---

# isEmpty()

```java
public abstract boolean isEmpty()
```

## 描述

`Dictionary` 的 **`isEmpty()`** 判断这个字典是否没有任何键映射到值。通用契约是：当且仅当字典中不包含任何条目时返回 `true`。

## 返回值

返回 `boolean`：字典中没有任何条目时返回 `true`，否则返回 `false`。等价于 `size() == 0`。

## 示例

<!-- doctest java/util/Dictionary/DictionaryJob079.java#isEmpty-empty-nonempty -->
```java
Dictionary<String, Integer> withEmpty = new MiniDictionary<String, Integer>();
System.out.println("空: " + withEmpty.isEmpty());
// => 空: true
withEmpty.put("a", 1);
System.out.println("放一条后: " + withEmpty.isEmpty());
// => 放一条后: false
withEmpty.remove("a");
System.out.println("删掉后: " + withEmpty.isEmpty());
// => 删掉后: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Dictionary#isEmpty}}

## 参见

- {{Jref java.util.Dictionary#size}}：条目的数量
- {{Jref java.util.Dictionary#put}}：放入条目
- [`Dictionary`](../index.md)：这个类型的全部成员
