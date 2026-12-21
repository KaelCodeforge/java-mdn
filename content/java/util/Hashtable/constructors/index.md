---
title: Hashtable(...)
compat: java.util.Hashtable#constructors
---

# Hashtable(...)

```java
public Hashtable()
public Hashtable(java.util.Map<? extends K, ? extends V> map)
public Hashtable(int initialCapacity)
public Hashtable(int initialCapacity, float loadFactor)
```

## 描述

`Hashtable` 提供 4 个构造器：可以创建使用默认初始容量（11）与默认负载因子（0.75）的空表，也可以指定初始容量、指定初始容量与负载因子，或者从已有的 `Map` 复制全部映射。

- 无参构造器使用默认初始容量 11 和负载因子 0.75。
- 单参构造器只指定初始容量，负载因子仍为默认的 0.75。
- 双参构造器同时指定初始容量与负载因子；初始容量小于 0、或负载因子非正（包括 `NaN`）时抛 `IllegalArgumentException`。
- 以 `Map` 为参数的构造器创建一个容量足以容纳给定 `Map` 全部映射、负载因子为 0.75 的哈希表，并把映射全部复制进来；之后修改原 `Map` 不影响新表。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要放入此哈希表的映射集合，不能为 <code>null</code>；其中的键和值也不能为 <code>null</code>。</dd>
<dt><code>initialCapacity</code></dt>
<dd>哈希表的初始容量，不能小于 <code>0</code>。</dd>
<dt><code>loadFactor</code></dt>
<dd>哈希表的负载因子，必须是大于 <code>0</code> 的有限正数（<code>0</code>、负数或 <code>NaN</code> 都不合法）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `initialCapacity` 小于 0 | `IllegalArgumentException` |
| `loadFactor` 小于等于 0 或为 `NaN` | `IllegalArgumentException` |
| 传入的 `map` 为 `null` | `NullPointerException` |
| 传入的 `map` 含有 `null` 键或 `null` 值 | `NullPointerException`（由 `putAll` 复制时抛出） |

## 示例

**默认构造器**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#constructors-default -->
```java
Hashtable<String, Integer> empty = new Hashtable<String, Integer>();
System.out.println("new Hashtable<>() size -> " + empty.size());
// => new Hashtable<>() size -> 0
System.out.println("isEmpty() -> " + empty.isEmpty());
// => isEmpty() -> true
```
<!-- /doctest -->

**指定初始容量**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#constructors-capacity -->
```java
Hashtable<String, Integer> sized = new Hashtable<String, Integer>(32);
sized.put("one", 1);
System.out.println("new Hashtable<>(32).size() -> " + sized.size());
// => new Hashtable<>(32).size() -> 1
System.out.println("get(\"one\") -> " + sized.get("one"));
// => get("one") -> 1
```
<!-- /doctest -->

**指定初始容量与负载因子**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#constructors-capacity-load -->
```java
Hashtable<String, Integer> load = new Hashtable<String, Integer>(16, 0.5f);
load.put("two", 2);
System.out.println("new Hashtable<>(16, 0.5f).get(\"two\") -> " + load.get("two"));
// => new Hashtable<>(16, 0.5f).get("two") -> 2
```
<!-- /doctest -->

**从已有 Map 复制**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#constructors-map -->
```java
Map<String, Integer> source = new HashMap<String, Integer>();
source.put("a", 1);
source.put("b", 2);
Hashtable<String, Integer> copied = new Hashtable<String, Integer>(source);
System.out.println("由 Map 构造后 size() -> " + copied.size());
// => 由 Map 构造后 size() -> 2
System.out.println("get(\"a\") -> " + copied.get("a"));
// => get("a") -> 1
source.put("c", 3);
System.out.println("修改原 Map 后 copied.size() -> " + copied.size());
// => 修改原 Map 后 copied.size() -> 2
```
<!-- /doctest -->

**非法参数**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#constructors-invalid -->
```java
try {
    new Hashtable<String, Integer>(-1);
} catch (IllegalArgumentException ex) {
    System.out.println("initialCapacity = -1 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => initialCapacity = -1 -> java.lang.IllegalArgumentException: Illegal Capacity: -1
}
try {
    new Hashtable<String, Integer>(10, 0f);
} catch (IllegalArgumentException ex) {
    System.out.println("loadFactor = 0 -> " + ex.getClass().getName() + ": " + ex.getMessage());
// => loadFactor = 0 -> java.lang.IllegalArgumentException: Illegal Load: 0.0
}
try {
    new Hashtable<String, Integer>((Map<String, Integer>) null);
} catch (NullPointerException ex) {
    System.out.println("map = null -> " + ex.getClass().getName());
// => map = null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#Hashtable, java.util.Hashtable#Hashtable-MapextendsK-extendsV, java.util.Hashtable#Hashtable-int, java.util.Hashtable#Hashtable-int-float}}

## 参见

- {{Jref java.util.Hashtable#put}} —— 向表中放入映射
- {{Jref java.util.Hashtable#clear}} —— 清空哈希表
- {{Jref java.util.Hashtable#putAll}} —— 批量复制映射
- {{Jref java.util.Hashtable#clone}} —— 浅拷贝整个表
- [`Hashtable`](../index.md) —— 这个类型的全部成员
