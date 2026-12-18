---
title: removeEldestEntry()
compat: java.util.LinkedHashMap#removeEldestEntry
---

# removeEldestEntry()

```java
protected boolean removeEldestEntry(java.util.Map.Entry<K, V> eldest)
```

## 描述

`LinkedHashMap` 的 **`removeEldestEntry`** 决定 map 是否应当移除最旧的条目。`put` 和 `putAll` 在插入新条目之后会调用本方法，给实现者提供一个在每次新增时淘汰最旧条目的机会。该策略适合把 map 当作缓存使用：允许 map 删除陈旧条目以减少内存占用。

本方法是 `protected` 的，默认实现只返回 `false`（因此 map 表现得像普通映射，永远不会移除最旧的元素），需要自定义淘汰策略时在子类中重写它。典型用法是限制 map 的大小：

```java
private static final int MAX_ENTRIES = 100;

protected boolean removeEldestEntry(Map.Entry eldest) {
    return size() > MAX_ENTRIES;
}
```

这个重写允许 map 增长到 100 个条目，之后每次添加新条目就删除最旧的一个，使大小稳定在 100。

本方法通常不应以任何方式修改 map，而是让 map 根据其返回值决定是否删除。允许在本方法中直接修改 map，但如果这样做，就**必须**返回 `false`（表示 map 不需要再做额外修改）；在修改 map 之后再返回 `true` 的效果是未指定的。

## 参数

<dl class="api-list">
<dt><code>eldest</code></dt>
<dd>最旧的条目：对插入顺序的 map 是最久未插入的条目，对访问顺序的 map 是最久未访问的条目；也就是本方法返回 <code>true</code> 时将被移除的条目。如果触发本次调用的 <code>put</code> 或 <code>putAll</code> 之前 map 是空的，那么它就是刚刚插入的条目，即 map 只有一个条目时，最旧的条目同时也是最新的。</dd>
</dl>

## 返回值

返回 `boolean`：`true` 表示最旧的条目应当从 map 中移除，`false` 表示保留。默认实现始终返回 `false`。

## 示例

**限制大小的 map**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#removeEldestEntry-basic -->
```java
{
    BoundedMap map = new BoundedMap(2);
    map.put("a", 1);
    map.put("b", 2);
    System.out.println("放入两个 -> " + map);
// => 放入两个 -> {a=1, b=2}
    map.put("c", 3);
    System.out.println("放入第三个后 -> " + map);
// => 放入第三个后 -> {b=2, c=3}
    BoundedMap empty = new BoundedMap(0);
    empty.put("only", 1);
    System.out.println("上限为 0 时放入一个 -> " + empty);
// => 上限为 0 时放入一个 -> {}
    LinkedHashMap<String, Integer> normal = new LinkedHashMap<String, Integer>();
    normal.put("a", 1);
    normal.put("b", 2);
    normal.put("c", 3);
    System.out.println("默认实现不删除 -> " + normal);
// => 默认实现不删除 -> {a=1, b=2, c=3}
}
```
<!-- /doctest -->

**配合访问顺序实现 LRU 缓存**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#removeEldestEntry-lru -->
```java
{
    // LRUCache 继承 LinkedHashMap 并重写 removeEldestEntry
    LRUCache cache = new LRUCache(2);
    cache.put("a", 1);
    cache.put("b", 2);
    System.out.println("放入 a、b -> " + cache);
// => 放入 a、b -> {a=1, b=2}
    cache.get("a");
    System.out.println("访问 a 后 -> " + cache);
// => 访问 a 后 -> {b=2, a=1}
    cache.put("c", 3);
    System.out.println("放入 c 后淘汰最久未访问的 -> " + cache);
// => 放入 c 后淘汰最久未访问的 -> {a=1, c=3}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedHashMap#removeEldestEntry}}

## 参见

- {{Jref java.util.LinkedHashMap#LinkedHashMap-int-float-boolean}}：创建访问顺序 map
- {{Jref java.util.LinkedHashMap#get}}：访问顺序 map 上的访问会刷新位置
- {{Jref java.util.LinkedHashMap#clear}}：手动清空 map
- [`LinkedHashMap`](../index.md)：这个类型的全部成员
