---
title: remove()
compat: java.util.TreeMap#remove
---

# remove()

```java
public V remove(Object key)
```

## 描述

`TreeMap` 的 **`remove(Object key)`** 从这个 `TreeMap` 中删除指定键的映射（如果存在），并返回该键之前关联的值。键不存在时什么都不改，返回 `null`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要移除映射的键。</dd>
</dl>

## 返回值

返回类型是 `V`：该键之前关联的值；map 中本来没有这个键的映射时返回 `null`。返回 `null` 也可能是此前把 `null` 关联到了该键，可用 {{Jref java.util.TreeMap#containsKey}} 区分。调用返回后，map 不再包含该键的映射，大小相应减一。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 无法与当前 map 中的键比较 | `ClassCastException` |
| `key` 为 `null`，且 map 使用自然排序或其 `Comparator` 不允许 `null` 键 | `NullPointerException` |

## 示例

删除存在的键与不存在的键：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#remove-basic -->
```java
TreeMap<String, Integer> removeMap = new TreeMap<String, Integer>();
removeMap.put("a", 1);
removeMap.put("b", 2);
System.out.println("remove 存在的 key 返回旧值 -> " + removeMap.remove("a") + "，剩余 " + removeMap);
// => remove 存在的 key 返回旧值 -> 1，剩余 {b=2}
System.out.println("remove 不存在的 key 返回 -> " + removeMap.remove("a"));
// => remove 不存在的 key 返回 -> null
```
<!-- /doctest -->

`null` 键与不可比较的键类型：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#remove-exception -->
```java
TreeMap<String, Integer> removeExMap = new TreeMap<String, Integer>();
removeExMap.put("b", 2);
try {
    removeExMap.remove(null);
} catch (NullPointerException ex) {
    System.out.println("自然排序传 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 自然排序传 null -> java.lang.NullPointerException - null
}
try {
    ((TreeMap) removeExMap).remove(Integer.valueOf(1));
} catch (ClassCastException ex) {
    System.out.println("不可比较的 key 类型 -> " + ex.getClass().getName());
// => 不可比较的 key 类型 -> java.lang.ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#remove}}

## 参见

- {{Jref java.util.TreeMap#get}}：只读地取值
- {{Jref java.util.TreeMap#put}}：插入或覆盖映射
- {{Jref java.util.TreeMap#containsKey}}：确认键是否存在
- {{Jref java.util.TreeMap#pollFirstEntry}}：删除并返回最小条目
- [`TreeMap`](../index.md)：这个类型的全部成员
