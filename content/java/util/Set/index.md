---
title: Set
compat: java.util.Set
---

# Set

**`Set`** 是不含重复元素的集合接口：它继承 `Collection`，并对构造器以及 `add`、`equals`、`hashCode` 的契约提出额外规定，用来建模数学上的集合。

## 语法

```java
public interface Set<E> extends java.util.Collection<E>
```

## 描述

一个 set 不包含满足 `e1.equals(e2)` 的元素对 `e1` 和 `e2`，并且最多包含一个 `null` 元素。顾名思义，这个接口建模的是数学上的**集合**抽象。

`Set` 在继承自 `Collection` 接口的约定之外，对所有构造器以及 `add`、`equals`、`hashCode` 方法的契约提出了额外规定。其他继承来的方法声明也一并列在这里以便查阅（这些声明附带的规范已经针对 `Set` 接口做了调整，但没有新增额外规定）。

对构造器的额外规定是：所有构造器都必须创建一个不含重复元素的 set（按上面的定义）。换句话说，向 set 里反复放入同一个元素，最终只会保留一份。

### 可变对象作为元素

把可变对象用作 set 元素时必须格外小心：如果一个对象在作为 set 元素期间被修改，且修改影响了 `equals` 比较，set 的行为是未定义的。这条禁令的一个特例是：**不允许 set 把自己作为元素**。

### 元素限制与可选操作

有些 set 实现对可以包含的元素有限制。例如，某些实现禁止 `null` 元素，某些对元素类型有限制。尝试加入不合法的元素会抛出未受检异常，通常是 `NullPointerException` 或 `ClassCastException`。尝试查询不合法的元素是否存在，可能抛出异常，也可能简单地返回 `false`；有些实现选择前者，有些选择后者。更一般地说，对一个不合法的元素执行某个操作，如果操作完成也不会导致不合法的元素被插入 set，那么该操作可能抛出异常，也可能成功，由实现自行决定。这类异常在接口规范中被标记为“可选”。

### 常用实现

| 实现 | 顺序 | `null` 元素 | 典型用途 |
|---|---|---|---|
| [`HashSet`](../HashSet/index.md) | 不保证 | 允许 | 最快的通用集合，只关心“在不在” |
| [`LinkedHashSet`](../LinkedHashSet/index.md) | 按插入顺序 | 允许 | 既要去重又要稳定的遍历顺序 |
| [`TreeSet`](../TreeSet/index.md) | 按自然顺序或比较器排序 | 自然顺序下不允许 | 需要排序或范围操作 |

### 类型参数

<dl class="api-list">
<dt><code>E</code></dt>
<dd>这个 set 维护的元素的类型。</dd>
</dl>

这个接口是集合框架的一员。

## 示例

<!-- doctest java/util/Set/SetJob063.java#class-overview -->
```java
Set<String> overview = new LinkedHashSet<String>();
System.out.println("首次 add a -> " + overview.add("a"));
// => 首次 add a -> true
System.out.println("重复 add a -> " + overview.add("a") + "，内容 -> " + overview);
// => 重复 add a -> false，内容 -> [a]
overview.addAll(Arrays.asList("b", "c"));
System.out.println("放完 b、c -> " + overview);
// => 放完 b、c -> [a, b, c]
Set<String> tree = new TreeSet<String>(overview);
System.out.println("换一种实现 TreeSet，equals -> " + overview.equals(tree) + "（只看元素，不看顺序）");
// => 换一种实现 TreeSet，equals -> true（只看元素，不看顺序）
```
<!-- /doctest -->

{{Members java.util.Set}}

## 版本兼容性

{{Compat java.util.Set}}

{{MemberCompat java.util.Set}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`Collection`](../Collection/index.md) —— 集合框架的根接口
- [`List`](../List/index.md) —— 允许重复、按位置访问的集合
- [`Map`](../Map/index.md) —— 键不重复的键值映射
- [`HashSet`](../HashSet/index.md) / [`TreeSet`](../TreeSet/index.md) —— 常用的 set 实现
