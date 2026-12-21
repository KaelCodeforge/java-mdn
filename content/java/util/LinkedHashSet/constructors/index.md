---
title: LinkedHashSet(...)
compat: java.util.LinkedHashSet#constructors
---

# LinkedHashSet(...)

```java
public LinkedHashSet()
public LinkedHashSet(java.util.Collection<? extends E> collection)
public LinkedHashSet(int initialCapacity)
public LinkedHashSet(int initialCapacity, float loadFactor)
```

## 描述

`LinkedHashSet` 提供四个构造器：无参构造器创建初始容量 16、负载因子 0.75 的空集合；指定容量构造器在此基础上自定义初始容量；双参数构造器同时指定初始容量与负载因子；集合构造器把另一个集合的元素按迭代顺序复制进来。

四个重载怎么选：

| 写法 | 含义 | 什么时候用 |
|---|---|---|
| `new LinkedHashSet<>()` | 初始容量 16、负载因子 0.75 的空集合 | 不知道要装多少，绝大多数场合 |
| `new LinkedHashSet<>(32)` | 指定初始容量、负载因子仍为 0.75 的空集合 | 大致知道要装多少个元素 |
| `new LinkedHashSet<>(32, 0.5f)` | 同时指定初始容量与负载因子 | 对扩容时机或内存占用有要求 |
| `new LinkedHashSet<>(other)` | 复制 `other` 的元素，初始容量按 `other.size()` 自动取足、负载因子 0.75 | 去重并保留原集合的迭代顺序 |

初始容量只是底层哈希表的预留空间，不是元素个数的上限，也不等于 `size()`：`new LinkedHashSet<>(32)` 之后 `size()` 仍然是 0。集合构造器按 `other` 的迭代顺序依次添加元素，遇到重复元素只保留第一次出现的位置，因此结果既不重复、又保持原有的相对顺序。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要复制进新集合的源集合（javadoc 中写作 <code>c</code>），元素按该集合迭代器返回的顺序放入；不能为 <code>null</code>。</dd>
<dt><code>initialCapacity</code></dt>
<dd>集合的初始容量，即底层哈希表一开始预留的空间；不能为负数，不决定 <code>size()</code>。</dd>
<dt><code>loadFactor</code></dt>
<dd>负载因子，元素个数超过「容量乘以负载因子」时集合自动扩容；必须大于 0 且不能是 <code>NaN</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 集合构造器的 `collection` 为 `null` | `NullPointerException` |
| `initialCapacity` 为负数 | `IllegalArgumentException` |
| `loadFactor` 小于等于 0，或为 `NaN` | `IllegalArgumentException` |

## 示例

**无参构造器**

<!-- doctest java/util/LinkedHashSet/LinkedHashSetJob096.java#constructors-default -->
```java
LinkedHashSet<String> empty = new LinkedHashSet<String>();
System.out.println("默认构造 size=" + empty.size() + "，isEmpty=" + empty.isEmpty());
// => 默认构造 size=0，isEmpty=true
empty.add("x");
empty.add("y");
System.out.println("添加后: " + empty);
// => 添加后: [x, y]
```
<!-- /doctest -->

**指定初始容量**

<!-- doctest java/util/LinkedHashSet/LinkedHashSetJob096.java#constructors-capacity -->
```java
LinkedHashSet<String> sized = new LinkedHashSet<String>(32);
System.out.println("指定容量 32 的 size=" + sized.size());
// => 指定容量 32 的 size=0
sized.add("a");
sized.add("b");
System.out.println("添加后: " + sized);
// => 添加后: [a, b]
try {
    new LinkedHashSet<String>(-1);
} catch (IllegalArgumentException e) {
    System.out.println("容量为负: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 容量为负: IllegalArgumentException，消息: Illegal initial capacity: -1
}
```
<!-- /doctest -->

初始容量写 32，`size()` 依然打印 0；容量只是预留空间，与元素个数无关。

**同时指定初始容量与负载因子**

<!-- doctest java/util/LinkedHashSet/LinkedHashSetJob096.java#constructors-load-factor -->
```java
LinkedHashSet<String> tuned = new LinkedHashSet<String>(16, 0.5f);
tuned.add("k");
tuned.add("v");
System.out.println("指定负载因子后: " + tuned);
// => 指定负载因子后: [k, v]
try {
    new LinkedHashSet<String>(16, 0f);
} catch (IllegalArgumentException e) {
    System.out.println("负载因子为 0: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 负载因子为 0: IllegalArgumentException，消息: Illegal load factor: 0.0
}
try {
    new LinkedHashSet<String>(16, -0.5f);
} catch (IllegalArgumentException e) {
    System.out.println("负载因子为负: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 负载因子为负: IllegalArgumentException，消息: Illegal load factor: -0.5
}
```
<!-- /doctest -->

**从另一个集合复制**

<!-- doctest java/util/LinkedHashSet/LinkedHashSetJob096.java#constructors-collection -->
```java
List<String> source = Arrays.asList("z", "a", "m", "a");
LinkedHashSet<String> fromCollection = new LinkedHashSet<String>(source);
System.out.println("从集合复制（去重并保持首次出现顺序）: " + fromCollection);
// => 从集合复制（去重并保持首次出现顺序）: [z, a, m]
try {
    new LinkedHashSet<String>((Collection<String>) null);
} catch (NullPointerException e) {
    System.out.println("集合为 null: " + e.getClass().getSimpleName());
// => 集合为 null: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedHashSet#LinkedHashSet, java.util.LinkedHashSet#LinkedHashSet-Collection, java.util.LinkedHashSet#LinkedHashSet-int, java.util.LinkedHashSet#LinkedHashSet-int-float}}

## 参见

- {{Jref java.util.LinkedHashSet#spliterator}} —— 遍历集合元素的 `Spliterator`
- [`LinkedHashSet`](../index.md) —— 这个类型的全部成员
- [`HashSet`](../../HashSet/index.md) —— 不保证顺序的哈希集合
