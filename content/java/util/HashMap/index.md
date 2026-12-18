---
title: HashMap
compat: java.util.HashMap
---

# HashMap

**`HashMap`** 是基于哈希表的 `Map` 实现：按键存取值接近常数时间，允许 `null` 键和 `null` 值，不保证遍历顺序，也不是线程安全的。

## 描述

这个类实现 `Map` 接口的全部可选操作，允许 `null` 值和 `null` 键。它大体上等价于 `Hashtable`，区别在于 `HashMap` 不同步，并且允许 `null`。本类不对 map 的顺序做任何保证，也不保证顺序随时间保持不变。

```java
public class HashMap<K, V> extends java.util.AbstractMap<K, V> implements java.util.Map<K, V>, Cloneable, java.io.Serializable
```

在哈希函数把元素正确分散到各个桶中的前提下，基本操作（`get` 和 `put`）具有常数时间的性能。对集合视图的迭代所需时间与 `HashMap` 实例的「容量」（桶的数量）加上其大小（键值映射的数量）成正比。因此，如果迭代性能很重要，不要把初始容量设得太高，也不要把负载因子设得太低。

`HashMap` 实例有两个影响性能的参数：**初始容量**（initial capacity）和**负载因子**（load factor）。容量是哈希表中桶的数量，初始容量就是哈希表创建时的容量。负载因子是哈希表在容量自动增加之前允许装得多满的度量。当哈希表中的条目数超过「负载因子 × 当前容量」时，哈希表会**再哈希**（内部数据结构重建），使桶的数量大约翻倍。

一条通用的经验是：默认负载因子 0.75 在时间与空间开销之间提供了较好的折中。负载因子越高，空间开销越小，但查找开销越大（反映在 `HashMap` 的大多数操作上，包括 `get` 和 `put`）。设置初始容量时应考虑预期的条目数和负载因子，以尽量减少再哈希的次数：如果初始容量大于「最大条目数 ÷ 负载因子」，就永远不会发生再哈希。

如果要往 `HashMap` 中存入大量映射，预先用足够大的容量创建它，可以比让它按需自动再哈希更高效地存储这些映射。另外，大量使用具有相同 `hashCode()` 的键一定会拖慢任何哈希表的性能；为减轻这种影响，当键实现了 `Comparable` 时，本类会利用比较顺序来帮助打破平局。

**本实现不是同步的。** 如果多个线程并发访问一个哈希 map，并且至少有一个线程在结构上修改了 map，就必须在外部同步。（结构修改是指任何添加或删除一个或多个映射的操作；仅仅修改实例已经包含的键关联的值不属于结构修改。）通常通过同步在某个自然封装该 map 的对象上来实现。

如果不存在这样的对象，应该在创建时用 `Collections.synchronizedMap` 包装它，防止意外的非同步访问：

```java
Map<K, V> m = Collections.synchronizedMap(new HashMap<K, V>(...));
```

本类所有「集合视图方法」返回的迭代器都是**快速失败**的：在迭代器创建之后的任何时刻，如果 map 被结构修改（迭代器自身的 `remove` 方法除外），迭代器都会抛出 `ConcurrentModificationException`。这样，面对并发修改，迭代器会迅速、干净地失败，而不是在未来某个不确定的时间冒任意、不确定行为的风险。

需要注意，快速失败行为不能被保证。一般来说，在存在非同步并发修改时不可能做出任何硬性保证。快速失败迭代器只是尽最大努力抛出 `ConcurrentModificationException`。因此，依赖这个异常来保证程序正确性是错误的：**快速失败行为只应用于检测 bug。**

本类是集合框架（Java Collections Framework）的成员。类型参数 `K` 是映射维护的键的类型，`V` 是映射的值的类型。

常用成员可以按用途分组来看：

| 想做的事 | 成员 | 要点 |
|---|---|---|
| 创建 map | {{Jref java.util.HashMap#constructors}} | 无参、指定容量、指定容量与负载因子、从已有 `Map` 复制 |
| 存取单个键值 | {{Jref java.util.HashMap#put}}、{{Jref java.util.HashMap#get}} | `put` 返回旧值，`get` 缺失返回 `null` |
| 缺失时才写入 | {{Jref java.util.HashMap#putIfAbsent}}、{{Jref java.util.HashMap#computeIfAbsent}} | 键不存在或映射为 `null` 时生效 |
| 按键计算或合并 | {{Jref java.util.HashMap#compute}}、{{Jref java.util.HashMap#computeIfPresent}}、{{Jref java.util.HashMap#merge}} | 函数返回 `null` 时删除映射 |
| 判断与计数 | {{Jref java.util.HashMap#containsKey}}、{{Jref java.util.HashMap#containsValue}}、{{Jref java.util.HashMap#isEmpty}}、{{Jref java.util.HashMap#size}} | `containsValue` 需要线性扫描 |
| 删除 | {{Jref java.util.HashMap#remove}}、{{Jref java.util.HashMap#clear}} | 双参数 `remove` 只在值匹配时删除 |
| 条件替换 | {{Jref java.util.HashMap#replace}}、{{Jref java.util.HashMap#replaceAll}} | 单个键替换，或用函数批量替换 |
| 视图与遍历 | {{Jref java.util.HashMap#keySet}}、{{Jref java.util.HashMap#values}}、{{Jref java.util.HashMap#entrySet}}、{{Jref java.util.HashMap#forEach}} | 视图与 map 双向联动 |
| 复制 | {{Jref java.util.HashMap#clone}} | 浅拷贝，键值对象本身不复制 |
| 批量复制 | {{Jref java.util.HashMap#putAll}} | 覆盖同键的旧值 |

使用中几个常见的注意点：

- `get` 返回 `null` 既可能是键不存在，也可能是键被显式映射到了 `null`，需要区分时用 `containsKey` 或 `getOrDefault`。
- 允许 `null` 键，但一个 map 中只能有一个 `null` 键；值为 `null` 的条目不等于键不存在。
- 遍历中删除条目要走迭代器的 `remove`，或者在 `entrySet` 上遍历，直接 `map.remove` 会触发快速失败。
- 需要线程安全时用 `Collections.synchronizedMap` 包装，或改用并发容器。
- 需要按键有序时改用 `TreeMap`，需要保持插入顺序时改用 `LinkedHashMap`。

## 示例

**创建、存取与基本操作**

<!-- doctest java/util/HashMap/HashMapClassJob047.java#class-overview -->
```java
HashMap<String, Integer> scores = new HashMap<String, Integer>();
System.out.println("新建: " + scores);
// => 新建: {}
scores.put("alice", 90);
scores.put("bob", 85);
Integer previous = scores.put("alice", 95);
System.out.println("put(alice, 95) 旧值 -> " + previous);
// => put(alice, 95) 旧值 -> 90
System.out.println("alice -> " + scores.get("alice"));
// => alice -> 95
System.out.println("size -> " + scores.size());
// => size -> 2
System.out.println("containsKey(carol) -> " + scores.containsKey("carol"));
// => containsKey(carol) -> false
scores.remove("bob");
System.out.println("remove(bob) 后 size -> " + scores.size());
// => remove(bob) 后 size -> 1
```
<!-- /doctest -->

**null 键值、视图与常用函数式操作**

<!-- doctest java/util/HashMap/HashMapClassJob047.java#class-null-and-views -->
```java
HashMap<String, String> map = new HashMap<String, String>();
map.put(null, "null-key-value");
map.put("k", null);
System.out.println("get(null) -> " + map.get(null));
// => get(null) -> null-key-value
System.out.println("containsKey(k) -> " + map.containsKey("k"));
// => containsKey(k) -> true
System.out.println("containsValue(null) -> " + map.containsValue(null));
// => containsValue(null) -> true
System.out.println("getOrDefault(k, 默认) -> " + map.getOrDefault("k", "默认"));
// => getOrDefault(k, 默认) -> null
List<String> keys = new ArrayList<String>(map.keySet());
System.out.println("keySet 包含 null 键 -> " + keys.contains(null));
// => keySet 包含 null 键 -> true
Map<String, Integer> counts = new HashMap<String, Integer>();
String[] words = {"a", "b", "a", "c", "a"};
for (String w : words) {
    counts.merge(w, 1, Integer::sum);
}
System.out.println("merge 统计次数 -> " + new TreeMap<String, Integer>(counts));
// => merge 统计次数 -> {a=3, b=1, c=1}
String[] grouped = {"x", "y", "x"};
Map<String, List<String>> multi = new HashMap<String, List<String>>();
for (String g : grouped) {
    multi.computeIfAbsent(g, k -> new ArrayList<String>()).add(g);
}
System.out.println("computeIfAbsent 分组 x 的数量 -> " + multi.get("x").size());
// => computeIfAbsent 分组 x 的数量 -> 2
```
<!-- /doctest -->

{{Members java.util.HashMap}}

## 版本兼容性

下表逐行列出全部成员与重载的兼容情况：

{{Compat java.util.HashMap}}

{{MemberCompat java.util.HashMap}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Map`](../Map/index.md) —— 本类实现的接口与通用约定
- [`TreeMap`](../TreeMap/index.md) —— 按键排序的 `Map` 实现
- [`LinkedHashMap`](../LinkedHashMap/index.md) —— 维护插入顺序或访问顺序的 `Map` 实现
- [`Hashtable`](../Hashtable/index.md) —— 同步且不允许 `null` 键值的哈希表
- [`java.lang.Object#hashCode`](../../lang/Object/hashCode/index.md) —— 键的哈希与相等性约定
