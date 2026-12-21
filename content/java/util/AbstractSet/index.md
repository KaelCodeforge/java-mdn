---
title: AbstractSet
compat: java.util.AbstractSet
---

# AbstractSet

**`AbstractSet<E>`** 是 `Set` 接口的**骨架实现**：它继承自 `AbstractCollection`，补上了 `Set` 要求的一致性语义（按元素内容判断相等与求哈希码），自定义集合只需继承它并实现 `iterator()`、`size()` 等基本方法，不必从零实现整个 `Set` 接口。

## 描述

这个类为 `Set` 接口提供骨架实现，目的是把实现一个集合类所需的工作量降到最低。

通过继承 `AbstractSet` 来实现一个集合，过程与继承 `AbstractCollection` 实现 `Collection` 完全相同，唯一的区别是：子类里的所有方法和构造器都必须遵守 `Set` 接口额外施加的约束。例如，`add` 方法不允许把同一个对象的多个实例（按 `equals` 判断相等）加入集合。

类型参数 `E` 是该集合维护的元素类型。

官方类文档特别指出：这个类没有重写 `AbstractCollection` 里的任何实现，只是新增了 `equals` 与 `hashCode` 的实现。此外，本类源码里还提供了带大小比较优化的 {{Jref java.util.AbstractSet#removeAll}} 实现，详见该成员页。

`AbstractSet` 的 `equals` 与 `hashCode` 定义与 `Set` 接口规范一致，与具体实现无关：两个集合元素相同、大小相同就相等，不管它们分别是 `HashSet`、`TreeSet` 还是继承本类的自定义集合；哈希值定义为集合中所有元素哈希值之和（`null` 元素记作 0）。子类只要正确定义元素相等性，就能自动满足 `equals` / `hashCode` 约定。

- {{Jref java.util.AbstractSet#equals}} 先比较引用（同一对象直接返回 `true`），再要求对方也是 `Set` 且大小相同，最后用 `containsAll` 逐个检查成员。`Set` 的 `add` 必须拒绝重复元素，这一点由子类保证，骨架实现不管。
- {{Jref java.util.AbstractSet#hashCode}} 遍历集合累加每个非 `null` 元素的 `hashCode()`，与遍历顺序无关。
- {{Jref java.util.AbstractSet#removeAll}} 先比较本集合与指定集合的大小，从较小的一方迭代，把出现在指定集合里的元素删掉；如果指定集合也是 `Set`，效果就是两个集合的非对称差集。
- {{Jref java.util.AbstractSet#AbstractSet}} 是唯一的构造器，声明为 `protected`，只能由子类构造器隐式或显式调用 `super()`，不能直接实例化本类。

`AbstractSet` 是 Java Collections Framework 的一员；JDK 中的 `HashSet`、`TreeSet`、`EnumSet` 等都直接或间接继承自它。更多通用操作（`contains`、`remove`、`toArray`、`toString` 等）来自父类 `AbstractCollection`。

```java
public abstract class AbstractSet<E> extends java.util.AbstractCollection<E> implements java.util.Set<E>
```

## 示例

下面的 `ArraySet` 只实现了 `iterator()`、`size()` 和遵守 `Set` 约束的 `add`，就自动拥有了 `equals`、`hashCode`、`removeAll` 以及来自 `AbstractCollection` 的 `contains`、`remove`、`toString` 等方法：

<!-- doctest java/util/AbstractSet/AbstractSetBasics.java#AbstractSet-class -->
```java
ArraySet<String> classEmpty = new ArraySet<String>();
System.out.println("空集合: " + classEmpty + "，isEmpty=" + classEmpty.isEmpty());
// => 空集合: []，isEmpty=true
ArraySet<String> colors = setOf(Arrays.asList("red", "green", "blue"));
System.out.println("加入三个元素: " + colors + "，size=" + colors.size());
// => 加入三个元素: [red, green, blue]，size=3
System.out.println("重复 add 同一个元素返回: " + colors.add("green") + "，size 仍为: " + colors.size());
// => 重复 add 同一个元素返回: false，size 仍为: 3
System.out.println("contains red: " + colors.contains("red") + "，remove red: " + colors.remove("red") + "，剩余: " + colors);
// => contains red: true，remove red: true，剩余: [green, blue]
HashSet<String> another = new HashSet<String>(Arrays.asList("blue", "green"));
System.out.println("与另一个 Set 实现 equals: " + colors.equals(another) + "，hashCode 相同: " + (colors.hashCode() == another.hashCode()));
// => 与另一个 Set 实现 equals: true，hashCode 相同: true
```
<!-- /doctest -->

它与 JDK 自带的 `HashSet` 装同样的元素时彼此 `equals` 且 `hashCode` 相同，体现了 `AbstractSet` 按内容定义相等与哈希的语义。

{{Members java.util.AbstractSet}}

## 版本兼容性

{{Compat java.util.AbstractSet}}

{{MemberCompat java.util.AbstractSet}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`AbstractCollection`](../AbstractCollection/index.md) —— 本类的父类，`Set` 之外的集合骨架实现
- [`Set`](../Set/index.md) —— 本类实现的接口，规定了 `equals` 与 `add` 的约束
- [`HashSet`](../HashSet/index.md) —— 继承本类的常用实现
