---
title: entrySet()
compat: java.util.IdentityHashMap#entrySet
---

# entrySet()

```java
public Set<Map.Entry<K, V>> entrySet()
```

## 描述

返回这个 map 中映射的 `Set` 视图，集合中的每个元素都是**基于引用相等**的 `Map.Entry`。该集合由 map 支撑，所以对 map 的修改会反映到集合上，反之亦然。在迭代集合的过程中修改 map，迭代结果未定义。集合支持删除元素（通过 `Iterator.remove`、`Set.remove`、`removeAll`、`retainAll`、`clear`），相应地删除 map 中的映射；不支持 `add` 或 `addAll`。

与背后的 map 一样，返回的 `Map.Entry` 对象以引用相等定义键和值的相等性，这影响条目的 `equals` 和 `hashCode`：条目 `e` 等于对象 `o`，当且仅当 `o` 也是 `Map.Entry` 且 `e.getKey() == o.getKey()`、`e.getValue() == o.getValue()`；与之配套，`hashCode` 返回 `System.identityHashCode(e.getKey()) ^ System.identityHashCode(e.getValue())`。

由于条目采用引用相等的语义，如果集合中的条目与普通 map 的条目比较，或本方法返回的集合与普通 map 的条目集合比较，可能违反 `Object.equals` 的对称性和传递性要求；但在基于身份的条目之间、以及这类条目的集合之间，`Object.equals` 的契约是保证成立的。

## 返回值

返回 map 中身份映射的 `Set<Map.Entry<K, V>>` 视图。条目对象与 map 联动，调用 `setValue` 会修改 map 中的值；条目的相等与哈希都基于键值的对象身份。遍历顺序没有保证。

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#entry-set -->
```java
String ek2 = new String("k");
String ev2 = new String("v");
IdentityHashMap<String, String> em = new IdentityHashMap<String, String>();
em.put(ek2, ev2);
Map.Entry<String, String> entry = em.entrySet().iterator().next();
System.out.println("getKey 同一引用: " + (entry.getKey() == ek2) + ", getValue 同一引用: " + (entry.getValue() == ev2));
// => getKey 同一引用: true, getValue 同一引用: true
System.out.println("entrySet size: " + em.entrySet().size());
// => entrySet size: 1
em.entrySet().remove(entry);
System.out.println("remove 条目后 map isEmpty: " + em.isEmpty());
// => remove 条目后 map isEmpty: true
try {
    em.entrySet().add(null);
} catch (UnsupportedOperationException e) {
    System.out.println("entrySet 不支持 add: " + e.getClass().getSimpleName());
// => entrySet 不支持 add: UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#entrySet}}

## 参见

- {{Jref java.util.IdentityHashMap#keySet}}：键的集合视图
- {{Jref java.util.IdentityHashMap#equals}}：基于条目集合判断两个 map 是否相等
- [`IdentityHashMap`](../index.md)：这个类的全部成员
