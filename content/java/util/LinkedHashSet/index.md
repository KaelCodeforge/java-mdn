---
title: LinkedHashSet
compat: java.util.LinkedHashSet
---

# LinkedHashSet

**`LinkedHashSet`** 是哈希表加链表实现的 `Set`：元素依然不重复、按哈希快速查找，但遍历时按元素的插入顺序输出。

## 描述

`LinkedHashSet` 是 `Set` 接口的哈希表加链表实现，具有可预测的迭代顺序。它与 `HashSet` 的区别在于它内部维护着一条贯穿所有条目的双向链表。这条链表定义了迭代顺序，也就是元素被**插入**集合时的顺序（插入顺序）。注意，如果某个元素被**重新插入**集合，插入顺序**不受影响**：所谓重新插入，是指调用 `s.add(e)` 之前 `s.contains(e)` 立刻就会返回 `true` 的情况。

```java
public class LinkedHashSet<E>
    extends HashSet<E>
    implements Set<E>, Cloneable, java.io.Serializable
```

类型参数 `E` 是这个集合维护的元素类型。

本实现让调用方摆脱 `HashSet` 那种未指定、通常很混乱的顺序，同时又不必付出 `TreeSet` 更高的代价。它还可以用来复制一个集合，并让副本与原集合保持相同顺序，无论原集合是哪种实现：

```java
void foo(Set s) {
    Set copy = new LinkedHashSet(s);
    ...
}
```

当一个模块接收集合作为输入、复制它、之后再返回顺序由这个副本决定的结果时，这种手法特别有用：调用方通常希望拿到的东西与自己传入时的顺序一致。

### 性能

本类提供 `Set` 的全部可选操作，并允许 `null` 元素。与 `HashSet` 一样，在哈希函数能把元素正确分散到各桶的前提下，基本操作（`add`、`contains` 和 `remove`）都具有常数时间性能。由于维护链表有额外开销，性能可能略低于 `HashSet`，但有一个例外：对 `LinkedHashSet` 的迭代所需时间与集合的**大小**成正比，与容量无关；而对 `HashSet` 的迭代通常更昂贵，所需时间与**容量**成正比。

链式哈希集合有两个影响性能的参数：**初始容量**和**负载因子**，它们的定义与 `HashSet` 完全相同。不过初始容量取值过高的代价对本类没有对 `HashSet` 那么严重，因为本类的迭代时间不受容量影响。

### 同步与快速失败

**本实现不是同步的。** 如果多个线程并发访问一个链式哈希集合，并且至少有一个线程修改了集合，就必须在外部同步。通常通过同步在某个自然封装该集合的对象上来实现。如果不存在这样的对象，应该在创建时用 `Collections.synchronizedSet` 包装它，防止偶然的非同步访问：

```java
Set s = Collections.synchronizedSet(new LinkedHashSet(...));
```

`iterator` 方法返回的迭代器是 **fail-fast** 的：迭代器创建之后，只要集合以除迭代器自身 `remove` 方法之外的任何方式被修改，迭代器就会抛出 `ConcurrentModificationException`。这样面对并发修改时，迭代器会迅速而干净地失败，而不是在未来某个不确定的时刻冒风险产生任意、不确定的行为。

需要注意，迭代器的 fail-fast 行为无法被保证：一般而言，在存在非同步并发修改时不可能做出任何硬性保证。fail-fast 迭代器只是尽最大努力抛出 `ConcurrentModificationException`。因此，写依赖这个异常来保证程序正确性的代码是错的：fail-fast 行为只应该用来检测 bug。

本类是 Java 集合框架的成员。

## 示例

**保持插入顺序，重复添加不改变位置**

<!-- doctest java/util/LinkedHashSet/LinkedHashSetJob096.java#class-overview -->
```java
LinkedHashSet<String> ordered = new LinkedHashSet<String>();
ordered.add("banana");
ordered.add("apple");
ordered.add("cherry");
System.out.println("插入顺序: " + ordered);
// => 插入顺序: [banana, apple, cherry]
ordered.add("banana");
System.out.println("重复 add 不改变顺序: " + ordered);
// => 重复 add 不改变顺序: [banana, apple, cherry]
LinkedHashSet<String> copy = new LinkedHashSet<String>(ordered);
System.out.println("复制后顺序不变: " + copy);
// => 复制后顺序不变: [banana, apple, cherry]
```
<!-- /doctest -->

**从另一个集合复制时保留原顺序并去重**

<!-- doctest java/util/LinkedHashSet/LinkedHashSetJob096.java#constructors-collection -->
```java
List<String> source = Arrays.asList("z", "a", "m", "a");
LinkedHashSet<String> fromCollection = new LinkedHashSet<String>(source);
System.out.println("从集合复制（去重并保持首次出现顺序）: " + fromCollection);
// => 从集合复制（去重并保持首次出现顺序）: [z, a, m]
try {
    new LinkedHashSet<String>((Collection<String>) null);
} catch (NullPointerException e) {
    System.out.println("集合为 null: " + e.getClass().getSimpleName());
// => 集合为 null: NullPointerException
}
```
<!-- /doctest -->

{{Members java.util.LinkedHashSet}}

## 版本兼容性

{{Compat java.util.LinkedHashSet}}

{{MemberCompat java.util.LinkedHashSet}}

## 参见

- [`HashSet`](../HashSet/index.md) —— 不保证顺序、迭代性能与容量相关的哈希集合
- [`LinkedHashMap`](../LinkedHashMap/index.md) —— 同为哈希表加链表的 `Map`，顺序同样可预测
- [`Set`](../Set/index.md) —— 本类实现的接口
- [`java.util`](../index.md) —— 本包全部类型
