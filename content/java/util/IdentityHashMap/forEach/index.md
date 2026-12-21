---
title: forEach()
compat: java.util.IdentityHashMap#forEach
---

# forEach()

```java
public void forEach(java.util.function.BiConsumer<? super K, ? super V> action)
```

## 描述

对 map 中的每个条目执行给定的操作，直到所有条目都被处理或操作抛出异常为止。除非实现类另有规定，操作按条目集（`entrySet()`）的迭代顺序执行（如果指定了迭代顺序）。操作抛出的异常会原样传给调用方。

默认实现等价于对 map 执行：

```java
for (Map.Entry<K, V> entry : map.entrySet())
    action.accept(entry.getKey(), entry.getValue());
```

默认实现不保证本方法的同步或原子性属性；任何提供原子性保证的实现都必须重写此方法并说明其并发属性。`IdentityHashMap` 覆写了这个默认方法，直接遍历内部表；如果在遍历期间 map 被结构修改或发现条目被移除，会抛出 `ConcurrentModificationException`。条目的处理顺序没有保证。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>对每个条目执行的操作，接收当前条目的键和值。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 指定的 `action` 为 `null` | `NullPointerException` |
| 遍历过程中发现 map 被结构修改 | `ConcurrentModificationException` |

## 示例

<!-- doctest java/util/IdentityHashMap/IdentityHashMapJob058.java#for-each -->
```java
String f1 = new String("a");
String f2 = new String("b");
IdentityHashMap<String, Integer> fm = new IdentityHashMap<String, Integer>();
fm.put(f1, 1);
fm.put(f2, 2);
Map<String, Integer> seen = new TreeMap<String, Integer>();
fm.forEach((k, val) -> seen.put(k, val));
System.out.println("forEach 收集结果: " + seen);
// => forEach 收集结果: {a=1, b=2}
try {
    fm.forEach(null);
} catch (NullPointerException e) {
    System.out.println("action 为 null 抛: " + e.getClass().getSimpleName());
// => action 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.IdentityHashMap#forEach}}

## 参见

- {{Jref java.util.IdentityHashMap#entrySet}}：显式迭代条目集合
- {{Jref java.util.IdentityHashMap#replaceAll}}：按函数批量替换每个条目的值
- [`IdentityHashMap`](../index.md)：这个类的全部成员
