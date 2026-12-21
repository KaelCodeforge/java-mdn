---
title: Collection
compat: java.util.Collection
---

# Collection

**`Collection`** 是集合层次结构的根接口：它代表一组对象，称为它的**元素**。有的集合允许重复元素，有的不允许；有的有序，有的无序。

## 描述

JDK 不提供这个接口的直接实现，而是提供更具体的子接口的实现，例如 `Set` 和 `List`。这个接口通常用于传递集合，并在希望获得最大通用性的地方操作它们。

```java
public interface Collection<E> extends Iterable<E>
```

**包或多重集**（允许重复元素的无序集合）应当直接实现这个接口。

所有通用 `Collection` 实现类（通常通过某个子接口间接实现 `Collection`）应当提供两个「标准」构造器：一个无参构造器，创建空集合；一个接收单个 `Collection` 参数的构造器，创建与参数包含相同元素的新集合。后一个构造器实际上让用户可以复制任意集合，得到所需实现类型的等价集合。接口无法包含构造器，因此这只能作为约定，但 Java 平台库中的所有通用集合实现都遵守它。

这个接口里的**破坏性方法**（修改所操作集合的方法）规定：如果集合不支持该操作，就抛出 `UnsupportedOperationException`。即使调用不会对集合产生任何效果，这些方法也**可以**（但不要求）抛出这个异常。例如在不支持修改的集合上调用 `addAll`，如果待添加的集合为空，可以不抛异常，也可以抛异常。

### 元素限制与可选操作

有些集合实现对其可容纳的元素有限制。例如有的禁止 `null` 元素，有的限制元素类型。尝试添加不合格的元素会抛出未检查异常，通常是 `NullPointerException` 或 `ClassCastException`。尝试查询不合格元素是否存在时，可以抛异常，也可以直接返回 `false`：不同实现行为不同。更一般地说，对一个不合格元素执行操作，只要不会导致该元素被插入集合，就可以由实现决定是抛异常还是成功。这类异常在接口规范中标记为「可选（optional）」。

### 同步与并发

每个集合自行决定同步策略。如果没有实现给出更强的保证，在一个正被其他线程修改的集合上调用任何方法，都可能产生未定义行为：包括直接调用、把集合传给可能调用的方法，以及用已有迭代器检查集合。

### 与 equals 的关系

集合框架接口中的许多方法都是按 `equals` 的语义定义的。例如 `contains(o)` 规定：当且仅当集合中存在至少一个元素 `e` 满足 `(o == null ? e == null : o.equals(e))` 时返回 `true`。但这一规定**不**意味着以非 `null` 参数 `o` 调用 `contains` 一定会对每个元素调用 `o.equals(e)`：实现可以优化，例如先比较两个元素的哈希值（`Object.hashCode` 约定保证哈希值不同的两个对象一定不相等）。更一般地说，集合框架接口的实现可以在认为合适的地方利用底层 `Object` 方法的规定行为。

有些会递归遍历集合的操作，在集合直接或间接包含自身时可能抛出异常，包括 `clone()`、`equals()`、`hashCode()` 和 `toString()`。实现可以选择处理这种自引用情况，但目前大多数实现都不处理。

关于默认实现：继承或自定义的默认方法实现不应用任何同步协议；如果某个 `Collection` 实现有特定的同步协议，它必须覆写这些默认实现来应用该协议。类型参数 `E` 表示集合中元素的类型。

本接口是 Java Collections Framework 的成员。

{{Members java.util.Collection}}

## 示例

**一个集合的基本操作**

<!-- doctest java/util/Collection/CollectionJob058.java#class-overview -->
```java
Collection<String> fruits = new ArrayList<String>();
System.out.println("add apple: " + fruits.add("apple"));
// => add apple: true
fruits.add("banana");
System.out.println("size: " + fruits.size());
// => size: 2
System.out.println("contains banana: " + fruits.contains("banana"));
// => contains banana: true
fruits.remove("apple");
System.out.println("remove 后: " + fruits);
// => remove 后: [banana]
System.out.println("isEmpty: " + fruits.isEmpty());
// => isEmpty: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection}}

{{MemberCompat java.util.Collection}}

## 参见

- [`java.util`](../index.md)：本包全部类型
- [`List`](../List/index.md)：有序、可重复、按索引访问的集合
- [`Set`](../Set/index.md)：不允许重复元素的集合
- [`Map`](../Map/index.md)：键值映射
- [`AbstractCollection`](../AbstractCollection/index.md)：`Collection` 的骨架实现
- [`Iterable`](../../lang/Iterable/index.md)：`Collection` 继承的父接口
