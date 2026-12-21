---
title: IdentityHashMap(...)
compat: java.util.IdentityHashMap#constructors
---

# IdentityHashMap(...)

```java
public IdentityHashMap()
public IdentityHashMap(java.util.Map<? extends K, ? extends V> map)
public IdentityHashMap(int expectedMaximumSize)
```

## 描述

创建空的或带初始内容的 `IdentityHashMap`。有三个重载：无参构造器用默认的期望最大容量（21）；带 `int` 的构造器指定期望最大容量；带 `Map` 的构造器把另一个 map 的键值映射复制进来。

传入的期望最大容量只是性能调优参数，不影响语义：内部会据此决定哈希表初始的桶数。如果之后放入的键值映射数明显超过期望最大容量，桶数会增加（再哈希）。在已有 map 上构造时，传入 map 中的键引用会被直接使用，不会复制键或值对象。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要复制进新 map 的键值映射所在的 map。复制的是键和值的引用，不是对象本身。</dd>
<dt><code>expectedMaximumSize</code></dt>
<dd>map 预期最多持有的键值映射数量。取值只是性能提示，可以小于实际要放入的条目数。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `expectedMaximumSize` 为负数 | `IllegalArgumentException` |
| 传入的 `map` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#constructors -->
```java
IdentityHashMap<String, String> empty = new IdentityHashMap<String, String>();
System.out.println("构造器默认 size: " + empty.size());
// => 构造器默认 size: 0
IdentityHashMap<String, String> sized = new IdentityHashMap<String, String>(64);
System.out.println("指定期望容量 size: " + sized.size());
// => 指定期望容量 size: 0
Map<String, String> src = new HashMap<String, String>();
src.put("k", "v");
IdentityHashMap<String, String> copied = new IdentityHashMap<String, String>(src);
System.out.println("从 Map 构造 size: " + copied.size());
// => 从 Map 构造 size: 1
try {
    new IdentityHashMap<String, String>(-1);
} catch (IllegalArgumentException e) {
    System.out.println("负数容量抛: " + e.getClass().getSimpleName() + "，消息 " + e.getMessage());
// => 负数容量抛: IllegalArgumentException，消息 expectedMaxSize is negative: -1
}
try {
    new IdentityHashMap<String, String>((Map<String, String>) null);
} catch (NullPointerException e) {
    System.out.println("null map 抛: " + e.getClass().getSimpleName());
// => null map 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#IdentityHashMap, java.util.IdentityHashMap#IdentityHashMap-MapextendsK-extendsV, java.util.IdentityHashMap#IdentityHashMap-int}}

## 参见

- {{Jref java.util.IdentityHashMap#put}}：向新建的 map 放入键值
- {{Jref java.util.IdentityHashMap#putAll}}：批量复制另一个 map 的映射
- [`IdentityHashMap`](../index.md)：这个类的全部成员
