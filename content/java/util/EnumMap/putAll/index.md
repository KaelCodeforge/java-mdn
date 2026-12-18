---
title: putAll()
compat: java.util.EnumMap#putAll
---

# putAll()

```java
public void putAll(java.util.Map<? extends K, ? extends V> map)
```

## 描述

`EnumMap` 的 **`putAll`** 把指定 map 中的全部映射复制到这张 map，覆盖目标中同键的旧值。

如果传入的也是 `EnumMap`，且键类型相同，会直接按数组位置复制，只复制源表中有映射的条目。如果键类型不同：源表为空则什么也不做，源表非空则抛 `ClassCastException`。传入普通 `Map` 时逐个复制条目，源 map 中不能含 `null` 键。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要复制进来的映射，不能为 <code>null</code>。键类型与本表不同的非空 <code>EnumMap</code> 不被接受。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `map` 为 `null` | `NullPointerException` |
| `map` 是键类型不同的非空 `EnumMap` | `ClassCastException` |
| `map` 中有 `null` 键（普通 `Map` 的情况） | `NullPointerException` |

## 示例

**复制、键类型不同与 null**

<!-- doctest java/util/EnumMap/EnumMapBasics.java#putAll-basic -->
```java
EnumMap<Day, String> target = new EnumMap<Day, String>(Day.class);
target.put(Day.MON, "旧值");
Map<Day, String> src = new HashMap<Day, String>();
src.put(Day.MON, "新值");
src.put(Day.TUE, "开会");
target.putAll(src);
System.out.println("MON = " + target.get(Day.MON) + ", TUE = " + target.get(Day.TUE) + ", size = " + target.size());
// => MON = 新值, TUE = 开会, size = 2
Map<Color, String> otherColor = new EnumMap<Color, String>(Color.class);
otherColor.put(Color.RED, "红");
try {
    Map rawTarget = target;
    rawTarget.putAll(otherColor);
} catch (ClassCastException e) {
    System.out.println("键类型不同的非空 EnumMap 抛 " + e.getClass().getSimpleName());
// => 键类型不同的非空 EnumMap 抛 ClassCastException
}
Map<Color, String> emptyOtherColor = new EnumMap<Color, String>(Color.class);
Map rawTarget2 = target;
rawTarget2.putAll(emptyOtherColor);
System.out.println("键类型不同的空 EnumMap 无操作, size = " + target.size());
// => 键类型不同的空 EnumMap 无操作, size = 2
try {
    Map rawTarget3 = target;
    rawTarget3.putAll(null);
} catch (NullPointerException e) {
    System.out.println("null map 抛 " + e.getClass().getSimpleName());
// => null map 抛 NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.EnumMap#putAll}}

## 参见

- {{Jref java.util.EnumMap#put}} —— 写入单个键值
- {{Jref java.util.EnumMap#EnumMap-Class}} —— 从已有 map 直接构造
- [`EnumMap`](../index.md) —— 这个类型的全部成员
