---
title: List
compat: java.util.List
---

# List

**`List`** 是**有序集合**（也叫序列）：元素按位置排成一列，用户对每个元素插入的位置有精确控制，可以按整数下标访问、修改和搜索元素。

## 描述

`List` 继承自 {{Jref java.util.Collection#add}} 所在的 `Collection`，核心特征是**有序、可重复、可按下标访问**：

- 列表通常**允许重复元素**：两个元素 `e1`、`e2` 只要 `e1.equals(e2)` 就可以同时存在。
- 如果列表允许 `null`，通常允许**多个** `null` 元素。
- 也并非不可想象有人会实现一个禁止重复元素的列表（在调用方试图插入重复元素时抛运行时异常），但官方预期这种用法很少见。
- 下标从 `0` 开始，和数组一样；合法下标是 `0` 到 `size() - 1`。
- 与集合（`Set`）不同，同一个元素可以出现在多个位置；元素顺序本身就是列表语义的一部分。

`List` 在 `Collection` 的契约之上，对 `iterator`、`add`、`remove`、`equals`、`hashCode` 这几个方法的语义做了额外的规定与加强；为了方便查阅，其他继承而来的方法的声明也一并列在这个接口里。

`List` 是 Java 集合框架（Java Collections Framework）的成员；类型参数 `E` 是列表中元素的类型。

### 按位置访问

`List` 提供四个按位置操作的方法：

| 操作 | 方法 | 说明 |
|---|---|---|
| 取指定位置的元素 | {{Jref java.util.List#get}} | 下标越界抛 `IndexOutOfBoundsException` |
| 替换指定位置的元素 | {{Jref java.util.List#set}} | 返回被换下来的旧元素 |
| 在指定位置插入元素 | {{Jref java.util.List#add-int-T}} | 原来该位置及之后的元素整体右移 |
| 删除指定位置的元素 | {{Jref java.util.List#remove-int}} | 返回被删掉的元素，后面的元素整体左移 |

需要留意：**并非所有实现按下标访问都是常数时间**。比如 `LinkedList` 要顺着链表走才能找到第 `i` 个元素，耗时可能与下标成正比。如果调用方不知道具体实现，**用迭代器遍历通常比按下标循环更稳妥**。

`List` 还提供两个在不破坏顺序的前提下插入、删除多个元素的方法：{{Jref java.util.List#addAll-int-Collection}} 可以在任意位置批量插入，{{Jref java.util.List#removeAll}} 与 {{Jref java.util.List#retainAll}} 可以批量删改。

### 双向迭代器

普通 `Iterator` 只能往后走并删除元素。`List` 提供了专门的 {{Jref java.util.List#listIterator}}，它额外支持：

- 往回走（`previous()`、`hasPrevious()`）；
- 在当前位置替换元素（`set`）；
- 在当前位置插入新元素（`add`）。

还可以用 {{Jref java.util.List#listIterator-int}} 拿到从指定位置开始的迭代器。

### 搜索

`contains`、{{Jref java.util.List#indexOf}} 和 {{Jref java.util.List#lastIndexOf}} 都按 `equals` 比较元素（`null` 用 `==` 判断）。很多实现做的是**线性搜索**，对大型列表频繁调用时要注意性能。

### 视图

{{Jref java.util.List#subList}} 返回的是原列表一段区间的**视图**而不是副本：通过视图做的非结构性修改会反映到原列表，反过来也一样。这正是它用起来高效的原因，也是它容易踩坑的地方：原列表一旦被结构性修改（改变了长度），视图的语义就不再保证。

### 相等性与哈希

`List` 的 {{Jref java.util.List#equals}} 规定两个列表**元素相同且顺序相同**才相等，这个定义保证不同 `List` 实现之间也能正确比较（例如 `ArrayList` 与 `LinkedList`）。{{Jref java.util.List#hashCode}} 则按元素顺序逐项累加哈希，与 `equals` 保持一致。

> 列表本身允许包含自己作为元素，但官方特别提醒慎用：一旦列表包含自身，它的 `equals` 和 `hashCode` 就不再是良定义的（可能无限递归）。

### 对元素的限制

有些列表实现会对能放入的元素做限制，比如禁止 `null`，或者限制元素类型。这时：

- 尝试加入不合格元素会抛未检查异常，常见的是 `NullPointerException` 或 `ClassCastException`；
- 查询某个不合格元素是否存在时，实现可能抛异常，也可能直接返回 `false`；
- 即使某个操作不会真正把不合格元素插进去，实现也可以选择抛异常或照常成功。

规范里把这些行为标记为 `optional`（可选），是否抛出由具体实现决定。

### 常见实现

| 实现 | 特点 |
|---|---|
| `ArrayList` | 底层是数组，随机访问快，尾部追加均摊常数时间，中间插入删除要移动元素 |
| `LinkedList` | 底层是双向链表，已定位到位置后插入删除快，按下标访问慢，额外实现 `Deque` |
| `Vector` | 同步的数组实现，方法带 `synchronized` |
| `Arrays.asList` 返回的列表 | 固定长度，支持 `set`，但不支持改变长度的操作 |

```java
public interface List<E> extends java.util.Collection<E>
```

## 示例

**基本操作：添加、按下标取值、插入与删除**

<!-- doctest java/util/List/ListOverviewJob048.java#list-basics -->
```java
List<String> list = new ArrayList<String>();
list.add("b");
list.add("a");
list.add("c");
System.out.println("依次 add 3 个元素 -> " + list);
// => 依次 add 3 个元素 -> [b, a, c]
System.out.println("get(1) 按下标取 -> " + list.get(1));
// => get(1) 按下标取 -> a
list.add(1, "x");
System.out.println("add(1, \"x\") 插入下标 1 -> " + list);
// => add(1, "x") 插入下标 1 -> [b, x, a, c]
list.remove("a");
System.out.println("remove(\"a\") 删掉第一个 a -> " + list + "，size -> " + list.size());
// => remove("a") 删掉第一个 a -> [b, x, c]，size -> 3
```
<!-- /doctest -->

**允许重复元素**

<!-- doctest java/util/List/ListOverviewJob048.java#list-duplicates -->
```java
List<String> dup = new ArrayList<String>();
dup.add("a");
dup.add("a");
dup.add("a");
System.out.println("允许重复元素 -> " + dup + "，size -> " + dup.size());
// => 允许重复元素 -> [a, a, a]，size -> 3
```
<!-- /doctest -->

**不同实现之间按内容比较相等**

<!-- doctest java/util/List/ListOverviewJob048.java#list-comparison -->
```java
List<String> arrayList = new ArrayList<String>();
arrayList.add("a");
arrayList.add("b");
List<String> linkedList = new LinkedList<String>();
linkedList.add("a");
linkedList.add("b");
System.out.println("ArrayList.equals(LinkedList) 同序 -> " + arrayList.equals(linkedList));
// => ArrayList.equals(LinkedList) 同序 -> true
System.out.println("两者 hashCode 相等 -> " + (arrayList.hashCode() == linkedList.hashCode()));
// => 两者 hashCode 相等 -> true
```
<!-- /doctest -->

**按下标遍历**

<!-- doctest java/util/List/ListOverviewJob048.java#list-indexed-loop -->
```java
List<String> words = new ArrayList<String>();
words.add("one");
words.add("two");
words.add("three");
StringBuilder joined = new StringBuilder();
for (int i = 0; i < words.size(); i++) {
    if (i > 0) {
        joined.append(",");
    }
    joined.append(words.get(i));
}
System.out.println("按下标遍历 -> " + joined);
// => 按下标遍历 -> one,two,three
```
<!-- /doctest -->

{{Members java.util.List}}

## 版本兼容性

{{Compat java.util.List}}

{{MemberCompat java.util.List}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型，本接口
- [HashMap](../HashMap/index.md) —— 键值映射，和 `List` 相对的另一大类集合
- {{Jref java.util.List#subList}} —— 区间视图，省去手写区间操作的利器
- {{Jref java.util.List#listIterator}} —— 比普通迭代器更强的双向迭代器
- [`java.util.Collection`](../Collection/index.md) —— `List` 的上层接口
