---
title: keySet()
compat: java.util.Hashtable#keySet
---

# keySet()

```java
public Set<K> keySet()
```

## 描述

`Hashtable` 的 **`keySet()`** 方法返回此映射中键的 `Set` 视图。这个集合由映射支持：对映射的修改会反映到集合中，反之亦然。

在迭代集合的过程中修改映射（除非通过迭代器自己的 `remove` 操作），迭代结果是未定义的。集合支持通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll` 和 `clear` 删除元素，这些操作会删除映射中对应的条目；不支持 `add` 或 `addAll` 操作。

## 返回值

返回此映射键的 `Set<K>` 视图，从不返回 `null`；遍历顺序未指定。对视图执行删除会同步删除哈希表中的映射。

## 示例

**遍历键视图并同步删除**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#keySet-basic -->
```java
Hashtable<String, Integer> table23 = new Hashtable<String, Integer>();
table23.put("b", 2);
table23.put("a", 1);
System.out.println("排序后的 keySet -> " + new TreeSet<String>(table23.keySet()));
// => 排序后的 keySet -> [a, b]
System.out.println("keySet().contains(\"a\") -> " + table23.keySet().contains("a"));
// => keySet().contains("a") -> true
table23.keySet().remove("a");
System.out.println("经 keySet 删除后 table.containsKey(\"a\") -> " + table23.containsKey("a"));
// => 经 keySet 删除后 table.containsKey("a") -> false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#keySet}}

## 参见

- {{Jref java.util.Hashtable#entrySet}} —— 键值对的集合视图
- {{Jref java.util.Hashtable#values}} —— 值的集合视图
- {{Jref java.util.Hashtable#keys}} —— 旧式的键枚举器
- [`Hashtable`](../index.md) —— 这个类型的全部成员
