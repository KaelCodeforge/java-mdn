---
title: put()
compat: java.util.TreeMap#put
---

# put()

```java
public V put(K key, V value)
```

## 描述

`TreeMap` 的 **`put(K key, V value)`** 把指定键关联到指定值；如果 map 之前已经有这个键的映射，旧值会被替换，并返回旧值。`TreeMap` 的查找和插入基于红黑树，键按自然顺序或构造时传入的 `Comparator` 排序，`put` 的定位开销是 `O(log n)`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要关联值的键。键类型必须能与 map 中已有的键比较，且不能为 <code>null</code>（除非 map 使用了允许 <code>null</code> 的 <code>Comparator</code>）。</dd>
<dt><code>value</code></dt>
<dd>要与该键关联的值。<code>TreeMap</code> 不禁止 <code>null</code> 值。</dd>
</dl>

## 返回值

返回类型是 `V`：之前与该键关联的值；如果此前没有这个键的映射，返回 `null`。返回 `null` 也可能表示此前显式把 `null` 作为值关联到了该键，可以用 {{Jref java.util.TreeMap#containsKey}} 区分。插入新键时大小加一，覆盖旧键时大小不变。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 无法与当前 map 中的键比较 | `ClassCastException` |
| `key` 为 `null`，且 map 使用自然排序或其 `Comparator` 不允许 `null` 键 | `NullPointerException` |

## 示例

新键与覆盖已有键：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#put-basic -->
```java
TreeMap<String, Integer> putMap = new TreeMap<String, Integer>();
System.out.println("put 新 key 返回 -> " + putMap.put("b", 2));
// => put 新 key 返回 -> null
putMap.put("a", 1);
System.out.println("put 已存在 key 返回旧值 -> " + putMap.put("b", 20));
// => put 已存在 key 返回旧值 -> 2
System.out.println("put 后 -> " + putMap + "，size=" + putMap.size());
// => put 后 -> {a=1, b=20}，size=2
```
<!-- /doctest -->

`null` 值是被允许的，但与「没有映射」的 `null` 返回值同为 `null`：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#put-null-value -->
```java
TreeMap<String, Integer> nullValueMap = new TreeMap<String, Integer>();
System.out.println("首次 put null 值返回 -> " + nullValueMap.put("a", null));
// => 首次 put null 值返回 -> null
System.out.println("containsKey(a) -> " + nullValueMap.containsKey("a") + "，get(a) -> " + nullValueMap.get("a"));
// => containsKey(a) -> true，get(a) -> null
System.out.println("再 put 非空值 -> " + nullValueMap.put("a", 1));
// => 再 put 非空值 -> null
```
<!-- /doctest -->

自然排序拒绝 `null` 键，自定义 `Comparator` 可以允许：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#put-exception -->
```java
TreeMap<String, Integer> putExMap = new TreeMap<String, Integer>();
putExMap.put("b", 2);
try {
    putExMap.put(null, 9);
} catch (NullPointerException ex) {
    System.out.println("自然排序传 null key -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 自然排序传 null key -> java.lang.NullPointerException - null
}
try {
    ((TreeMap) putExMap).put(Integer.valueOf(1), 9);
} catch (ClassCastException ex) {
    System.out.println("key 类型不可比较 -> " + ex.getClass().getName());
// => key 类型不可比较 -> java.lang.ClassCastException
}
TreeMap<String, Integer> nullsFirst = new TreeMap<String, Integer>(Comparator.nullsFirst(Comparator.<String>naturalOrder()));
System.out.println("comparator 允许 null 时 put(null, 0) 返回 -> " + nullsFirst.put(null, 0));
// => comparator 允许 null 时 put(null, 0) 返回 -> null
System.out.println("允许 null 的 map -> " + nullsFirst);
// => 允许 null 的 map -> {null=0}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#put}}

## 参见

- {{Jref java.util.TreeMap#get}}：按 key 取值
- {{Jref java.util.TreeMap#containsKey}}：判断是否存在映射
- {{Jref java.util.TreeMap#replace}}：只在键已存在或值匹配时替换
- {{Jref java.util.TreeMap#remove}}：删除映射
- [`TreeMap`](../index.md)：这个类型的全部成员
