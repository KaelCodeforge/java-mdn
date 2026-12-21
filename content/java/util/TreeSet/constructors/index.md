---
title: TreeSet(...)
compat: java.util.TreeSet#constructors
---

# TreeSet(...)

```java
public TreeSet()
public TreeSet(java.util.Collection<? extends E> collection)
public TreeSet(java.util.Comparator<? super E> comparator)
public TreeSet(java.util.SortedSet<E> set)
```

## 描述

`TreeSet` 有四个构造器，决定集合里元素的**排序依据**和**初始内容**：可以按元素的自然顺序（`Comparable`）排序，也可以传入自己的 `Comparator`；可以用空集合起步，也可以从 `Collection` 或已有的 `SortedSet` 复制元素。

### 四个重载的区别

| 构造器 | 初始内容 | 排序方式 |
|---|---|---|
| `TreeSet()` | 空 | 元素自然顺序（`Comparable`） |
| `TreeSet(Collection)` | 传入集合的全部元素（重复的只保留一个） | 元素自然顺序 |
| `TreeSet(Comparator)` | 空 | 传入的比较器；为 `null` 时用自然顺序 |
| `TreeSet(SortedSet)` | 传入有序集合的全部元素 | 沿用传入集合的比较器 |

使用自然顺序时，所有插入的元素都必须实现 `Comparable` 且彼此可比较；使用比较器时，所有元素都必须能被该比较器比较。违反约束时，插入操作（构造时则是从集合复制元素的过程）会抛 `ClassCastException`。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>其元素将组成新集合的集合；新集合按元素的自然顺序排序。</dd>
<dt><code>comparator</code></dt>
<dd>用来给集合排序的比较器；传 <code>null</code> 表示使用元素的自然顺序。</dd>
<dt><code>set</code></dt>
<dd>其元素将组成新集合的有序集合；新集合沿用它的比较器和顺序。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `collection` 里的元素没有实现 `Comparable`，或彼此不可比较 | `ClassCastException` |
| 传入的 `collection` 为 `null` | `NullPointerException` |
| 传入的 `set` 为 `null` | `NullPointerException` |

## 示例

**自然顺序与比较器**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#constructors-natural -->
```java
TreeSet<String> natural = new TreeSet<>();
natural.add("banana");
natural.add("apple");
natural.add("cherry");
System.out.println("自然顺序 -> " + natural);
// => 自然顺序 -> [apple, banana, cherry]
System.out.println("comparator() -> " + natural.comparator());
// => comparator() -> null
```
<!-- /doctest -->

<!-- doctest java/util/TreeSet/TreeSetJob043.java#constructors-comparator -->
```java
TreeSet<String> byLength = new TreeSet<>(Comparator.comparingInt(String::length));
byLength.add("ccc");
byLength.add("a");
byLength.add("bb");
System.out.println("按长度排序 -> " + byLength);
// => 按长度排序 -> [a, bb, ccc]
System.out.println("comparator() 非 null -> " + (byLength.comparator() != null));
// => comparator() 非 null -> true
TreeSet<String> descending = new TreeSet<>(Collections.reverseOrder());
descending.add("a");
descending.add("c");
descending.add("b");
System.out.println("逆序比较器 -> " + descending);
// => 逆序比较器 -> [c, b, a]
```
<!-- /doctest -->

**从集合复制**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#constructors-collection -->
```java
List<String> source = Arrays.asList("b", "a", "c", "a");
TreeSet<String> fromList = new TreeSet<>(source);
System.out.println("从集合构造（去重并排序） -> " + fromList);
// => 从集合构造（去重并排序） -> [a, b, c]
try {
    new TreeSet<String>((java.util.Collection<String>) null);
} catch (NullPointerException ex) {
    System.out.println("源集合为 null -> " + ex.getClass().getSimpleName());
// => 源集合为 null -> NullPointerException
}
List<Object> mixed = Arrays.<Object>asList(1, "two");
try {
    new TreeSet<Object>(mixed);
} catch (ClassCastException ex) {
    System.out.println("元素彼此不可比较 -> " + ex.getClass().getSimpleName());
// => 元素彼此不可比较 -> ClassCastException
}
```
<!-- /doctest -->

**从有序集合复制并沿用比较器**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#constructors-sortedset -->
```java
TreeSet<String> descSource = new TreeSet<>(Collections.reverseOrder());
descSource.add("a");
descSource.add("c");
descSource.add("b");
TreeSet<String> copy = new TreeSet<>(descSource);
System.out.println("沿用源集合顺序 -> " + copy);
// => 沿用源集合顺序 -> [c, b, a]
System.out.println("沿用同一个比较器 -> " + (copy.comparator() == descSource.comparator()));
// => 沿用同一个比较器 -> true
try {
    new TreeSet<String>((SortedSet<String>) null);
} catch (NullPointerException ex) {
    System.out.println("源有序集合为 null -> " + ex.getClass().getSimpleName());
// => 源有序集合为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#TreeSet, java.util.TreeSet#TreeSet-Collection, java.util.TreeSet#TreeSet-Comparator, java.util.TreeSet#TreeSet-SortedSet}}

## 参见

- {{Jref java.util.TreeSet#add}} —— 向新集合插入元素
- {{Jref java.util.TreeSet#comparator}} —— 查看集合实际使用的比较器
- {{Jref java.util.TreeSet#addAll}} —— 一次性加入一批元素
- [`TreeSet`](../index.md) —— 这个类型的全部成员
