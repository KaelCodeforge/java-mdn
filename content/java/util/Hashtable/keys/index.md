---
title: keys()
compat: java.util.Hashtable#keys
---

# keys()

```java
public Enumeration<K> keys()
```

## 描述

`Hashtable` 的 **`keys()`** 方法返回此哈希表中键的枚举（`Enumeration<K>`）。

遍历顺序没有规定。`Enumeration` 不是 fail-fast 的，遍历过程中对表的修改不会抛 `ConcurrentModificationException`。这是旧式接口，新代码通常使用 {{Jref java.util.Hashtable#keySet}} 返回的集合视图。

## 返回值

返回此哈希表所有键的枚举器，类型为 `Enumeration<K>`，从不返回 `null`；当表为空时 `hasMoreElements()` 立即返回 `false`。顺序未指定。

## 示例

**遍历键枚举器**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#keys-basic -->
```java
Hashtable<String, Integer> table24 = new Hashtable<String, Integer>();
table24.put("a", 1);
table24.put("b", 2);
table24.put("c", 3);
Enumeration<String> keys = table24.keys();
TreeSet<String> collected = new TreeSet<String>();
while (keys.hasMoreElements()) {
    collected.add(keys.nextElement());
}
System.out.println("keys() 遍历排序后 -> " + collected);
// => keys() 遍历排序后 -> [a, b, c]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#keys}}

## 参见

- {{Jref java.util.Hashtable#elements}} —— 值的枚举器
- {{Jref java.util.Hashtable#keySet}} —— 键的集合视图
- [`Hashtable`](../index.md) —— 这个类型的全部成员
