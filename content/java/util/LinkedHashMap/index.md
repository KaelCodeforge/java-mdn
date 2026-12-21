---
title: LinkedHashMap
compat: java.util.LinkedHashMap
---

# LinkedHashMap

**`LinkedHashMap`** 是哈希表加链表实现的 `Map`，迭代顺序可预测：默认按插入顺序遍历，也可以构造为按访问顺序遍历，因此很适合用来做 LRU 缓存。

## 描述

`LinkedHashMap` 是 `Map` 接口的哈希表加链表实现，具有可预测的迭代顺序。它与 `HashMap` 的区别在于内部维护着一条贯穿所有条目的双向链表。这条链表定义了迭代顺序，通常就是键被插入 map 的顺序（**插入顺序**）。注意，如果某个键被重新插入 map，插入顺序**不受影响**（所谓重新插入，是指在调用 `m.put(k, v)` 之前 `m.containsKey(k)` 立即返回 `true` 的情况）。

```java
public class LinkedHashMap<K, V> extends java.util.HashMap<K, V> implements java.util.Map<K, V>
```

本实现让使用者免于 `HashMap`（以及 `Hashtable`）那种未指定、通常很混乱的顺序，同时又不必付出 `TreeMap` 更高的代价。它还可以用来复制一个 map，并让副本保持与原 map 相同的顺序，无论原 map 是哪种实现：

```java
void foo(Map m) {
    Map copy = new LinkedHashMap(m);
    ...
}
```

当一个模块接收 map 作为输入、复制它、之后返回顺序由这个副本决定的结果时，这种做法特别有用：调用方通常希望返回的顺序就是自己传入时的顺序。

### 访问顺序与 LRU 缓存

提供了特殊的构造器 `LinkedHashMap(int, float, boolean)` 来创建**访问顺序**的链式哈希映射：迭代顺序是条目最近一次被访问的顺序，从最久未访问到最近访问。这种 map 很适合构建 LRU 缓存。

调用 `put`、`putIfAbsent`、`get`、`getOrDefault`、`compute`、`computeIfAbsent`、`computeIfPresent` 或 `merge` 方法都会产生一次对相应条目的访问（前提是该条目在调用结束后存在）。`replace` 方法只有在替换了值的情况下才会产生条目访问。`putAll` 方法会为指定 map 中的每个映射各产生一次条目访问，顺序与指定 map 的 entry set 迭代器给出的键值顺序相同。**其他任何方法都不会产生条目访问。** 特别地，对集合视图的操作**不会**影响底层 map 的迭代顺序。

### removeEldestEntry 与缓存淘汰

可以重写 `removeEldestEntry(Map.Entry)` 方法，在向 map 添加新映射时自动实施「移除陈旧映射」的策略。

### 性能

本类提供 `Map` 的全部可选操作，并允许 `null` 元素。与 `HashMap` 类似，在哈希函数把元素正确分散到桶中的前提下，基本操作（`add`、`contains` 和 `remove`）都具有常数时间性能。由于维护链表有额外开销，性能可能略低于 `HashMap`，但有一个例外：对 `LinkedHashMap` 集合视图的迭代所需时间与 map 的**大小**成正比，与容量无关；而对 `HashMap` 的迭代通常更昂贵，所需时间与**容量**成正比。

链式哈希映射有两个影响性能的参数：**初始容量**和**负载因子**，它们的定义与 `HashMap` 完全相同。不过，初始容量取值过高的代价对本类来说没有对 `HashMap` 那么严重，因为本类的迭代时间不受容量影响。

### 同步与快速失败

**本实现不是同步的。** 如果多个线程并发访问一个链式哈希映射，并且至少有一个线程在结构上修改了 map，就必须在外部同步。这通常通过同步在某个自然封装该 map 的对象上来实现。

如果不存在这样的对象，应该在创建时用 `Collections.synchronizedMap` 包装它，以防止意外的非同步访问：

```java
Map m = Collections.synchronizedMap(new LinkedHashMap(...));
```

结构修改是指任何添加或删除一个或多个映射的操作；对于访问顺序的链式哈希映射，影响迭代顺序的操作也算结构修改。对插入顺序的链式哈希映射而言，仅仅修改已有键关联的值不属于结构修改。对**访问顺序**的链式哈希映射而言，仅仅用 `get` 查询 map 也是一次结构修改。

本类所有集合视图方法返回的集合，其迭代器都是**快速失败**的：在迭代器创建之后的任何时刻，如果 map 被结构修改（除了通过迭代器自己的 `remove` 方法），迭代器都会抛出 `ConcurrentModificationException`。这样，面对并发修改，迭代器会迅速、干净地失败，而不是在未来某个不确定的时间冒险出现任意、非确定的行为。

需要注意，快速失败行为不能被保证。一般来说，在存在非同步并发修改时不可能做出任何硬性保证。快速失败迭代器只是尽最大努力抛出 `ConcurrentModificationException`。因此，依赖这个异常来保证程序正确性是错误的：**快速失败行为只应用于检测 bug。**

本类集合视图方法返回的集合的 `spliterator` 方法是**延迟绑定**的、**快速失败**的，并且额外报告 `Spliterator.ORDERED` 特征。实现说明：这些 spliterator 是由对应集合的迭代器创建的。

本类是 Java 集合框架的成员。类型参数 `K` 是 map 维护的键的类型，`V` 是映射值的类型。

常用成员可以按用途分组来看：

| 想做的事 | 成员 | 要点 |
|---|---|---|
| 创建 map | {{Jref java.util.LinkedHashMap#LinkedHashMap}} | 默认是插入顺序，构造器可切换为访问顺序 |
| 存取单个键值 | {{Jref java.util.LinkedHashMap#get}}、{{Jref java.util.LinkedHashMap#getOrDefault}} | 访问顺序 map 中命中会调整顺序 |
| 缓存淘汰策略 | {{Jref java.util.LinkedHashMap#removeEldestEntry}} | 子类重写，`put` / `putAll` 后回调 |
| 批量修改 | {{Jref java.util.LinkedHashMap#forEach}}、{{Jref java.util.LinkedHashMap#replaceAll}} | 按当前迭代顺序处理 |
| 查找与清空 | {{Jref java.util.LinkedHashMap#containsValue}}、{{Jref java.util.LinkedHashMap#clear}} | `containsValue` 按值线性扫描 |
| 视图 | {{Jref java.util.LinkedHashMap#keySet}}、{{Jref java.util.LinkedHashMap#values}}、{{Jref java.util.LinkedHashMap#entrySet}} | 双向联动，迭代顺序与 map 一致 |

使用中的几个注意点：

- 默认构造是插入顺序；重复 `put` 已有键只更新值，不改变键的位置。
- 需要按「最近访问」排序时使用三参数构造器 `LinkedHashMap(int, float, boolean)` 并把 `accessOrder` 设为 `true`。
- 访问顺序 map 上调用 `get` 也算结构修改，并发使用时更要注意同步。
- 遍历时删除条目要走迭代器的 `remove`，直接 `map.remove` 会触发快速失败。
- 需要线程安全时用 `Collections.synchronizedMap` 包装。

## 示例

**插入顺序与重复 put**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#class-overview -->
```java
{
    Map<String, Integer> map = new LinkedHashMap<String, Integer>();
    map.put("banana", 2);
    map.put("apple", 1);
    map.put("cherry", 3);
    System.out.println("插入顺序 -> " + map);
// => 插入顺序 -> {banana=2, apple=1, cherry=3}
    map.put("banana", 20);
    System.out.println("重复 put 已有键后 -> " + map);
// => 重复 put 已有键后 -> {banana=20, apple=1, cherry=3}
    System.out.println("keySet 顺序 -> " + map.keySet());
// => keySet 顺序 -> [banana, apple, cherry]
}
```
<!-- /doctest -->

**访问顺序**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#class-access-order -->
```java
{
    LinkedHashMap<String, Integer> access = new LinkedHashMap<String, Integer>(16, 0.75f, true);
    access.put("a", 1);
    access.put("b", 2);
    access.put("c", 3);
    System.out.println("初始顺序 -> " + access);
// => 初始顺序 -> {a=1, b=2, c=3}
    access.get("a");
    System.out.println("get(\"a\") 之后 -> " + access);
// => get("a") 之后 -> {b=2, c=3, a=1}
}
```
<!-- /doctest -->

**用 removeEldestEntry 实现 LRU 缓存**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#class-lru -->
```java
{
    LRUCache cache = new LRUCache(2);
    cache.put("a", 1);
    cache.put("b", 2);
    cache.put("c", 3);
    System.out.println("放满 3 个后 -> " + cache);
// => 放满 3 个后 -> {b=2, c=3}
    cache.get("b");
    cache.put("d", 4);
    System.out.println("访问 b 再放入 d 后 -> " + cache);
// => 访问 b 再放入 d 后 -> {b=2, d=4}
}
```
<!-- /doctest -->

{{Members java.util.LinkedHashMap}}

## 版本兼容性

{{Compat java.util.LinkedHashMap}}

{{MemberCompat java.util.LinkedHashMap}}

## 参见

- [`HashMap`](../HashMap/index.md)：不保证顺序的哈希表实现
- [`TreeMap`](../TreeMap/index.md)：按键排序的映射
- [`Map`](../Map/index.md)：映射接口
- [`java.util`](../index.md)：本包全部类型
