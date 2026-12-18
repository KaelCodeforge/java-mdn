---
title: synchronizedMap()
compat: java.util.Collections#synchronizedMap
---

# synchronizedMap()

```java
public static Map<K, V> synchronizedMap(java.util.Map<K, V> map)
```

## 描述

`Collections.synchronizedMap` 返回一个由指定映射支持的**同步（线程安全）映射**视图。为了保证金访问是串行的，对底层映射的**所有**访问都必须通过返回的映射进行。

返回的映射和底层映射共享数据，单次 `get`、`put`、`remove` 等调用是同步的；但遍历它的任何集合视图（`keySet`、`values`、`entrySet`）时，必须手动在**返回的映射**上同步：

```java
Map<String, Integer> m = Collections.synchronizedMap(new HashMap<String, Integer>());
Set<String> s = m.keySet();   // 获取视图本身不必在同步块里
synchronized (m) {            // 锁的是 m，不是 s
    for (String key : s) {
        // 必须在同步块内遍历
    }
}
```

不这样做可能导致不确定的行为。如果指定映射可序列化，返回的映射也可序列化。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要被“包装”成同步映射的底层映射。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定映射的同步视图：与底层映射共享数据的包装对象，每个操作在返回的映射上加锁。它不是原映射本身。

## 示例

**通过视图读写与同步块遍历**

<!-- doctest java/util/Collections/CollectionsJob013.java#synchronizedMap-view -->
```java
Map<String, Integer> backingM = new TreeMap<>();
Map<String, Integer> syncM = Collections.synchronizedMap(backingM);
syncM.put("a", 1);
backingM.put("b", 2);
System.out.println("sync = " + syncM);
// => sync = {a=1, b=2}
System.out.println("sync.size() = " + syncM.size());
// => sync.size() = 2
Map<String, Integer> copiedM = new TreeMap<>();
synchronized (syncM) {
    for (Map.Entry<String, Integer> e : syncM.entrySet()) {
        copiedM.put(e.getKey(), e.getValue());
    }
}
System.out.println("同步块内遍历 entrySet = " + copiedM);
// => 同步块内遍历 entrySet = {a=1, b=2}
System.out.println("sync.equals(backing) = " + syncM.equals(backingM));
// => sync.equals(backing) = true
try {
    Collections.synchronizedMap(null);
} catch (NullPointerException e) {
    System.out.println("包装 null -> " + e.getClass().getSimpleName());
// => 包装 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#synchronizedMap}}

## 参见

- {{Jref java.util.Collections#synchronizedSortedMap}}：同步有序映射视图
- {{Jref java.util.Collections#synchronizedNavigableMap}}：同步可导航映射视图
- {{Jref java.util.Collections#unmodifiableMap}}：只读映射视图，不负责同步
- [`Collections`](../index.md)：这个类型的全部成员
