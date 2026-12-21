---
title: HashSet
compat: java.util.HashSet
---

# HashSet

**`HashSet`** 是用哈希表（底层实际是一个 `HashMap` 实例）实现的 `Set`：元素不重复、允许 `null`、不保证迭代顺序，判断存在与增删元素基本是常数时间。

## 描述

`HashSet` 实现 `Set` 接口，内部用 `HashMap` 的键保存元素（值是一个共享的占位对象）。它对集合的迭代顺序不做任何保证，尤其不保证顺序随时间保持不变。本类允许 `null` 元素。

在哈希函数能把元素均匀分散到各个桶的前提下，基本操作（`add`、`remove`、`contains`、`size`）都提供常数时间性能。遍历整个集合所需的时间，与「`HashSet` 实例的大小（元素个数）加上底层 `HashMap` 实例的容量（桶的数量）」成正比。因此，如果在意迭代性能，不要把初始容量设得太大，也不要把负载因子设得太低。

**注意：这个实现不同步。** 多个线程并发访问一个哈希集合、并且至少有一个线程修改了它时，必须在外部同步。通常的做法是在自然封装了该集合的某个对象上同步；如果没有这样的对象，就应该用 `Collections.synchronizedSet` 把集合「包装」起来，并且最好在创建时就包好，避免偶然的非同步访问：

```java
Set<String> s = Collections.synchronizedSet(new HashSet<String>());
```

`iterator` 方法返回的迭代器是 **fail-fast** 的：在迭代器创建之后，只要集合以除迭代器自身 `remove` 方法之外的任何方式被修改，迭代器就会抛出 `ConcurrentModificationException`。这样面对并发修改时，迭代器会迅速而干净地失败，而不是在将来某个不确定的时刻冒风险产生任意的、不确定的行为。

需要注意，迭代器的 fail-fast 行为无法被保证：一般而言，在存在非同步并发修改时不可能做出任何硬性保证。fail-fast 迭代器只是尽最大努力抛出 `ConcurrentModificationException`。因此，写依赖这个异常来保证程序正确性的代码是错的：fail-fast 行为只应该用来检测 bug。

本类是 Java 集合框架的成员。类型参数 `E` 表示本集合维护的元素类型。

## 语法

```java
public class HashSet<E> extends java.util.AbstractSet<E> implements java.util.Set<E>, Cloneable, java.io.Serializable
```

## 成员一览

| 用途 | 成员 | 说明 |
|---|---|---|
| 构造 | [`HashSet(...)`](constructors/index.md) | 默认、按容量、按容量与负载因子、从集合复制 |
| 加入 | {{Jref java.util.HashSet#add}} | 已存在时不改变集合并返回 `false` |
| 判断存在 | {{Jref java.util.HashSet#contains}} | 按 `equals` 比较 |
| 删除 | {{Jref java.util.HashSet#remove}} | 不存在时返回 `false` |
| 清空 | {{Jref java.util.HashSet#clear}} | 移除全部元素 |
| 遍历 | {{Jref java.util.HashSet#iterator}} | 顺序不保证，fail-fast |
| 并行遍历 | {{Jref java.util.HashSet#spliterator}} | 延迟绑定、fail-fast，报告 `SIZED` 与 `DISTINCT` |
| 大小 | {{Jref java.util.HashSet#size}}、{{Jref java.util.HashSet#isEmpty}} | 元素个数与判空 |
| 复制 | {{Jref java.util.HashSet#clone}} | 浅拷贝，元素对象本身不复制 |

## 示例

**去重与 `null` 元素**

<!-- doctest java/util/HashSet/HashSetJob072.java#class-overview -->
```java
List<String> words = new ArrayList<String>(Arrays.asList("apple", "banana", "apple", "cherry", "banana"));
HashSet<String> unique = new HashSet<String>(words);
System.out.println("5 个词去重后 size=" + unique.size() + "，内容(排序后)=" + sorted(unique));
// => 5 个词去重后 size=3，内容(排序后)=[apple, banana, cherry]
System.out.println("重复出现过的 apple 只留一份: " + unique.contains("apple"));
// => 重复出现过的 apple 只留一份: true
HashSet<String> withNull = new HashSet<String>();
withNull.add(null);
withNull.add("x");
System.out.println("HashSet 允许 null 元素: contains(null)=" + withNull.contains(null) + "，size=" + withNull.size());
// => HashSet 允许 null 元素: contains(null)=true，size=2
```
<!-- /doctest -->

同一个词重复出现只保留一份；`HashSet` 允许放入 `null`，`contains(null)` 也能查到它。

**迭代顺序不保证**

不要依赖 `HashSet` 的打印或遍历顺序。需要固定顺序时，先收集再排序，或者换用有序集合：

```java
HashSet<String> set = new HashSet<String>(Arrays.asList("b", "a", "c"));
List<String> sorted = new ArrayList<String>(set);
Collections.sort(sorted);          // 先排序，再展示
Set<String> ordered = new TreeSet<String>(set);  // 或换成有序集合
```

{{Members java.util.HashSet}}

## 版本兼容性

{{Compat java.util.HashSet}}

{{MemberCompat java.util.HashSet}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`java.util.Set`](../Set/index.md)：`HashSet` 实现的接口
- [`java.util.HashMap`](../HashMap/index.md)：底层用来存储元素的哈希映射
- [`java.util.Collection`](../Collection/index.md)：集合框架的根接口
- [`java.lang.Object#equals`](../../lang/Object/index.md)：判重依赖的相等约定，重写 `equals` 时记得同时重写 `hashCode`，否则哈希集合会表现异常
