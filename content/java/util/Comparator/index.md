---
title: Comparator
compat: java.util.Comparator
---

# Comparator

**`Comparator`** 是外部比较函数接口：把「怎么比较两个对象的大小」从元素里抽出来单独传，用来给一组对象施加**全序**（total ordering）。

## 描述

`Comparator` 可以把比较规则作为参数传给排序方法（如 `Collections.sort`、`Arrays.sort`），从而精确控制排序结果；也可以用来控制某些数据结构的顺序（如 `SortedSet`、`SortedMap` 的构造器），或者为**没有实现 `Comparable` 自然顺序**的对象提供排序规则。

它只有一个抽象方法 {{Jref java.util.Comparator#compare}}，所以是函数式接口：既可以用 Lambda、方法引用直接写，也可以用 {{Jref java.util.Comparator#comparing-FunctionsuperT-extendsU}}、{{Jref java.util.Comparator#comparingInt}}、{{Jref java.util.Comparator#naturalOrder}} 等静态工厂方法拼出来。类型参数 `<T>` 是「可能被这个比较器比较的对象类型」。

### 与 equals 一致

比较器 `c` 对集合 `S` 施加的排序**与 equals 一致**（consistent with equals），当且仅当：对 `S` 中任意两个元素 `e1`、`e2`，`c.compare(e1, e2) == 0` 的布尔值与 `e1.equals(e2)` 相同。

用「与 equals 不一致」的比较器给有序集合或有序映射排序时要特别小心。假设用带显式比较器 `c` 的 `TreeSet`（或 `TreeMap`）存放来自 `S` 的元素（或键）：如果 `c` 对 `S` 的排序与 equals 不一致，有序集合会表现得「很奇怪」，具体地会违反以 `equals` 定义的 `Set`（或 `Map`）一般契约。例如，往空的 `TreeSet` 里依次添加两个元素 `a`、`b`，满足 `a.equals(b)` 但 `c.compare(a, b) != 0`：第二次 `add` 会返回 `true`，集合大小也会增加，尽管按 `Set.add` 的规范这是不应该发生的。

### 序列化

比较器经常会作为有序数据结构的排序方式被序列化，所以通常建议比较器同时实现 `java.io.Serializable`。像 `TreeSet`、`TreeMap` 这样的可序列化数据结构要成功序列化，传入的比较器必须实现 `Serializable`。

### 数学定义

对给定的比较器 `c` 和对象集合 `S`，它施加的**排序关系**是 `{(x, y) | c.compare(x, y) <= 0}`，这个全序的**商集**（等价类划分）是 `{(x, y) | c.compare(x, y) == 0}`。由 {{Jref java.util.Comparator#compare}} 的契约可以直接推出：这个商集是 `S` 上的等价关系，施加的排序是 `S` 上的全序。说 `c` 对 `S` 的排序与 equals 一致，意思就是这个商集恰好等于由对象 `equals` 定义的等价关系 `{(x, y) | x.equals(y)}`。

与 `Comparable` 不同，比较器可以**按需允许比较 `null` 参数**，只要仍然满足等价关系的要求（{{Jref java.util.Comparator#nullsFirst}} 和 {{Jref java.util.Comparator#nullsLast}} 就是现成的做法）。

`Comparator` 是 Java Collections Framework 的成员。

```java
public interface Comparator<T>
```

## 示例

<!-- doctest java/util/Comparator/ComparatorBasics.java#class-overview -->
```java
Comparator<String> overviewByLength = Comparator.comparingInt(String::length);
List<String> overviewList = words("pear", "fig", "banana", "apple");
Collections.sort(overviewList, overviewByLength);
System.out.println("List 按外部比较器排序 -> " + overviewList);
// => List 按外部比较器排序 -> [fig, pear, apple, banana]
TreeSet<String> overviewSet = new TreeSet<String>(overviewByLength.thenComparing(Comparator.naturalOrder()));
overviewSet.addAll(words("pear", "fig", "banana", "apple"));
System.out.println("TreeSet 按外部比较器保持顺序 -> " + overviewSet);
// => TreeSet 按外部比较器保持顺序 -> [fig, pear, apple, banana]
TreeSet<String> caseInsensitive = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
caseInsensitive.add("a");
caseInsensitive.add("A");
System.out.println("与 equals 不一致的比较器：\"a\" 与 \"A\" 被视为重复，size -> " + caseInsensitive.size());
// => 与 equals 不一致的比较器："a" 与 "A" 被视为重复，size -> 1
```
<!-- /doctest -->

## 成员一览

{{Members java.util.Comparator}}

## 版本兼容性

{{Compat java.util.Comparator}}

{{MemberCompat java.util.Comparator}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Comparable`](../../lang/Comparable/index.md) —— 元素自带的自然顺序
- [`TreeSet`](../TreeSet/index.md) —— 用比较器决定顺序和去重的有序集合
- [`TreeMap`](../TreeMap/index.md) —— 用比较器决定键顺序的有序映射
- [`Arrays.sort`](../Arrays/sort/index.md) 与 [`Collections`](../Collections/index.md) —— 接收比较器的排序方法
