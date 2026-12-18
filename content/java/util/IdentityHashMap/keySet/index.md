---
title: keySet()
compat: java.util.IdentityHashMap#keySet
---

# keySet()

```java
public Set<K> keySet()
```

## 描述

返回这个 map 中键的**基于身份**的集合视图。该集合由 map 支撑，所以对 map 的修改会反映到集合上，反之亦然。在迭代集合的过程中修改 map，迭代结果未定义。集合支持删除元素（通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll`、`clear`），相应地删除 map 中的映射；不支持 `add` 或 `addAll`。

返回的对象虽然实现了 `Set` 接口，但**不遵守 `Set` 的通用契约**：与背后的 map 一样，它以引用相等而不是对象相等来定义元素相等，这会影响 `contains`、`remove`、`containsAll`、`equals` 和 `hashCode` 的行为。返回集合的 `equals` 仅当指定对象是包含完全相同对象引用的集合时返回 `true`；其 `hashCode` 是元素**身份哈希码**之和，而非元素哈希码之和。

## 返回值

返回 map 中键的基于身份的 `Set<K>` 视图。视图与 map 联动：从视图删除键会移除对应映射，往 map 放入新键会出现在视图里。查找和判等按引用相等，`hashCode` 使用身份哈希码求和。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#key-set -->
```java
String ks1 = new String("a");
String ks2 = new String("a");
IdentityHashMap<String, String> km = new IdentityHashMap<String, String>();
km.put(ks1, "1");
Set<String> keys = km.keySet();
System.out.println("size: " + keys.size());
// => size: 1
System.out.println("contains 同一引用: " + keys.contains(ks1));
// => contains 同一引用: true
System.out.println("contains 相等但不同引用: " + keys.contains(ks2));
// => contains 相等但不同引用: false
keys.remove(ks1);
System.out.println("从视图 remove 后 map size: " + km.size());
// => 从视图 remove 后 map size: 0
km.put(ks1, "1");
km.put(new String("b"), "2");
Iterator<String> it = km.keySet().iterator();
it.next();
it.remove();
System.out.println("迭代器 remove 后 map size: " + km.size());
// => 迭代器 remove 后 map size: 1
try {
    km.keySet().add("x");
} catch (UnsupportedOperationException e) {
    System.out.println("keySet 不支持 add: " + e.getClass().getSimpleName());
// => keySet 不支持 add: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#keySet}}

## 参见

- {{Jref java.util.IdentityHashMap#values}}：值的集合视图
- {{Jref java.util.IdentityHashMap#entrySet}}：键值条目的集合视图
- [`IdentityHashMap`](../index.md)：这个类的全部成员
