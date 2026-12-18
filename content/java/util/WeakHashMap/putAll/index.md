---
title: putAll()
compat: java.util.WeakHashMap#putAll
---

# putAll()

```java
public void putAll(java.util.Map<? extends K, ? extends V> map)
```

## 描述

把指定 map 中的所有映射复制到本 map 中。这些映射会替换本 map 中针对参数 map 所含任意键已有的映射。

实现上先看参数 map 的大小：为空时直接返回，不做任何改动；映射数量较大时可能会先把本 map 扩容一次，然后遍历参数 map 的 `entrySet()`，对每个条目调用 `put`。复制构造器 `WeakHashMap(Map)` 内部也是通过 `putAll` 装入映射的。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要存入本 map 的映射。不能为 <code>null</code>；其中的键仍然以弱引用方式存入本 map。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 参数 `map` 为 `null` | `NullPointerException`（实现读取 `map.size()` 时抛出，即使本 map 为空也会抛） |

## 示例

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#putAll-basic -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
Map<String, Integer> other = new WeakHashMap<String, Integer>();
other.put("甲", 9);
other.put("乙", 2);
map.putAll(other);
System.out.println("putAll 后 size: " + map.size() + "，get(甲): " + map.get("甲") + "，get(乙): " + map.get("乙"));
// => putAll 后 size: 2，get(甲): 9，get(乙): 2
map.putAll(Collections.<String, Integer>emptyMap());
System.out.println("合并空 map 后 size: " + map.size());
// => 合并空 map 后 size: 2
try {
    map.putAll(null);
} catch (NullPointerException e) {
    System.out.println("map 为 null 抛: " + e.getClass().getSimpleName());
// => map 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#putAll}}

## 参见

- {{Jref java.util.WeakHashMap#put}}：写入单个映射
- {{Jref java.util.WeakHashMap#WeakHashMap}}：接收 `Map` 的复制构造器
- {{Jref java.util.WeakHashMap#entrySet}}：`putAll` 遍历参数 map 时使用的视图
- [`WeakHashMap`](../index.md)：这个类型的全部成员
