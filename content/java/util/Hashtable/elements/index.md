---
title: elements()
compat: java.util.Hashtable#elements
---

# elements()

```java
public Enumeration<V> elements()
```

## 描述

`Hashtable` 的 **`elements()`** 方法返回此哈希表中值的枚举（`Enumeration<V>`）。对返回的对象使用 `Enumeration` 的方法即可按顺序取出各个值。

遍历顺序没有规定。`Enumeration` 不是 fail-fast 的：遍历过程中对表的修改不会抛出 `ConcurrentModificationException`。返回的枚举器是旧式接口，新代码通常使用 {{Jref java.util.Hashtable#values}} 返回的集合视图（由表支持、支持删除）。

## 返回值

返回此哈希表所有值的枚举器，类型为 `Enumeration<V>`，从不返回 `null`；当表为空时 `hasMoreElements()` 立即返回 `false`。顺序未指定。

## 示例

**遍历值枚举器**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#elements-basic -->
```java
Hashtable<String, Integer> table15 = new Hashtable<String, Integer>();
table15.put("a", 10);
table15.put("b", 20);
table15.put("c", 30);
Enumeration<Integer> values = table15.elements();
int sum = 0;
int count = 0;
while (values.hasMoreElements()) {
    sum += values.nextElement();
    count++;
}
System.out.println("元素个数 -> " + count);
// => 元素个数 -> 3
System.out.println("元素之和 -> " + sum);
// => 元素之和 -> 60
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#elements}}

## 参见

- {{Jref java.util.Hashtable#keys}} —— 键的枚举器
- {{Jref java.util.Hashtable#values}} —— 值的集合视图
- {{Jref java.util.Hashtable#keySet}} —— 键的集合视图
- [`Hashtable`](../index.md) —— 这个类型的全部成员
