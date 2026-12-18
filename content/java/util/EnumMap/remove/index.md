---
title: remove()
compat: java.util.EnumMap#remove
---

# remove()

```java
public V remove(Object key)
```

## 描述

`EnumMap` 的 **`remove`** 如果存在指定键的映射，就把它从这张 map 中删除。

键按引用身份匹配，只有本表的枚举常量才会被删除。传 `null` 或别的枚举类型时不会抛异常，直接返回 `null`。删除后该键不再有映射，即使它之前映射到 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要删除其映射的键；为 <code>null</code> 或类型不符时返回 <code>null</code>。</dd>
</dl>

## 返回值

返回该键之前关联的值；如果之前没有该键的条目，返回 `null`。返回 `null` 也可能是之前该键就映射到 `null`，此时仍会把该键的映射删掉。

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#remove-basic -->
```java
EnumMap<Day, String> r = new EnumMap<Day, String>(Day.class);
r.put(Day.MON, "写代码");
r.put(Day.TUE, null);
System.out.println("remove(MON) 返回 = " + r.remove(Day.MON));
// => remove(MON) 返回 = 写代码
System.out.println("MON 已删除 = " + !r.containsKey(Day.MON));
// => MON 已删除 = true
System.out.println("remove(WED) 不存在返回 = " + r.remove(Day.WED));
// => remove(WED) 不存在返回 = null
System.out.println("remove(TUE) 映射到 null 返回 = " + r.remove(Day.TUE) + ", 删后 containsKey(TUE) = " + r.containsKey(Day.TUE));
// => remove(TUE) 映射到 null 返回 = null, 删后 containsKey(TUE) = false
System.out.println("remove(null) = " + r.remove(null));
// => remove(null) = null
System.out.println("remove(别的枚举类型) = " + r.remove(Color.RED));
// => remove(别的枚举类型) = null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#remove}}

## 参见

- {{Jref java.util.EnumMap#put}} —— 写入映射
- {{Jref java.util.EnumMap#clear}} —— 清空所有映射
- [`EnumMap`](../index.md) —— 这个类型的全部成员
