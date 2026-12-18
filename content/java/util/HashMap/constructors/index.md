---
title: HashMap(...)
compat: java.util.HashMap#constructors
---

# HashMap(...)

```java
public HashMap()
public HashMap(java.util.Map<? extends K, ? extends V> map)
public HashMap(int initialCapacity)
public HashMap(int initialCapacity, float loadFactor)
```

## 描述

`HashMap` 有四个构造器：无参构造器用默认初始容量 16 与默认负载因子 0.75 创建空表；两个带容量参数的构造器允许指定初始容量和负载因子；还有一个从已有 `Map` 复制全部映射的构造器。

初始容量决定哈希桶的数量，负载因子决定表在自动扩容前能装多满。条目数超过「容量 × 负载因子」时会触发再哈希，容量大约翻倍。默认负载因子 0.75 在时间与空间开销之间取得较好的平衡；如果事先知道要存多少条目，按「预计条目数 ÷ 负载因子」或稍大的值指定初始容量，可以避免多次扩容带来的开销。

复制构造器以默认负载因子 0.75 创建新 map，并装入足够容纳指定 `Map` 全部映射的初始容量。传入的映射会被复制到新 map 中，之后修改原 map 不会影响新 map。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要复制到新 <code>HashMap</code> 中的映射集合；其全部键值对会被放入新建的 map。</dd>
<dt><code>initialCapacity</code></dt>
<dd>哈希表的初始容量（桶的数量），不能为负数。</dd>
<dt><code>loadFactor</code></dt>
<dd>哈希表的负载因子，必须为正数；省略时为默认值 0.75。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `initialCapacity` 为负数 | `IllegalArgumentException` |
| `loadFactor` 为非正数（0 或负数） | `IllegalArgumentException` |
| 传入的 `map` 为 `null` | `NullPointerException` |

## 示例

**默认构造器**

<!-- doctest java/util/HashMap/HashMapJob047.java#constructors-default -->
```java
HashMap<String, Integer> empty = new HashMap<String, Integer>();
System.out.println("默认构造: size=" + empty.size() + "，isEmpty=" + empty.isEmpty());
// => 默认构造: size=0，isEmpty=true
empty.put("a", 1);
System.out.println("放入 a=1 后: " + new TreeMap<String, Integer>(empty));
// => 放入 a=1 后: {a=1}
```
<!-- /doctest -->

**指定初始容量与负载因子**

<!-- doctest java/util/HashMap/HashMapJob047.java#constructors-capacity -->
```java
HashMap<String, Integer> byCapacity = new HashMap<String, Integer>(32);
byCapacity.put("a", 1);
byCapacity.put("b", 2);
HashMap<String, Integer> byBoth = new HashMap<String, Integer>(64, 0.5f);
byBoth.put("x", 9);
System.out.println("指定初始容量 32: " + new TreeMap<String, Integer>(byCapacity));
// => 指定初始容量 32: {a=1, b=2}
System.out.println("指定容量 64 和负载因子 0.5: " + new TreeMap<String, Integer>(byBoth));
// => 指定容量 64 和负载因子 0.5: {x=9}
```
<!-- /doctest -->

**从已有 Map 复制**

<!-- doctest java/util/HashMap/HashMapJob047.java#constructors-copy -->
```java
Map<String, Integer> source = new LinkedHashMap<String, Integer>();
source.put("a", 1);
source.put("b", 2);
HashMap<String, Integer> copy = new HashMap<String, Integer>(source);
source.put("c", 3);
System.out.println("从 Map 复制: " + new TreeMap<String, Integer>(copy));
// => 从 Map 复制: {a=1, b=2}
System.out.println("来源新增 c 后副本仍为: " + new TreeMap<String, Integer>(copy));
// => 来源新增 c 后副本仍为: {a=1, b=2}
try {
    new HashMap<String, Integer>((Map<String, Integer>) null);
} catch (NullPointerException ex) {
    System.out.println("传入 null map -> " + ex.getClass().getSimpleName());
// => 传入 null map -> NullPointerException
}
```
<!-- /doctest -->

**非法参数**

<!-- doctest java/util/HashMap/HashMapJob047.java#constructors-invalid -->
```java
try {
    new HashMap<String, Integer>(-1);
} catch (IllegalArgumentException ex) {
    System.out.println("初始容量 -1 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => 初始容量 -1 -> IllegalArgumentException: Illegal initial capacity: -1
}
try {
    new HashMap<String, Integer>(16, 0.0f);
} catch (IllegalArgumentException ex) {
    System.out.println("负载因子 0 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => 负载因子 0 -> IllegalArgumentException: Illegal load factor: 0.0
}
try {
    new HashMap<String, Integer>(-1, 0.5f);
} catch (IllegalArgumentException ex) {
    System.out.println("容量 -1 加合法负载因子 -> " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
// => 容量 -1 加合法负载因子 -> IllegalArgumentException: Illegal initial capacity: -1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#HashMap, java.util.HashMap#HashMap-MapextendsK-extendsV, java.util.HashMap#HashMap-int, java.util.HashMap#HashMap-int-float}}

## 参见

- {{Jref java.util.HashMap#put}} —— 向 map 中放入键值对
- {{Jref java.util.HashMap#putAll}} —— 批量复制另一张 map 的映射
- {{Jref java.util.HashMap#size}} —— 查看当前条目数
- {{Jref java.util.HashMap#clone}} —— 复制当前 map 的浅拷贝
- [`HashMap`](../index.md) —— 这个类型的全部成员
