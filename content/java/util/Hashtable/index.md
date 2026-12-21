---
title: Hashtable
compat: java.util.Hashtable
---

# Hashtable

**`Hashtable`** 是线程安全的哈希表实现，用来把键映射到值；任何非 `null` 对象都可以作键或值，键必须正确实现 `hashCode` 与 `equals`。

## 描述

`Hashtable` 实现一个哈希表（散列表），通过键快速查找对应的值。要能正确存取对象，用作键的对象必须实现 `hashCode` 和 `equals` 方法；`Hashtable` 不允许 `null` 键或 `null` 值，传入 `null` 会抛 `NullPointerException`。

```java
public class Hashtable<K, V> extends java.util.Dictionary<K, V> implements java.util.Map<K, V>, Cloneable, java.io.Serializable
```

一个 `Hashtable` 实例有两个影响性能的参数：**初始容量**（initial capacity）和**负载因子**（load factor）。容量是哈希表中桶（bucket）的数量，初始容量就是哈希表创建时的容量。哈希表采用开放结构：发生哈希冲突时，同一个桶会存放多个条目，查找时需要顺序比较。负载因子衡量哈希表在容量自动增加之前允许有多满。初始容量和负载因子只是给实现的提示，何时调用 `rehash()` 取决于具体实现。

默认负载因子 `0.75` 在时间与空间开销之间取得了较好的平衡。更高的值减少空间开销，但会增加查找条目的时间成本（`get`、`put` 等大多数操作都会受影响）。

初始容量在“浪费空间”和“需要耗时的 `rehash` 操作”之间权衡：如果初始容量大于哈希表最大条目数除以负载因子，就永远不会发生 `rehash`；但初始容量设得过高会浪费空间。如果要放入很多条目，预先用一个足够大的容量创建 `Hashtable`，可能比让它自动扩充更高效。

```java
Hashtable<String, Integer> numbers = new Hashtable<String, Integer>();
numbers.put("one", 1);
numbers.put("two", 2);
numbers.put("three", 3);
Integer n = numbers.get("two");
if (n != null) {
    System.out.println("two = " + n);
}
```

**集合视图与 fail-fast**：`keySet()`、`entrySet()`、`values()` 返回的集合视图由 `Hashtable` 本身支持，对表的修改会反映到视图里，反之亦然。视图返回的迭代器是 *fail-fast* 的：迭代器创建后，只要 `Hashtable` 被结构性修改（除了通过迭代器自己的 `remove` 方法），迭代器就会抛出 `ConcurrentModificationException`。这样在并发修改时能尽快失败，而不是在将来某个不确定的时刻产生任意、非确定性的行为。`keys()` 和 `elements()` 返回的 `Enumeration` 则**不是** fail-fast 的。

fail-fast 行为无法被绝对保证：在存在未同步并发修改时，不可能做出硬性承诺。迭代器只是在“尽力而为”的基础上抛 `ConcurrentModificationException`，因此不能依赖这个异常来保证程序正确性，它只适合用来检测 bug。

**线程安全与选型**：`Hashtable` 实现了 `Map` 接口，是 Java Collections Framework 的一员。与其它集合实现不同，`Hashtable` 的方法是同步的（`synchronized`）。如果不需要线程安全，建议使用 [`HashMap`](../HashMap/index.md) 代替；如果需要线程安全且并发度高的实现，建议使用 `java.util.concurrent.ConcurrentHashMap`。`Hashtable` 还保留了一些遗留方法：`contains(Object)` 与 `containsValue(Object)` 功能相同，`keys()` / `elements()` 分别对应 `keySet()` / `values()` 的枚举器版本。

常用成员一览：

| 操作 | 成员 | 说明 |
|---|---|---|
| 存入与读取 | {{Jref java.util.Hashtable#put}}、{{Jref java.util.Hashtable#get}} | 键值均不能为 `null`，`get` 找不到返回 `null` |
| 判断存在 | {{Jref java.util.Hashtable#containsKey}}、{{Jref java.util.Hashtable#containsValue}} | 按键或按值查找 |
| 删除与清空 | {{Jref java.util.Hashtable#remove-Object}}、{{Jref java.util.Hashtable#clear}} | 删除单个映射或全部清空 |
| 遍历 | {{Jref java.util.Hashtable#entrySet}}、{{Jref java.util.Hashtable#keySet}}、{{Jref java.util.Hashtable#forEach}} | 视图由表支持，迭代器 fail-fast |
| 原子式更新 | {{Jref java.util.Hashtable#compute}}、{{Jref java.util.Hashtable#computeIfAbsent}}、{{Jref java.util.Hashtable#computeIfPresent}}、{{Jref java.util.Hashtable#merge}} | 方法内部同步，适合读取-修改-写入 |
| 浅拷贝 | {{Jref java.util.Hashtable#clone}} | 复制表结构，不复制键值对象 |

## 示例

**基本存取与 null 限制**

<!-- doctest java/util/Hashtable/HashtableJob036Basics.java#class-overview -->
```java
Hashtable<String, Integer> numbers = new Hashtable<String, Integer>();
numbers.put("one", 1);
numbers.put("two", 2);
numbers.put("three", 3);
Integer n = numbers.get("two");
System.out.println("numbers.get(\"two\") -> " + n);
// => numbers.get("two") -> 2
System.out.println("numbers.containsKey(\"one\") -> " + numbers.containsKey("one"));
// => numbers.containsKey("one") -> true
System.out.println("numbers.containsKey(\"four\") -> " + numbers.containsKey("four"));
// => numbers.containsKey("four") -> false
System.out.println("numbers.size() -> " + numbers.size());
// => numbers.size() -> 3
try {
    numbers.put("four", null);
} catch (NullPointerException ex) {
    System.out.println("put(\"four\", null) -> " + ex.getClass().getName());
// => put("four", null) -> java.lang.NullPointerException
}
try {
    numbers.get(null);
} catch (NullPointerException ex) {
    System.out.println("get(null) -> " + ex.getClass().getName());
// => get(null) -> java.lang.NullPointerException
}
Method put = Hashtable.class.getMethod("put", Object.class, Object.class);
System.out.println("Hashtable.put 带 synchronized -> " + Modifier.isSynchronized(put.getModifiers()));
// => Hashtable.put 带 synchronized -> true
```
<!-- /doctest -->

**集合视图由表支持**

<!-- doctest java/util/Hashtable/HashtableJob036Basics.java#class-views -->
```java
Hashtable<String, Integer> table = new Hashtable<String, Integer>();
table.put("b", 2);
table.put("a", 1);
table.put("c", 3);
System.out.println("keySet 按字母排序后 -> " + new TreeSet<String>(table.keySet()));
// => keySet 按字母排序后 -> [a, b, c]
System.out.println("entrySet 大小 -> " + table.entrySet().size());
// => entrySet 大小 -> 3
table.keySet().remove("b");
System.out.println("从 keySet 删除 \"b\" 后 table.containsKey(\"b\") -> " + table.containsKey("b"));
// => 从 keySet 删除 "b" 后 table.containsKey("b") -> false
System.out.println("删除后 size() -> " + table.size());
// => 删除后 size() -> 2
```
<!-- /doctest -->

{{Members java.util.Hashtable}}

## 版本兼容性

{{Compat java.util.Hashtable}}

{{MemberCompat java.util.Hashtable}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`HashMap`](../HashMap/index.md) —— 不要求线程安全时优先使用
- `java.util.concurrent.ConcurrentHashMap` —— 需要高并发线程安全时使用
