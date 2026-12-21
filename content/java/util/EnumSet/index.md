---
title: EnumSet
compat: java.util.EnumSet
---

# EnumSet

**`EnumSet`** 是专门为枚举类型设计的 `Set` 实现：集合中所有元素都必须来自同一个枚举类型，内部用位向量表示，空间极其紧凑，所有基本操作都是常数时间。

## 描述

`EnumSet` 是用于枚举类型的专用 `Set` 实现。枚举集合的所有元素都必须来自创建集合时显式或隐式指定的单一枚举类型。`EnumSet` 内部用位向量表示，这种表示极其紧凑高效，其空间与时间性能足以让它作为传统基于 `int` 的「位标志」的高质量、类型安全替代品。即使批量操作（例如 `containsAll`、`retainAll`），只要参数也是枚举集合，执行起来也会非常快。

[`iterator`](../Collection/iterator/index.md) 返回的迭代器按元素的**自然顺序**（枚举常量的声明顺序）遍历。返回的迭代器是**弱一致的**：它从不抛 `ConcurrentModificationException`，迭代进行中对集合所做的修改可能反映、也可能不反映在结果里。

**不允许 `null` 元素。** 尝试插入 `null` 元素会抛 `NullPointerException`；但测试某个 `null` 元素是否存在、或移除 `null` 元素则会正常工作，不会抛异常。

和大多数集合实现一样，`EnumSet` **不同步**。如果多个线程并发访问一个枚举集合，并且至少有一个线程修改了它，就必须在外部同步。通常做法是在自然封装了该集合的某个对象上同步；如果不存在这样的对象，就应该用 `Collections.synchronizedSet` 把集合「包装」起来，最好在创建时就包好，以防意外的非同步访问：

```java
Set<MyEnum> s = Collections.synchronizedSet(EnumSet.noneOf(MyEnum.class));
```

实现说明：所有基本操作都在常数时间完成，很可能（但并不保证）比 `HashSet` 的对应操作快得多。即使批量操作，只要参数也是枚举集合，同样是常数时间。

`EnumSet` 是抽象类，没有公开构造器，只能通过静态工厂方法创建。本类是 Java 集合框架的成员。

```java
public abstract class EnumSet<E> extends java.util.AbstractSet<E> implements Cloneable, java.io.Serializable
```

成员按用途分组：

| 想做的事 | 成员 | 要点 |
|---|---|---|
| 创建空集合 | {{Jref java.util.EnumSet#noneOf}} | 指定枚举类，初始大小为 0 |
| 创建全集 | {{Jref java.util.EnumSet#allOf}} | 包含该枚举的全部常量 |
| 按元素创建 | {{Jref java.util.EnumSet#of}} | 1 到 5 个定参重载，外加一个可变参数重载 |
| 取区间 | {{Jref java.util.EnumSet#range}} | 含两端，`from` 不能排在 `to` 之后 |
| 复制 | {{Jref java.util.EnumSet#copyOf}} | 从 `EnumSet` 或普通 `Collection` 复制 |
| 取补集 | {{Jref java.util.EnumSet#complementOf}} | 同一枚举类型中不在给定集合里的全部元素 |
| 克隆 | {{Jref java.util.EnumSet#clone}} | 返回独立的副本 |

## 示例

**创建、判存、按声明顺序迭代与 `null` 行为**

<!-- doctest java/util/EnumSet/EnumSetJob080.java#class-overview -->
```java
EnumSet<Day> weekend = EnumSet.of(Day.SAT, Day.SUN);
System.out.println("weekend = " + weekend);
// => weekend = [SAT, SUN]
System.out.println("contains(MON) = " + weekend.contains(Day.MON));
// => contains(MON) = false
System.out.println("迭代顺序按枚举声明 = " + EnumSet.of(Day.SUN, Day.MON, Day.FRI));
// => 迭代顺序按枚举声明 = [MON, FRI, SUN]
try {
    weekend.add(null);
} catch (NullPointerException e) {
    System.out.println("插入 null 抛 " + e.getClass().getSimpleName());
// => 插入 null 抛 NullPointerException
}
System.out.println("测试 null 存在性返回 = " + weekend.contains(null));
// => 测试 null 存在性返回 = false
```
<!-- /doctest -->

`EnumSet.of` 创建出的集合打印为 `[SAT, SUN]`，遍历顺序始终按枚举常量声明顺序，即使传入顺序是 `SUN, MON, FRI`；插入 `null` 抛 `NullPointerException`，而查询 `contains(null)` 正常返回 `false`。

{{Members java.util.EnumSet}}

## 版本兼容性

{{Compat java.util.EnumSet}}

{{MemberCompat java.util.EnumSet}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [EnumMap](../EnumMap/index.md) —— 以枚举类型为键的专用映射
- [`Enum`](../../lang/Enum/index.md) —— 枚举常量的公共父类，`compareTo` 决定自然顺序
