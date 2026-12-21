---
title: getOrDefault()
compat: java.util.LinkedHashMap#getOrDefault
---

# getOrDefault()

```java
public V getOrDefault(Object key, V defaultValue)
```

## 描述

`LinkedHashMap` 的 **`getOrDefault`** 返回指定键所映射的值；如果 map 中不包含该键的映射，则返回给定的默认值 `defaultValue`。

与 {{Jref java.util.LinkedHashMap#get}} 的区别只在「键不存在」这一种情况：`get` 返回 `null`，`getOrDefault` 返回调用方给的默认值。如果键存在但被显式映射为 `null`，它仍被视为「有映射」，返回的是那个 `null`，不会回退到 `defaultValue`。查询本身不会向 map 写入任何映射。

在**访问顺序**的 `LinkedHashMap` 中，命中已有键同样算一次访问：对应条目会被移动到最近访问的位置。`LinkedHashMap` 允许 `null` 键和 `null` 值，因此 `key` 与 `defaultValue` 都可以是 `null`。

官方对 `Map` 默认实现的说明（@implSpec）：默认实现不保证此方法的同步或原子性，任何提供原子性保证的实现都必须重写此方法并说明其并发特性。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要返回其关联值的键；可以为 <code>null</code>，按 <code>equals</code> 比较。</dd>
<dt><code>defaultValue</code></dt>
<dd>键的默认映射：map 中不存在该键的映射时返回这个值；可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `V`：如果存在该键的映射，返回与之关联的当前值（即使这个值是 `null`）；否则返回 `defaultValue`。不会修改 map 的映射内容；在访问顺序 map 上命中会调整迭代顺序。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 键的类型对此 map 不合适（官方 map 接口约定的可选行为） | `ClassCastException` |
| 指定的键为 `null` 且此 map 不允许 `null` 键（官方 map 接口约定的可选行为）；`LinkedHashMap` 允许 `null` 键，不会因此抛出 | `NullPointerException` |

## 示例

**存在、缺失与映射为 null 的键**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#getOrDefault-basic -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
    map.put("a", 1);
    map.put("b", null);
    System.out.println("getOrDefault(\"a\", 99) -> " + map.getOrDefault("a", 99));
// => getOrDefault("a", 99) -> 1
    System.out.println("getOrDefault(\"z\", 99) -> " + map.getOrDefault("z", 99));
// => getOrDefault("z", 99) -> 99
    System.out.println("getOrDefault(\"b\", 99)（值为 null）-> " + map.getOrDefault("b", 99));
// => getOrDefault("b", 99)（值为 null）-> null
    System.out.println("查询不写入键 -> containsKey(\"z\") = " + map.containsKey("z"));
// => 查询不写入键 -> containsKey("z") = false
    LinkedHashMap<String, Integer> access = new LinkedHashMap<String, Integer>(16, 0.75f, true);
    access.put("x", 1);
    access.put("y", 2);
    access.getOrDefault("x", 0);
    System.out.println("访问顺序 map 上 getOrDefault 命中后 -> " + access);
// => 访问顺序 map 上 getOrDefault 命中后 -> {y=2, x=1}
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedHashMap#getOrDefault}}

## 参见

- {{Jref java.util.LinkedHashMap#get}}：键不存在时返回 `null`
- {{Jref java.util.LinkedHashMap#containsValue}}：按值查找
- [`LinkedHashMap`](../index.md)：这个类型的全部成员
