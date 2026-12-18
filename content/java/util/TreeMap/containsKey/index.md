---
title: containsKey()
compat: java.util.TreeMap#containsKey
---

# containsKey()

```java
public boolean containsKey(Object key)
```

## 描述

`TreeMap` 的 **`containsKey`** 判断这个映射是否包含指定键的映射关系，包含则返回 `true`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要检查是否存在的键。</dd>
</dl>

## 返回值

如果映射中存在该键的映射则返回 `true`，否则返回 `false`。即使该键显式映射到 `null`，只要键存在就返回 `true`；这可以和 {{Jref java.util.TreeMap#get}} 配合区分「没有该键」与「键映射到 null」。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的键无法与映射中现有的键比较 | `ClassCastException` |
| 指定的键为 `null` 且映射使用自然顺序，或其比较器不允许 `null` 键 | `NullPointerException` |

## 示例

**判断键是否存在**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#containsKey-basic -->
```java
TreeMap<String, Integer> containsMap = new TreeMap<>();
containsMap.put("apple", 1);
containsMap.put("empty", null);
System.out.println("存在 -> " + containsMap.containsKey("apple"));
// => 存在 -> true
System.out.println("存在但值为 null -> " + containsMap.containsKey("empty"));
// => 存在但值为 null -> true
System.out.println("不存在 -> " + containsMap.containsKey("banana"));
// => 不存在 -> false
```
<!-- /doctest -->

**非法键**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#containsKey-errors -->
```java
TreeMap<Object, Integer> containsMixed = new TreeMap<>();
containsMixed.put("a", 1);
try {
    containsMixed.containsKey(null);
} catch (NullPointerException e) {
    System.out.println("null 键 -> " + e.getClass().getSimpleName());
// => null 键 -> NullPointerException
}
try {
    containsMixed.containsKey(Integer.valueOf(1));
} catch (ClassCastException e) {
    System.out.println("不可比较的键 -> " + e.getClass().getSimpleName());
// => 不可比较的键 -> ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#containsKey}}

## 参见

- {{Jref java.util.TreeMap#get}} —— 取出该键对应的值
- {{Jref java.util.TreeMap#containsValue}} —— 判断值是否存在
- [`TreeMap`](../index.md) —— 这个类型的全部成员
