---
title: get()
compat: java.util.EnumMap#get
---

# get()

```java
public V get(Object key)
```

## 描述

`EnumMap` 的 **`get`** 返回指定键所映射的值；如果这张 map 没有该键的映射，返回 `null`。

键按引用相等（`key == k`）匹配，最多只有一个这样的映射。返回 `null` 并不一定表示键不存在，也可能是该键被显式映射到了 `null`，需要区分时用 {{Jref java.util.EnumMap#containsKey}}。传 `null` 或者不属于本表键类型的枚举常量时，不会抛异常，直接返回 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要取其映射值的键；为 <code>null</code> 或类型不符时返回 <code>null</code>。</dd>
</dl>

## 返回值

返回键当前映射的值 `V`；没有映射或键的类型不属于这张 map 时返回 `null`。返回的是存入时的引用本身，不会复制值对象。

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#get-basic -->
```java
EnumMap<Day, String> g = new EnumMap<Day, String>(Day.class);
g.put(Day.MON, "写代码");
g.put(Day.TUE, null);
System.out.println("get(MON) = " + g.get(Day.MON));
// => get(MON) = 写代码
System.out.println("未映射的 get(WED) = " + g.get(Day.WED));
// => 未映射的 get(WED) = null
System.out.println("映射到 null 的 get(TUE) = " + g.get(Day.TUE));
// => 映射到 null 的 get(TUE) = null
System.out.println("null 键的 get = " + g.get(null));
// => null 键的 get = null
System.out.println("别的枚举类型的 get = " + g.get(Color.RED));
// => 别的枚举类型的 get = null
System.out.println("用 containsKey 区分 TUE 与 WED = " + g.containsKey(Day.TUE) + " / " + g.containsKey(Day.WED));
// => 用 containsKey 区分 TUE 与 WED = true / false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#get}}

## 参见

- {{Jref java.util.EnumMap#put}} —— 写入映射
- {{Jref java.util.EnumMap#containsKey}} —— 区分「没有映射」与「映射到 null」
- [`EnumMap`](../index.md) —— 这个类型的全部成员
