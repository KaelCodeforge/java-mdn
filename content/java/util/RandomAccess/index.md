---
title: RandomAccess
compat: java.util.RandomAccess
---

# RandomAccess

**`RandomAccess`** 是 `List` 实现用来声明「支持快速（通常是常数时间）随机访问」的标记接口。通用算法在遍历或操作列表前用 `instanceof RandomAccess` 判断这一点，再选择更合适的实现方式：对随机访问列表用下标循环，对顺序访问列表用迭代器。

```java
public interface RandomAccess
```

## 描述

`RandomAccess` 没有声明任何方法，它是一个纯粹的**标记接口**（marker interface）：实现它表示列表的下标访问足够便宜，算法可以放心地按位置反复 `get(i)`。

**它的主要用途是让通用算法改变策略。** 对随机访问列表（例如 `ArrayList`）最合适的算法，用在顺序访问列表（例如 `LinkedList`）上可能产生平方级的复杂度。因此通用列表算法被鼓励在套用某种算法之前，先用 `instanceof` 检查列表是否实现了这个接口；如果是顺序访问列表，就换一种保证可接受性能的实现方式。

**判断标准。** javadoc 也承认随机访问与顺序访问的界限往往是模糊的：有些 `List` 实现在规模极大时访问时间是渐近线性的，但实际使用中近似常数时间，这样的实现通常也应该实现 `RandomAccess`。官方给出的经验法则是：对类的典型实例，如果这个循环

```java
for (int i = 0, n = list.size(); i < n; i++)
    list.get(i);
```

比基于迭代器的循环

```java
for (Iterator i = list.iterator(); i.hasNext(); )
    i.next();
```

跑得更快，该 `List` 实现就应当实现 `RandomAccess`。

**标准库里的典型实现。**

| 实现 | 是否实现 `RandomAccess` | 原因 |
|---|---|---|
| `ArrayList` | 是 | 底层数组，下标访问是常数时间 |
| `LinkedList` | 否 | 双向链表，按下标查找需要从头或尾逐个走 |
| `Arrays.asList` 返回的固定大小列表 | 是 | 底层数组包装 |
| `Collections.singletonList`、`Collections.emptyList` | 是 | 元素极少或没有，访问代价可忽略 |
| `Collections.unmodifiableList` 等包装 | 视被包装列表而定 | 被包装列表实现则包装也实现 |

本接口是 Java Collections Framework 的成员。

**怎么写。** 自己实现基于数组或其它支持 `O(1)` 下标访问结构的 `List` 时，在 `implements` 列表里加上 `RandomAccess`；在写接收 `List` 的通用工具方法时，对 `list instanceof RandomAccess` 分支使用下标循环，否则使用增强 for 或迭代器。需要说明的是，标记本身不做任何校验：如果一个顺序访问列表误实现了它，算法仍然能运行，只是可能退化成很慢的平方级行为。

## 示例

**标记接口本身没有方法**

<!-- doctest java/util/RandomAccess/RandomAccessBasics.java#RandomAccess-class -->
```java
System.out.println("RandomAccess 是接口 -> " + RandomAccess.class.isInterface());
// => RandomAccess 是接口 -> true
System.out.println("自身声明的方法数 -> " + RandomAccess.class.getDeclaredMethods().length);
// => 自身声明的方法数 -> 0
```
<!-- /doctest -->

**ArrayList 与 LinkedList 对标记的区别**

<!-- doctest java/util/RandomAccess/RandomAccessBasics.java#RandomAccess-arraylist -->
```java
List<Integer> arrayList = new ArrayList<Integer>(Arrays.asList(1, 2, 3, 4));
System.out.println("ArrayList 实现 RandomAccess -> " + (arrayList instanceof RandomAccess));
// => ArrayList 实现 RandomAccess -> true
```
<!-- /doctest -->

**LinkedList 不实现标记**

<!-- doctest java/util/RandomAccess/RandomAccessBasics.java#RandomAccess-linkedlist -->
```java
List<Integer> linkedList = new LinkedList<Integer>(Arrays.asList(1, 2, 3, 4));
System.out.println("LinkedList 实现 RandomAccess -> " + (linkedList instanceof RandomAccess));
// => LinkedList 实现 RandomAccess -> false
```
<!-- /doctest -->

**通用算法按 instanceof 选择遍历策略**

<!-- doctest java/util/RandomAccess/RandomAccessBasics.java#RandomAccess-strategy -->
```java
System.out.println("ArrayList 求和 -> " + sum(arrayList));
// => ArrayList 求和 -> 10
System.out.println("LinkedList 求和 -> " + sum(linkedList));
// => LinkedList 求和 -> 10
```
<!-- /doctest -->

**标准库包装类是否保留标记**

<!-- doctest java/util/RandomAccess/RandomAccessBasics.java#RandomAccess-wrappers -->
```java
System.out.println("Arrays.asList 实现 RandomAccess -> "
        + (Arrays.asList("a", "b") instanceof RandomAccess));
// => Arrays.asList 实现 RandomAccess -> true
System.out.println("Collections.singletonList 实现 RandomAccess -> "
        + (Collections.singletonList("a") instanceof RandomAccess));
// => Collections.singletonList 实现 RandomAccess -> true
System.out.println("Collections.emptyList 实现 RandomAccess -> "
        + (Collections.emptyList() instanceof RandomAccess));
// => Collections.emptyList 实现 RandomAccess -> true
System.out.println("ArrayList 的不可变包装实现 RandomAccess -> "
        + (Collections.unmodifiableList(arrayList) instanceof RandomAccess));
// => ArrayList 的不可变包装实现 RandomAccess -> true
System.out.println("LinkedList 的不可变包装实现 RandomAccess -> "
        + (Collections.unmodifiableList(linkedList) instanceof RandomAccess));
// => LinkedList 的不可变包装实现 RandomAccess -> false
```
<!-- /doctest -->

**自定义数组列表实现 RandomAccess**

<!-- doctest java/util/RandomAccess/RandomAccessBasics.java#RandomAccess-custom-list -->
```java
List<String> custom = new ArrayBackedList("x", "y", "z");
System.out.println("自定义列表实现 RandomAccess -> " + (custom instanceof RandomAccess));
// => 自定义列表实现 RandomAccess -> true
System.out.println("下标访问 get(1) -> " + custom.get(1));
// => 下标访问 get(1) -> y
System.out.println("大小 -> " + custom.size());
// => 大小 -> 3
```
<!-- /doctest -->

{{Members java.util.RandomAccess}}

## 版本兼容性

{{Compat java.util.RandomAccess}}

{{MemberCompat java.util.RandomAccess}}

## 参见

- [`ArrayList`](../ArrayList/index.md) —— 实现了 `RandomAccess` 的数组列表
- [`LinkedList`](../LinkedList/index.md) —— 不实现 `RandomAccess` 的链式列表
- [`List`](../List/index.md) —— 所有实现都遵守的列表接口
- [`Collections`](../Collections/index.md) —— 内部大量根据该标记选择算法的工具类
- [`java.util`](../index.md) —— 本包全部类型
