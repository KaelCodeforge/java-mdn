---
title: values()
compat: java.util.Hashtable#values
---

# values()

```java
public Collection<V> values()
```

## 描述

`Hashtable` 的 **`values`** 返回一个包含所有值的 `Collection` 视图。这个视图**由表支撑**：表的改动会反映到视图里，反过来对视图做删除也会删掉表里对应的映射。

视图支持通过 `Iterator.remove`、`Collection.remove`、`removeAll`、`retainAll` 和 `clear` 删除元素，这些操作会移除表中对应的键值对；不支持 `add` 和 `addAll`，调用会抛 `UnsupportedOperationException`。如果在遍历视图期间表被修改（除了迭代器自己的 `remove`），迭代结果是未定义的。视图对象会被缓存，重复调用 `values()` 返回同一个被同步包装的实例。

## 返回值

返回 `Collection<V>` 类型的值视图：包含所有键当前映射的值，长度等于 `size()`。视图为空时是空集合，但永远不会是 `null`。它返回的是表的视图而不是副本，修改视图会影响原表。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 对视图调用 `add` 或 `addAll` | `UnsupportedOperationException` |

## 示例

**视图与表双向联动**

<!-- doctest java/util/Hashtable/HashtableJob037.java#values-basic -->
```java
Hashtable<String, Integer> view = new Hashtable<>();
view.put("a", 1);
Collection<Integer> values = view.values();
System.out.println("values 内容：" + values + "，contains(1)：" + values.contains(1));
// => values 内容：[1]，contains(1)：true
System.out.println("remove 视图里的值返回：" + values.remove(1) + "，map 里 a 还在吗：" + view.containsKey("a"));
// => remove 视图里的值返回：true，map 里 a 还在吗：false
System.out.println("同一个视图实例：" + (view.values() == view.values()));
// => 同一个视图实例：true
```
<!-- /doctest -->

**视图不支持新增**

<!-- doctest java/util/Hashtable/HashtableJob037.java#values-unsupported -->
```java
Hashtable<String, Integer> view2 = new Hashtable<>();
view2.put("a", 1);
try {
    view2.values().add(2);
} catch (UnsupportedOperationException e) {
    System.out.println("add 抛：" + e.getClass().getSimpleName());
// => add 抛：UnsupportedOperationException
}
try {
    view2.values().addAll(java.util.Collections.singletonList(2));
} catch (UnsupportedOperationException e) {
    System.out.println("addAll 抛：" + e.getClass().getSimpleName());
// => addAll 抛：UnsupportedOperationException
}
view2.values().clear();
System.out.println("视图 clear 后 map size：" + view2.size());
// => 视图 clear 后 map size：0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#values}}

## 参见

- {{Jref java.util.Hashtable#keySet}} —— 所有键的集合视图
- {{Jref java.util.Hashtable#entrySet}} —— 所有键值对的集合视图
- {{Jref java.util.Hashtable#containsValue}} —— 判断某个值是否存在
- [`Hashtable`](../index.md) —— 这个类型的全部成员
