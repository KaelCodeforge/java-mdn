---
title: ArrayList(...)
compat: java.util.ArrayList#constructors
---

# ArrayList(...)

```java
public ArrayList()
public ArrayList(java.util.Collection<? extends E> collection)
public ArrayList(int initialCapacity)
```

## 描述

`ArrayList` 的 **三个构造器** 决定「起步时的容量从哪来」。它们都只准备一个空壳，一个元素都不放。

三个重载怎么选：

| 写法 | 底层数组 | 什么时候用 |
|---|---|---|
| `new ArrayList<>()` | 第一次 `add` 时才分配长度为 10 的数组 | 不知道要装多少，绝大多数场合 |
| `new ArrayList<>(16)` | 立刻分配长度 16 的数组 | 已经知道个大概数量，尤其要装几万个元素 |
| `new ArrayList<>(other)` | 长度 `other.size()` 的数组，元素直接拷进来 | 把长度固定的列表变成可变的 |

`new ArrayList<>(16)` 之后 `size()` 是 **0** 而不是 16——容量只是「预留了这么多格子」。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>照抄的来源集合。元素按对方迭代器给出的顺序放进新列表，两个列表此后各管各的，改一个不影响另一个。</dd>
<dt><code>initialCapacity</code></dt>
<dd>初始容量，不是初始长度。它决定底层数组一开始多长，跟 <code>size()</code> 无关。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `collection` 为 `null` | `NullPointerException` |
| 容量参数为负数 | `IllegalArgumentException` |

## 示例

**空列表与指定容量**

<!-- doctest java/util/ArrayList/Basics.java#constructors-default -->
```java
ArrayList<String> empty = new ArrayList<String>();
System.out.println("默认构造: size=" + empty.size() + "，isEmpty=" + empty.isEmpty());
// => 默认构造: size=0，isEmpty=true
ArrayList<String> withCapacity = new ArrayList<String>(16);
System.out.println("指定容量 16: size 仍然是 " + withCapacity.size());
// => 指定容量 16: size 仍然是 0
```
<!-- /doctest -->

容量给了 16，`size()` 依然打印 0——这两个数字没有任何关系。

**从另一个集合复制**

<!-- doctest java/util/ArrayList/Basics.java#constructors-from-collection -->
```java
List<String> fixed = Arrays.asList("丁", "戊");
ArrayList<String> copied = new ArrayList<String>(fixed);
copied.add("己");
System.out.println("复制一份再追加: " + copied);
// => 复制一份再追加: [丁, 戊, 己]
System.out.println("来源不受影响，而且它不能 add: " + fixed);
// => 来源不受影响，而且它不能 add: [丁, 戊]
```
<!-- /doctest -->

`Arrays.asList(...)` 返回的列表长度固定，往里 `add` 会抛 `UnsupportedOperationException`；套一层 `new ArrayList<>(...)` 之后就变成可以随便加的自有列表了。

## 版本兼容性

{{Compat java.util.ArrayList#ArrayList, java.util.ArrayList#ArrayList-Collection, java.util.ArrayList#ArrayList-int}}

## 参见

- {{Jref java.util.ArrayList#add}} —— 第一次 `add` 时才真正分配数组
- {{Jref java.util.ArrayList#ensureCapacity}} —— 已经造好了才发现要装很多，用它补容量
- {{Jref java.util.Arrays#asList}} —— 最常见的复制来源，但长度固定
