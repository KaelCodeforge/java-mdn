---
title: HashSet(...)
compat: java.util.HashSet#constructors
---

# HashSet(...)

```java
public HashSet()
public HashSet(java.util.Collection<? extends E> collection)
public HashSet(int initialCapacity)
public HashSet(int initialCapacity, float loadFactor)
```

## 描述

`HashSet` 的四个构造器，用来创建一个空的哈希集合，或者用已有集合的元素初始化它；也可以指定底层哈希表的初始容量和负载因子。

- `HashSet()`：创建一个空集合，底层 `HashMap` 使用默认初始容量 16 和默认负载因子 0.75。
- `HashSet(Collection)`：创建一个包含指定集合全部元素的集合，重复元素只保留一份；底层 `HashMap` 使用默认负载因子 0.75，初始容量足以容纳给定集合的元素。
- `HashSet(int)`：创建一个空集合，底层哈希表使用指定初始容量和默认负载因子 0.75。
- `HashSet(int, float)`：创建一个空集合，底层哈希表使用指定初始容量和指定负载因子。

初始容量和负载因子的取舍会影响性能：容量过大或负载因子过低会拖慢迭代，容量过小则元素增多时会频繁扩容。

## 参数

<dl class="api-list">
<dt><code>collection</code></dt>
<dd>要放入新集合的集合，其元素会被全部加入；重复元素只保留一个。不能为 <code>null</code>。</dd>
<dt><code>initialCapacity</code></dt>
<dd>底层哈希表的初始容量，不能为负数。单参构造器里它交给 <code>HashMap</code> 作为初始容量。</dd>
<dt><code>loadFactor</code></dt>
<dd>底层哈希映射的负载因子，必须为正数，常用默认值 <code>0.75</code>。元素数量超过容量乘以负载因子时会发生扩容。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `collection` 为 `null` | `NullPointerException` |
| `initialCapacity` 小于 0 | `IllegalArgumentException` |
| `loadFactor` 小于等于 0（或为 `NaN`） | `IllegalArgumentException` |

## 示例

**无参构造**

<!-- doctest java/util/HashSet/HashSetJob072.java#constructors-default -->
```java
HashSet<String> empty = new HashSet<String>();
System.out.println("默认构造: size=" + empty.size() + "，isEmpty=" + empty.isEmpty());
// => 默认构造: size=0，isEmpty=true
System.out.println("默认构造可以放入元素: add 返回 " + empty.add("a"));
// => 默认构造可以放入元素: add 返回 true
```
<!-- /doctest -->

**指定容量与负载因子**

<!-- doctest java/util/HashSet/HashSetJob072.java#constructors-capacity -->
```java
HashSet<String> byCapacity = new HashSet<String>(32);
byCapacity.add("a");
HashSet<String> byBoth = new HashSet<String>(64, 0.5f);
byBoth.add("x");
System.out.println("指定初始容量 32: " + sorted(byCapacity));
// => 指定初始容量 32: [a]
System.out.println("指定容量 64 与负载因子 0.5: " + sorted(byBoth));
// => 指定容量 64 与负载因子 0.5: [x]
```
<!-- /doctest -->

**从已有集合复制**

<!-- doctest java/util/HashSet/HashSetJob072.java#constructors-copy -->
```java
Collection<String> source = new ArrayList<String>(Arrays.asList("a", "b", "a"));
HashSet<String> copy = new HashSet<String>(source);
source.add("c");
System.out.println("从集合复制并去重: " + sorted(copy) + "，size=" + copy.size());
// => 从集合复制并去重: [a, b]，size=2
System.out.println("来源新增 c 后副本仍为: " + sorted(copy));
// => 来源新增 c 后副本仍为: [a, b]
try {
    new HashSet<String>((Collection<String>) null);
} catch (NullPointerException ex) {
    System.out.println("传入 null 集合 -> " + ex.getClass().getSimpleName());
// => 传入 null 集合 -> NullPointerException
}
```
<!-- /doctest -->

**非法参数**

<!-- doctest java/util/HashSet/HashSetJob072.java#constructors-invalid -->
```java
try {
    new HashSet<String>(-1);
} catch (IllegalArgumentException ex) {
    System.out.println("初始容量 -1 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => 初始容量 -1 -> IllegalArgumentException: Illegal initial capacity: -1
}
try {
    new HashSet<String>(16, 0.0f);
} catch (IllegalArgumentException ex) {
    System.out.println("负载因子 0 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => 负载因子 0 -> IllegalArgumentException: Illegal load factor: 0.0
}
try {
    new HashSet<String>(-1, 0.5f);
} catch (IllegalArgumentException ex) {
    System.out.println("容量 -1 且负载因子 0.5 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => 容量 -1 且负载因子 0.5 -> IllegalArgumentException: Illegal initial capacity: -1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashSet#HashSet, java.util.HashSet#HashSet-Collection, java.util.HashSet#HashSet-int, java.util.HashSet#HashSet-int-float}}

## 参见

- {{Jref java.util.HashSet#add}}：向新集合加入元素
- {{Jref java.util.HashSet#size}}：查看集合大小
- [`HashSet`](../index.md)：这个类型的全部成员
