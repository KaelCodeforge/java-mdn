---
title: synchronizedSet()
compat: java.util.Collections#synchronizedSet
---

# synchronizedSet()

```java
public static Set<T> synchronizedSet(java.util.Set<T> set)
```

## 描述

`Collections.synchronizedSet` 返回一个由指定集合支持的**同步（线程安全）集合**视图。为了保证金访问是串行的，对底层集合的**所有**访问都必须通过返回的集合进行。

返回的集合与底层集合共享数据，单次 `add`、`remove`、`contains` 等调用是同步的；`equals` 与 `hashCode` 会转交给底层集合。遍历时必须手动在返回的集合上同步：

```java
Set<String> s = Collections.synchronizedSet(new HashSet<String>());
synchronized (s) {
    Iterator<String> i = s.iterator();
    while (i.hasNext()) {
        i.next();
    }
}
```

不这样做可能导致不确定的行为。如果指定集合可序列化，返回的集合也可序列化。

## 参数

<dl class="api-list">
<dt><code>set</code></dt>
<dd>要被“包装”成同步集合的底层集合。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定集合的同步视图：与底层集合共享数据、每个操作都加锁的包装集合。它是新对象，不是原集合本身。

## 示例

**通过视图增删与同步块遍历**

<!-- doctest java/util/Collections/CollectionsJob013.java#synchronizedSet-view -->
```java
Set<String> backingS = new LinkedHashSet<>(Arrays.asList("a", "b"));
Set<String> syncS = Collections.synchronizedSet(backingS);
syncS.add("c");
System.out.println("sync = " + syncS);
// => sync = [a, b, c]
System.out.println("backing 同步可见 = " + backingS);
// => backing 同步可见 = [a, b, c]
System.out.println("sync.equals(backing) = " + syncS.equals(backingS));
// => sync.equals(backing) = true
synchronized (syncS) {
    System.out.println("同步块内遍历 = " + new ArrayList<>(syncS));
// => 同步块内遍历 = [a, b, c]
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#synchronizedSet}}

## 参见

- {{Jref java.util.Collections#synchronizedSortedSet}}：同步有序集合视图
- {{Jref java.util.Collections#synchronizedCollection}}：同步集合视图
- {{Jref java.util.Collections#unmodifiableSet}}：只读集合视图，不负责同步
- [`Collections`](../index.md)：这个类型的全部成员
