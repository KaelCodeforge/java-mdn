---
title: containsKey()
compat: java.util.EnumMap#containsKey
---

# containsKey()

```java
public boolean containsKey(Object key)
```

## 描述

`EnumMap` 的 **`containsKey`** 判断这张 map 是否包含指定键的映射；键映射到 `null` 也算「包含」。

键按引用身份（枚举常量本身）匹配：只有属于本表键类型的枚举常量才可能返回 `true`。传 `null` 或别的枚举类型的常量不会抛异常，只返回 `false`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要检查是否存在的键；可以是 <code>null</code> 或其他枚举类型的常量，这些情况都返回 <code>false</code>。</dd>
</dl>

## 返回值

如果 map 中存在该键的映射则返回 `true`，否则返回 `false`。键存在且值为 `null` 时返回 `true`，可用它与 {{Jref java.util.EnumMap#get}} 返回 `null` 的情况做区分。

## 示例

<!-- doctest java/util/EnumMap/EnumMapBasics.java#containsKey-basic -->
```java
EnumMap<Day, String> ck = new EnumMap<Day, String>(Day.class);
ck.put(Day.MON, "写代码");
ck.put(Day.TUE, null);
System.out.println("MON 有映射 = " + ck.containsKey(Day.MON));
// => MON 有映射 = true
System.out.println("TUE 映射到 null 也算有 = " + ck.containsKey(Day.TUE));
// => TUE 映射到 null 也算有 = true
System.out.println("WED 没有映射 = " + ck.containsKey(Day.WED));
// => WED 没有映射 = false
System.out.println("null 键 = " + ck.containsKey(null));
// => null 键 = false
System.out.println("别的枚举类型 = " + ck.containsKey(Color.RED));
// => 别的枚举类型 = false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#containsKey}}

## 参见

- {{Jref java.util.EnumMap#get}} —— 按键取值
- {{Jref java.util.EnumMap#containsValue}} —— 按值检查是否存在
- [`EnumMap`](../index.md) —— 这个类型的全部成员
