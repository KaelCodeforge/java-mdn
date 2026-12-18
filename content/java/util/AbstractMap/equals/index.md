---
title: equals()
compat: java.util.AbstractMap#equals
---

# equals()

```java
public boolean equals(Object object)
```

## 描述

把指定对象与当前 map 做**相等性比较**：如果对方也是一个 map，并且两个 map 表示**相同的映射集合**，返回 `true`。更正式地说，`m1` 和 `m2` 表示相同映射当且仅当 `m1.entrySet().equals(m2.entrySet())`。这保证了 `equals` 在不同的 `Map` 实现之间也能正确工作（例如 `HashMap` 与 `TreeMap` 内容相同时互相相等）。

`AbstractMap` 的默认实现按以下顺序判断：

1. 如果对方就是当前对象本身（`==`），直接返回 `true`；
2. 如果对方不是 `Map`，返回 `false`；
3. 如果对方的 `size()` 与当前 map 不同，返回 `false`；
4. 遍历当前 map 的 `entrySet()`，逐个检查对方 map 是否包含相同的映射：值不为 `null` 时用 `value.equals(other.get(key))` 比较；值为 `null` 时要求对方 `get(key) == null` 且 `containsKey(key)` 为 `true`；
5. 比较过程中如果对方 `get` 抛出 `ClassCastException` 或 `NullPointerException`，默认实现会捕获并返回 `false`；全部匹配则返回 `true`。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要与当前 map 比较相等性的对象，任何类型都可以传入；不是 <code>Map</code> 时返回 <code>false</code>。</dd>
</dl>

## 返回值

返回 `boolean`：

- 对方是 map 且包含完全相同的键值对时返回 `true`，与两个 map 的具体实现类、迭代顺序无关；
- 对方为 `null`、不是 `Map`、大小不同或存在任何不一致的映射时返回 `false`；
- 条目的值为 `null` 也能正确比较（依赖 `containsKey` 区分“不存在”与“值为 `null`”）。

## 示例

同一个 `SimpleMap` 与另一种 `Map` 实现（`LinkedHashMap`）映射相同时互相相等，键值变化或大小不同则不等：

<!-- doctest java/util/AbstractMap/AbstractMapBasics.java#equals -->
```java
SimpleMap<String, Integer> m1 = new SimpleMap<String, Integer>();
m1.entries.add(new AbstractMap.SimpleEntry<String, Integer>("a", 1));
m1.entries.add(new AbstractMap.SimpleEntry<String, Integer>("b", null));
Map<String, Integer> hash = new LinkedHashMap<String, Integer>();
hash.put("a", 1);
hash.put("b", null);
System.out.println("与另一种 Map 实现映射相同: " + m1.equals(hash));
// => 与另一种 Map 实现映射相同: true
System.out.println("自身 equals: " + m1.equals(m1));
// => 自身 equals: true
hash.put("b", 2);
System.out.println("映射不同: " + m1.equals(hash));
// => 映射不同: false
System.out.println("与 null 比较: " + m1.equals(null));
// => 与 null 比较: false
System.out.println("与非 Map 比较: " + m1.equals("a=1"));
// => 与非 Map 比较: false
ModifiableMap<String, Integer> extra = new ModifiableMap<String, Integer>();
extra.put("a", 1);
System.out.println("size 不同: " + m1.equals(extra));
// => size 不同: false
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.AbstractMap#equals}}

## 参见

- {{Jref java.util.AbstractMap#hashCode}} —— 与 `equals` 配套的哈希约定
- {{Jref java.util.Map#equals}} —— 接口定义的相等性约定
- [`AbstractMap`](../index.md) —— 这个类型的全部成员
