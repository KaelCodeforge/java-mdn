---
title: WeakHashMap
compat: java.util.WeakHashMap
---

# WeakHashMap

**`WeakHashMap`** 是基于哈希表的 `Map` 实现，它的键是**弱键**：当某个键不再被普通方式使用时，对应的条目会被自动移除。

## 描述

`WeakHashMap` 是基于哈希表的 `Map` 接口实现，具有**弱键**（weak keys）。更准确地说，map 中保留了某个键的映射，并不会阻止垃圾回收器丢弃这个键（即让它可以被终结、完成终结、然后被回收）。一旦键被丢弃，它的条目实际上就从 map 中移除了，因此 `WeakHashMap` 的行为和一些其他 `Map` 实现有些不同。

```java
public class WeakHashMap<K, V> extends java.util.AbstractMap<K, V> implements java.util.Map<K, V>
```

**基本性质**

- 同时支持 `null` 值和 `null` 键。
- 性能特征与 `HashMap` 类似，也有相同的效率参数：**初始容量**（initial capacity）和**负载因子**（load factor）。
- 和大多数集合类一样，**不是同步的**。需要线程安全时可以借助 `Collections.synchronizedMap` 构造一个同步包装版本的 `WeakHashMap`。

**适用的键类型**

这个类主要面向 `equals` 方法用 `==` 判断对象同一性的键对象。这样的键一旦被丢弃就永远无法再创建出来，所以之后不可能去查找这个键并被“条目已经被移除了”弄糊涂。它也能与 `equals` 不基于对象同一性的键对象（例如 `String` 实例）完全正常地工作；只是对于这类可以重新创建的键，其条目在键被丢弃后自动移除的行为可能会令人困惑。

**与垃圾回收器的关系**

`WeakHashMap` 的行为部分取决于垃圾回收器的动作，所以一些熟悉的（虽然并非必需的）`Map` 不变式对这个类并不成立。由于垃圾回收器随时可能丢弃键，`WeakHashMap` 的行为就像一个未知线程在悄悄删除条目。特别是：即使对一个 `WeakHashMap` 实例加锁，并且不调用任何修改方法，也可能出现：

| 现象 | 表现 |
|---|---|
| `size` 随时间返回更小的值 | 条目可能在两次调用之间被清理 |
| `isEmpty` 先返回 `false` 后返回 `true` | 所有键都被回收后表变空 |
| 对某个键 `containsKey` 先 `true` 后 `false` | 键被回收后条目消失 |
| `get` 对某个键先返回值、之后返回 `null` | 键被回收后不再能查到 |
| `put` 返回 `null`，`remove` 表现得像键早已不存在 | 之前看似在表中的键可能已失效 |
| 连续查看键集、值集合、条目集得到越来越少的元素 | 失效条目被逐次跳过或清理 |

**弱引用的存储方式**

`WeakHashMap` 中的每个键对象都以弱引用（`WeakReference`）的 referent 形式间接存储。因此，只有当指向某个键的弱引用（既包括 map 内部的，也包括 map 外部的）都被垃圾回收器清除之后，这个键才会被自动移除。

**实现注意**

值对象是被普通的**强引用**持有的。因此要小心：值对象不能直接或间接地强引用它自己的键，否则这个键就无法被丢弃。注意，值对象可以通过 `WeakHashMap` 本身间接引用到自己的键：某个值对象可能强引用另一个键对象，而那个键关联的值对象又强引用第一个值对象的键。如果值对象不依赖 map 对它们保持强引用，一种处理方式是在插入前把值本身包进 `WeakReference`，例如 `m.put(key, new WeakReference(value))`，然后在每次 `get` 时解包。

**迭代器的 fail-fast 行为**

这个类所有“集合视图方法”返回的集合，其迭代器都是 **fail-fast** 的：如果在迭代器创建之后，map 被以任何方式结构性修改（迭代器自身的 `remove` 方法除外），迭代器就会抛出 `ConcurrentModificationException`。这样面对并发修改时迭代器会快速而干净地失败，而不是在不确定的时间冒任意、非确定性行为的风险。

需要注意的是，fail-fast 行为不能作为硬保证：一般来说，在存在非同步并发修改的情况下不可能做出任何硬保证。fail-fast 迭代器只是尽最大努力抛出 `ConcurrentModificationException`。因此，编写依赖这个异常来保证正确性的程序是错误的：**fail-fast 行为应当只用于检测 bug**。

`WeakHashMap` 是 Java Collections Framework 的一员。

**类型参数**

- `K`：这个 map 维护的键的类型。
- `V`：这个 map 映射的值的类型。

## 示例

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#WeakHashMap-overview -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
String key = new String("甲");
map.put(key, 1);
System.out.println("键还被强引用时 get: " + map.get(key) + "，size: " + map.size());
// => 键还被强引用时 get: 1，size: 1
map.put(null, 0);
System.out.println("支持 null 键: " + map.get(null));
// => 支持 null 键: 0
System.out.println("三种视图的 size: " + map.keySet().size() + "/" + map.values().size() + "/" + map.entrySet().size());
// => 三种视图的 size: 2/2/2
```
<!-- /doctest -->

## 成员一览

{{Members java.util.WeakHashMap}}

## 版本兼容性

{{Compat java.util.WeakHashMap}}

{{MemberCompat java.util.WeakHashMap}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`HashMap`](../HashMap/index.md)：同样的哈希表结构，但键是强引用
- [`IdentityHashMap`](../IdentityHashMap/index.md)：用 `==` 比较键的另一种 map 实现
- [`AbstractMap`](../AbstractMap/index.md)：`WeakHashMap` 继承的骨架实现
- [`AbstractCollection`](../AbstractCollection/index.md)：键集、值集合、条目集视图所基于的骨架实现
