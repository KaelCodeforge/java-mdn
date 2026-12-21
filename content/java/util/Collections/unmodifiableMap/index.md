---
title: unmodifiableMap()
compat: java.util.Collections#unmodifiableMap
---

# unmodifiableMap()

```java
public static Map<K, V> unmodifiableMap(java.util.Map<? extends K, ? extends V> map)
```

## 描述

`Collections.unmodifiableMap` 返回指定映射的**不可修改视图**。它让模块可以把内部映射以“只读”的方式交给调用方：查询操作直接读到底层映射，而任何修改视图的尝试，无论直接调用还是通过其集合视图，都会抛 `UnsupportedOperationException`。

它是**视图**而不是副本：通过原始引用对底层映射做的修改，会反映在返回的映射上。需要彻底只读时，不要保留原映射的可变引用。

返回的映射的 `keySet`、`values`、`entrySet` 视图同样是只读的：通过它们调用 `add`、`remove`、`clear` 或 `entry.setValue` 都会抛 `UnsupportedOperationException`。如果指定映射可序列化，返回的映射也可序列化。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要为其返回不可修改视图的底层映射。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定映射的不可修改视图：与底层映射共享数据，读操作透传，`put`、`remove`、`clear` 及集合视图上的写操作都抛 `UnsupportedOperationException`。它是新对象，不是原映射本身。

## 示例

**底层修改可见、视图与集合视图都禁止写入**

<!-- doctest java/util/Collections/CollectionsJob013.java#unmodifiableMap-view -->
```java
Map<String, Integer> backingUM = new TreeMap<>();
backingUM.put("a", 1);
Map<String, Integer> viewUM = Collections.unmodifiableMap(backingUM);
backingUM.put("b", 2);
System.out.println("view = " + viewUM);
// => view = {a=1, b=2}
System.out.println("view.get(b) = " + viewUM.get("b"));
// => view.get(b) = 2
try {
    viewUM.put("c", 3);
} catch (UnsupportedOperationException e) {
    System.out.println("put -> " + e.getClass().getSimpleName());
// => put -> UnsupportedOperationException
}
try {
    viewUM.remove("a");
} catch (UnsupportedOperationException e) {
    System.out.println("remove -> " + e.getClass().getSimpleName());
// => remove -> UnsupportedOperationException
}
try {
    viewUM.entrySet().iterator().next().setValue(9);
} catch (UnsupportedOperationException e) {
    System.out.println("entry.setValue -> " + e.getClass().getSimpleName());
// => entry.setValue -> UnsupportedOperationException
}
try {
    viewUM.keySet().clear();
} catch (UnsupportedOperationException e) {
    System.out.println("keySet.clear -> " + e.getClass().getSimpleName());
// => keySet.clear -> UnsupportedOperationException
}
System.out.println("view.equals(backing) = " + viewUM.equals(backingUM));
// => view.equals(backing) = true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#unmodifiableMap}}

## 参见

- {{Jref java.util.Collections#unmodifiableSortedMap}}：不可修改有序映射视图
- {{Jref java.util.Collections#unmodifiableNavigableMap}}：不可修改可导航映射视图
- {{Jref java.util.Collections#synchronizedMap}}：同步映射视图，不限制修改
- [`Collections`](../index.md)：这个类型的全部成员
