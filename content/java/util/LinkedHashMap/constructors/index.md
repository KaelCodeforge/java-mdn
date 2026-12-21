---
title: LinkedHashMap(...)
compat: java.util.LinkedHashMap#constructors
---

# LinkedHashMap(...)

```java
public LinkedHashMap()
public LinkedHashMap(java.util.Map<? extends K, ? extends V> map)
public LinkedHashMap(int initialCapacity)
public LinkedHashMap(int initialCapacity, float loadFactor)
public LinkedHashMap(int initialCapacity, float loadFactor, boolean accessOrder)
```

## 描述

`LinkedHashMap` 的构造器重载组，共 5 个重载，用来创建指定初始容量、负载因子、排序模式或初始内容的链式哈希映射。

无参构造器创建空 map，初始容量 16、负载因子 0.75、按插入顺序迭代。指定容量的构造器同样按插入顺序，负载因子为默认的 0.75。带三个参数的构造器可以指定排序模式：`accessOrder` 为 `true` 时按访问顺序迭代，为 `false` 时按插入顺序迭代。复制构造器创建一个插入顺序的 map，包含指定 map 的全部映射，使用默认负载因子 0.75，初始容量足以容纳指定 map 中的映射，迭代顺序与指定 map 的迭代顺序一致。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要复制其映射的 map，新 map 的顺序与它一致；为 <code>null</code> 时抛出异常。</dd>
<dt><code>initialCapacity</code></dt>
<dd>初始容量，必须大于等于 0。</dd>
<dt><code>loadFactor</code></dt>
<dd>负载因子，必须为正数。</dd>
<dt><code>accessOrder</code></dt>
<dd>排序模式：<code>true</code> 表示访问顺序，<code>false</code> 表示插入顺序。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `initialCapacity` 小于 0 | `IllegalArgumentException` |
| `loadFactor` 非正（小于等于 0） | `IllegalArgumentException` |
| 复制构造器的 `map` 为 `null` | `NullPointerException` |

## 示例

**无参构造器**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#constructors-default -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
    map.put("b", 2);
    map.put("a", 1);
    System.out.println("size -> " + map.size());
// => size -> 2
    System.out.println("迭代顺序 -> " + map);
// => 迭代顺序 -> {b=2, a=1}
    System.out.println("get(\"a\") -> " + map.get("a"));
// => get("a") -> 1
}
```
<!-- /doctest -->

**指定初始容量**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#constructors-capacity -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>(32);
    map.put("k", 1);
    System.out.println("内容 -> " + map);
// => 内容 -> {k=1}
    try {
        new LinkedHashMap<String, Integer>(-1);
    } catch (IllegalArgumentException ex) {
        System.out.println("负初始容量 -> " + ex.getClass().getName());
// => 负初始容量 -> java.lang.IllegalArgumentException
    }
}
```
<!-- /doctest -->

**指定容量与负载因子**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#constructors-load -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>(32, 0.5f);
    map.put("x", 1);
    System.out.println("内容 -> " + map);
// => 内容 -> {x=1}
    try {
        new LinkedHashMap<String, Integer>(16, 0.0f);
    } catch (IllegalArgumentException ex) {
        System.out.println("负载因子为 0 -> " + ex.getClass().getName());
// => 负载因子为 0 -> java.lang.IllegalArgumentException
    }
    try {
        new LinkedHashMap<String, Integer>(-1, 0.5f);
    } catch (IllegalArgumentException ex) {
        System.out.println("负初始容量 -> " + ex.getClass().getName());
// => 负初始容量 -> java.lang.IllegalArgumentException
    }
}
```
<!-- /doctest -->

**指定排序模式**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#constructors-access-order -->
```java
{
    LinkedHashMap<String, Integer> insertion = new LinkedHashMap<String, Integer>(16, 0.75f, false);
    LinkedHashMap<String, Integer> access = new LinkedHashMap<String, Integer>(16, 0.75f, true);
    insertion.put("a", 1);
    insertion.put("b", 2);
    insertion.put("c", 3);
    access.put("a", 1);
    access.put("b", 2);
    access.put("c", 3);
    insertion.get("a");
    access.get("a");
    System.out.println("false（插入顺序）-> " + insertion);
// => false（插入顺序）-> {a=1, b=2, c=3}
    System.out.println("true（访问顺序）-> " + access);
// => true（访问顺序）-> {b=2, c=3, a=1}
}
```
<!-- /doctest -->

**从已有 map 复制**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#constructors-map -->
```java
{
    Map<String, Integer> source = new LinkedHashMap<String, Integer>();
    source.put("b", 2);
    source.put("a", 1);
    LinkedHashMap<String, Integer> copy = new LinkedHashMap<String, Integer>(source);
    System.out.println("复制内容与顺序 -> " + copy);
// => 复制内容与顺序 -> {b=2, a=1}
    source.put("c", 3);
    System.out.println("修改原 map 不影响副本 -> " + copy);
// => 修改原 map 不影响副本 -> {b=2, a=1}
    try {
        new LinkedHashMap<String, Integer>((Map<String, Integer>) null);
    } catch (NullPointerException ex) {
        System.out.println("null map -> " + ex.getClass().getSimpleName());
// => null map -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedHashMap#LinkedHashMap, java.util.LinkedHashMap#LinkedHashMap-MapextendsK-extendsV, java.util.LinkedHashMap#LinkedHashMap-int, java.util.LinkedHashMap#LinkedHashMap-int-float, java.util.LinkedHashMap#LinkedHashMap-int-float-boolean}}

## 参见

- {{Jref java.util.LinkedHashMap#get}}：构造后按键取值
- {{Jref java.util.LinkedHashMap#removeEldestEntry}}：自定义淘汰策略
- [`LinkedHashMap`](../index.md)：这个类型的全部成员
