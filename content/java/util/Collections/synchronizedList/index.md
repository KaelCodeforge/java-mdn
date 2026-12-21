---
title: synchronizedList()
compat: java.util.Collections#synchronizedList
---

# synchronizedList()

```java
public static List<T> synchronizedList(java.util.List<T> list)
```

## 描述

`Collections.synchronizedList` 返回一个由指定列表支持的**同步（线程安全）列表**视图。为了保证金访问是串行的，对底层列表的**所有**访问都必须通过返回的列表进行。

它和原列表共享数据，单个方法调用（如 `add`、`get`、`set`）由返回的列表加锁同步；但组合操作或遍历仍要自己加锁。

**遍历时必须手动同步**：用一个 `synchronized (list)` 包住整个迭代过程，锁的对象是返回的列表：

```java
List<String> list = Collections.synchronizedList(new ArrayList<String>());
synchronized (list) {
    Iterator<String> i = list.iterator();
    while (i.hasNext()) {
        i.next();
    }
}
```

不遵守这条建议可能导致不确定的行为。如果指定列表可序列化，返回的列表也可序列化。底层列表实现 `RandomAccess` 时，返回的列表同样实现 `RandomAccess`。

## 参数

<dl class="api-list">
<dt><code>list</code></dt>
<dd>要被“包装”成同步列表的底层列表。传 <code>null</code> 会抛 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回指定列表的同步视图：与底层列表共享数据，读写都经过同步包装。它是新对象，不是原列表本身。

## 示例

**通过视图读写与同步块遍历**

<!-- doctest java/util/Collections/CollectionsJob013.java#synchronizedList-view -->
```java
List<String> backingL = new ArrayList<>(Arrays.asList("x", "y"));
List<String> syncL = Collections.synchronizedList(backingL);
syncL.add("z");
System.out.println("sync = " + syncL);
// => sync = [x, y, z]
System.out.println("backing 同步可见 = " + backingL);
// => backing 同步可见 = [x, y, z]
backingL.set(0, "X");
System.out.println("sync.get(0) = " + syncL.get(0));
// => sync.get(0) = X
System.out.println("sync.equals(backing) = " + syncL.equals(backingL));
// => sync.equals(backing) = true
System.out.println("保留 RandomAccess = " + (syncL instanceof RandomAccess));
// => 保留 RandomAccess = true
List<String> snapshot = new ArrayList<>();
synchronized (syncL) {
    for (String s : syncL) {
        snapshot.add(s);
    }
}
System.out.println("同步块内复制 = " + snapshot);
// => 同步块内复制 = [X, y, z]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collections#synchronizedList}}

## 参见

- {{Jref java.util.Collections#synchronizedCollection}}：同步集合视图
- {{Jref java.util.Collections#synchronizedSet}}：同步集合视图
- {{Jref java.util.Collections#unmodifiableList}}：只读列表视图，不负责同步
- [`Collections`](../index.md)：这个类型的全部成员
