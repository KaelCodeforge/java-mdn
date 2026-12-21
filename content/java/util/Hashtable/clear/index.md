---
title: clear()
compat: java.util.Hashtable#clear
---

# clear()

```java
public void clear()
```

## 描述

`Hashtable` 的 **`clear()`** 方法清空此哈希表，使其中不再包含任何键。它直接修改当前对象，表的容量等内部结构保持不变，只是清掉全部条目并把计数归零。

## 返回值

没有返回值。

## 示例

**清空后仍可继续使用**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#clear-basic -->
```java
Hashtable<String, Integer> table = new Hashtable<String, Integer>();
table.put("a", 1);
table.put("b", 2);
System.out.println("clear 前 size() -> " + table.size());
// => clear 前 size() -> 2
table.clear();
System.out.println("clear 后 size() -> " + table.size());
// => clear 后 size() -> 0
System.out.println("clear 后 isEmpty() -> " + table.isEmpty());
// => clear 后 isEmpty() -> true
table.put("c", 3);
System.out.println("clear 之后还能继续 put，size() -> " + table.size());
// => clear 之后还能继续 put，size() -> 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#clear}}

## 参见

- {{Jref java.util.Hashtable#isEmpty}} —— 判断表是否为空
- {{Jref java.util.Hashtable#size}} —— 读取条目数量
- {{Jref java.util.Hashtable#remove-Object}} —— 删除单个键
- {{Jref java.util.Hashtable#clone}} —— 保留原表的副本
- [`Hashtable`](../index.md) —— 这个类型的全部成员
