---
title: equals()
compat: java.util.Collection#equals
---

# equals()

```java
public abstract boolean equals(Object object)
```

## 描述

将指定对象与当前集合比较是否相等。`Collection` 接口本身没有给 `Object.equals` 的通用约定附加新的规定。不过，直接实现 `Collection` 接口（也就是创建一个实现了 `Collection` 但既不是 `Set` 也不是 `List` 的类）的程序员，如果选择重写 `Object.equals`，就必须小心：并不一定要重写，最简单的做法是沿用 `Object` 的实现（默认的「引用比较」），但实现者也可能希望用「值比较」代替它。`List` 和 `Set` 接口则强制要求这种值比较。

`Object.equals` 的契约要求对称：`a.equals(b)` 当且仅当 `b.equals(a)`。而 `List.equals` 与 `Set.equals` 的约定是列表只与列表相等、集合只与集合相等，因此一个既不是 `List` 也不是 `Set` 的自定义集合，在与其他列表或集合比较时应当返回 `false`（同理，也无法写出一个同时正确实现 `Set` 和 `List` 的类）。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>与当前集合比较是否相等的对象。</dd>
</dl>

## 返回值

指定对象与当前集合相等时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#equals -->
```java
Collection<String> list1 = new ArrayList<String>(Arrays.asList("x", "y"));
Collection<String> list2 = new ArrayList<String>(Arrays.asList("x", "y"));
Collection<String> set = new HashSet<String>(Arrays.asList("y", "x"));
System.out.println("两个 ArrayList 内容与顺序相同: " + list1.equals(list2));
// => 两个 ArrayList 内容与顺序相同: true
System.out.println("ArrayList 与 HashSet: " + list1.equals(set));
// => ArrayList 与 HashSet: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#equals}}

## 参见

- {{Jref java.util.Collection#hashCode}}：与 `equals` 配套的哈希约定
- {{Jref java.lang.Object#equals}}：`Object.equals` 的一般约定
- {{Jref java.util.Set#equals}}：集合只与其他集合相等
- {{Jref java.util.List#equals}}：列表只与其他列表相等
- [`Collection`](../index.md)：这个接口的成员总览
