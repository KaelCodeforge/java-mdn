---
title: forEach()
compat: java.util.WeakHashMap#forEach
---

# forEach()

```java
public void forEach(java.util.function.BiConsumer<? super K, ? super V> action)
```

## 描述

对 map 中的每个条目执行给定的操作，直到所有条目都处理完或者操作抛出异常。除非实现另有说明，操作按条目集迭代的顺序执行；操作抛出的异常会原样传给调用方。

`Map.forEach` 的默认实现等价于用增强 `for` 遍历 `entrySet()` 并对每个条目调用 `action.accept(entry.getKey(), entry.getValue())`，默认实现不保证此方法的同步或原子性，任何提供原子性保证的实现都必须重写本方法并说明其并发属性；`WeakHashMap` 重写为直接扫描内部表，并跳过键已被回收的失效条目。实现会在每个条目处理之后检查表的结构计数，如果在遍历期间 map 被结构性修改（例如在 action 里调用 `remove`、`put` 新增键等），会抛 `ConcurrentModificationException`。`WeakHashMap` 允许 `null` 键和 `null` 值，它们都会正常传给 action。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对每个条目执行的操作，接收键和值两个参数。不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |
| 遍历期间发现条目被移除或 map 被结构性修改 | `ConcurrentModificationException` |
| `action` 自身抛出的异常 | 原样传给调用方 |

## 示例

**遍历所有条目（包括 `null` 值）**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#forEach-basic -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
map.put("乙", 2);
map.put("丙", null);
final List<String> seen = new ArrayList<String>();
map.forEach((key, value) -> seen.add(key + "=" + value));
Collections.sort(seen);
System.out.println("遍历结果（已排序）: " + seen);
// => 遍历结果（已排序）: [丙=null, 乙=2, 甲=1]
```
<!-- /doctest -->

**`action` 为 `null`**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#forEach-null -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
try {
    map.forEach(null);
} catch (NullPointerException e) {
    System.out.println("action 为 null 抛: " + e.getClass().getSimpleName());
// => action 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

**`action` 抛出的异常原样传出**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#forEach-exception -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
try {
    map.forEach((key, value) -> {
        throw new IllegalStateException("动作出错: " + key);
    });
} catch (IllegalStateException e) {
    System.out.println("action 抛出的异常原样传出: " + e.getMessage());
// => action 抛出的异常原样传出: 动作出错: 甲
}
```
<!-- /doctest -->

**遍历中修改 map 结构**

在 `action` 里删除映射会改变结构计数，遍历结束后（紧接着的检查）抛出异常：

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#forEach-cme -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
map.put("乙", 2);
try {
    map.forEach((key, value) -> map.remove("甲"));
} catch (ConcurrentModificationException e) {
    System.out.println("遍历中结构性修改抛: " + e.getClass().getSimpleName());
// => 遍历中结构性修改抛: ConcurrentModificationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#forEach}}

## 参见

- {{Jref java.util.WeakHashMap#replaceAll}}：对每个条目的值做批量替换
- {{Jref java.util.WeakHashMap#entrySet}}：传统的条目视图遍历方式
- [`WeakHashMap`](../index.md)：这个类型的全部成员
