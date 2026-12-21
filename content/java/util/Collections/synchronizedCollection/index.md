---
title: synchronizedCollection()
compat: java.util.Collections#synchronizedCollection
---

# synchronizedCollection()

```java
public static Collection<T> synchronizedCollection(java.util.Collection<T> collection)
```

## 描述

`Collections.synchronizedCollection` 返回一个由指定集合支持的**同步（线程安全）集合**视图。为了保证串行访问，对底层集合的**所有**访问都必须经由返回的集合进行。

它不会复制底层集合：返回的集合和原集合共享同一份数据，通过任一方做的修改另一方都能看到，只是返回的集合给每个方法套上了同步锁。正因为如此，必须丢弃对原集合的直接引用，否则绕过视图的访问不受同步保护。

**遍历时必须手动同步**：通过返回集合的 `Iterator`、`Spliterator` 或 `Stream` 遍历时，调用方要在返回的集合上 `synchronized` 加锁，例如：

```java
Collection<String> c = Collections.synchronizedCollection(myCollection);
synchronized (c) {
    for (String s : c) {
        // 必须在同步块内遍历
    }
}
```

不这样做可能导致不可预期的行为。返回的集合**不**把 `hashCode` 和 `equals` 操作透传给底层集合，而是沿用 `Object` 的实现；这样做是为了在底层集合是 `Set` 或 `List` 时仍能保持这些操作的契约。如果指定集合可序列化，返回的集合也可序列化。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要被“包装”成同步集合的底层集合。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定集合的同步视图：一个共享底层数据、每个操作都加同一把锁的包装集合。它不是原集合本身（`equals` 比较的是对象身份）。

## 示例

**通过视图读写，并在同步块内遍历**

<!-- doctest java/util/Collections/CollectionsJob013.java#synchronizedCollection-view -->
```java
Collection<String> backingC = new ArrayList<>();
Collection<String> syncC = Collections.synchronizedCollection(backingC);
syncC.add("a");
syncC.add("b");
System.out.println("通过视图添加后 backing = " + backingC);
// => 通过视图添加后 backing = [a, b]
backingC.add("c");
System.out.println("通过 backing 添加后 sync = " + syncC);
// => 通过 backing 添加后 sync = [a, b, c]
System.out.println("sync.contains(a) = " + syncC.contains("a"));
// => sync.contains(a) = true
int count = 0;
synchronized (syncC) {
    Iterator<String> it = syncC.iterator();
    while (it.hasNext()) {
        it.next();
        count++;
    }
}
System.out.println("同步块内遍历元素数 = " + count);
// => 同步块内遍历元素数 = 3
System.out.println("sync.equals(backing) = " + syncC.equals(backingC));
// => sync.equals(backing) = false
try {
    Collections.synchronizedCollection(null);
} catch (NullPointerException e) {
    System.out.println("包装 null -> " + e.getClass().getSimpleName());
// => 包装 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#synchronizedCollection}}

## 参见

- {{Jref java.util.Collections#synchronizedList}}：同步列表视图
- {{Jref java.util.Collections#synchronizedSet}}：同步集合视图
- {{Jref java.util.Collections#unmodifiableCollection}}：只读视图，不负责同步
- [`Collections`](../index.md)：这个类型的全部成员
