---
title: putAll()
compat: java.util.TreeMap#putAll
---

# putAll()

```java
public void putAll(java.util.Map<? extends K, ? extends V> map)
```

## 描述

`TreeMap` 的 **`putAll(Map<? extends K, ? extends V> map)`** 把指定 map 里的全部映射复制到当前 map，效果等价于对来源中的每个映射调用一次 {{Jref java.util.TreeMap#put}}；当前 map 中与来源键重复的映射会被来源的值替换。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要复制进当前 map 的映射集合；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `map` 为 `null` | `NullPointerException` |
| 来源包含 `null` 键，而当前 map 使用自然排序或 `Comparator` 不允许 `null` 键 | `NullPointerException` |
| 来源中的键或值类型不能存入当前 map | `ClassCastException` |

## 示例

把普通 map 与 `SortedMap` 的内容合并进来：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#putAll-basic -->
```java
Map<String, Integer> source = new HashMap<String, Integer>();
source.put("b", 2);
source.put("a", 1);
TreeMap<String, Integer> putAllMap = new TreeMap<String, Integer>();
putAllMap.put("b", 99);
putAllMap.putAll(source);
System.out.println("putAll 后按 key 排序，已有 b 被覆盖 -> " + putAllMap);
// => putAll 后按 key 排序，已有 b 被覆盖 -> {a=1, b=2}
TreeMap<String, Integer> fromSorted = new TreeMap<String, Integer>();
fromSorted.putAll(putAllMap);
System.out.println("putAll 一个 SortedMap -> " + fromSorted);
// => putAll 一个 SortedMap -> {a=1, b=2}
```
<!-- /doctest -->

参数为 `null` 或来源含 `null` 键：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#putAll-exception -->
```java
TreeMap<String, Integer> putAllExMap = new TreeMap<String, Integer>();
try {
    putAllExMap.putAll(null);
} catch (NullPointerException ex) {
    System.out.println("putAll(null) -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => putAll(null) -> java.lang.NullPointerException - null
}
Map<String, Integer> nullKeySource = new HashMap<String, Integer>();
nullKeySource.put(null, 1);
try {
    putAllExMap.putAll(nullKeySource);
} catch (NullPointerException ex) {
    System.out.println("来源含 null key -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 来源含 null key -> java.lang.NullPointerException - null
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#putAll}}

## 参见

- {{Jref java.util.TreeMap#put}}：插入或覆盖单个映射
- {{Jref java.util.TreeMap#replaceAll}}：逐条替换值
- {{Jref java.util.TreeMap#size}}：复制前后的条目数
- [`TreeMap`](../index.md)：这个类型的全部成员
