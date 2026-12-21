---
title: WeakHashMap(...)
compat: java.util.WeakHashMap#constructors
---

# WeakHashMap(...)

```java
public WeakHashMap()
public WeakHashMap(java.util.Map<? extends K, ? extends V> map)
public WeakHashMap(int initialCapacity)
public WeakHashMap(int initialCapacity, float loadFactor)
```

## 描述

`WeakHashMap` 的四个构造器：无参版本使用默认初始容量 16 和默认负载因子 0.75；带 `initialCapacity` 的版本可指定初始容量，带 `loadFactor` 的版本可同时指定负载因子；接收 `Map` 的版本用指定 map 的全部映射构造新表，使用默认负载因子 0.75，并分配足以容纳这些映射的初始容量。

四个构造器创建的都是空表（复制构造器除外，它创建后立即装入 `map` 的全部映射）。弱键的语义与构造器无关：键以弱引用的方式保存，不再被普通强引用指向时，对应条目可能被垃圾回收器清除。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要复制到新 <code>WeakHashMap</code> 中的映射，复制的是键值关系；新表与传入的 map 之后互相独立。不能为 <code>null</code>。</dd>
<dt><code>initialCapacity</code></dt>
<dd><code>WeakHashMap</code> 的初始容量。容量为负时抛异常；超过实现允许的最大容量时会被截断为最大容量（约 2 的 30 次方），不抛异常。</dd>
<dt><code>loadFactor</code></dt>
<dd><code>WeakHashMap</code> 的负载因子。必须大于 0，否则抛异常（实现同样拒绝 <code>NaN</code>）。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `initialCapacity` 为负数（两个带容量的构造器） | `IllegalArgumentException`，消息形如 `Illegal Initial Capacity: -1` |
| `loadFactor` 小于等于 0，或为 `NaN`（双参构造器） | `IllegalArgumentException`，消息形如 `Illegal Load factor: 0.0` |
| 传入的 `map` 为 `null`（复制构造器） | `NullPointerException` |

## 示例

**默认构造器**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#constructors-default -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
System.out.println("默认构造后 put，get(甲): " + map.get("甲") + "，size: " + map.size());
// => 默认构造后 put，get(甲): 1，size: 1
```
<!-- /doctest -->

**指定容量、负载因子**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#constructors-capacity -->
```java
WeakHashMap<String, Integer> byCapacity = new WeakHashMap<String, Integer>(64);
byCapacity.put("甲", 1);
WeakHashMap<String, Integer> byBoth = new WeakHashMap<String, Integer>(32, 0.5f);
byBoth.put("乙", 2);
System.out.println("指定初始容量: " + byCapacity.get("甲"));
// => 指定初始容量: 1
System.out.println("指定容量与负载因子: " + byBoth.get("乙"));
// => 指定容量与负载因子: 2
```
<!-- /doctest -->

**非法容量与负载因子**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#constructors-illegal -->
```java
try {
    new WeakHashMap<String, Integer>(-1);
} catch (IllegalArgumentException e) {
    System.out.println("负容量抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 负容量抛: IllegalArgumentException，消息: Illegal Initial Capacity: -1
}
try {
    new WeakHashMap<String, Integer>(16, 0.0f);
} catch (IllegalArgumentException e) {
    System.out.println("负载因子为 0 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 负载因子为 0 抛: IllegalArgumentException，消息: Illegal Load factor: 0.0
}
try {
    new WeakHashMap<String, Integer>(16, Float.NaN);
} catch (IllegalArgumentException e) {
    System.out.println("负载因子为 NaN 抛: " + e.getClass().getSimpleName() + "，消息: " + e.getMessage());
// => 负载因子为 NaN 抛: IllegalArgumentException，消息: Illegal Load factor: NaN
}
```
<!-- /doctest -->

**复制构造器**

传入的 `map` 为 `null` 时，构造器在读取其大小时就会抛出 `NullPointerException`：

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#constructors-copy -->
```java
Map<String, Integer> source = new WeakHashMap<String, Integer>();
source.put("甲", 1);
source.put("乙", 2);
WeakHashMap<String, Integer> copy = new WeakHashMap<String, Integer>(source);
System.out.println("复制后 size: " + copy.size() + "，get(甲): " + copy.get("甲"));
// => 复制后 size: 2，get(甲): 1
copy.put("丙", 3);
System.out.println("改副本不影响原 map: " + source.containsKey("丙"));
// => 改副本不影响原 map: false
try {
    new WeakHashMap<String, Integer>((Map<String, Integer>) null);
} catch (NullPointerException e) {
    System.out.println("map 为 null 抛: " + e.getClass().getSimpleName());
// => map 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#WeakHashMap, java.util.WeakHashMap#WeakHashMap-MapextendsK-extendsV, java.util.WeakHashMap#WeakHashMap-int, java.util.WeakHashMap#WeakHashMap-int-float}}

## 参见

- {{Jref java.util.WeakHashMap#put}}：向表中放入映射
- {{Jref java.util.WeakHashMap#putAll}}：复制构造器内部使用的批量写入方法
- [`WeakHashMap`](../index.md)：这个类型的全部成员
