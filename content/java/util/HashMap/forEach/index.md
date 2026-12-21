---
title: forEach()
compat: java.util.HashMap#forEach
---

# forEach()

```java
public void forEach(java.util.function.BiConsumer<? super K, ? super V> action)
```

## 描述

`HashMap` 的 **`forEach`** 对 map 中的每个条目执行给定的操作，直到所有条目都被处理或者操作抛出异常。

传给 `action` 的两个参数依次是条目的键和值。除非实现另有说明，操作按条目集迭代的顺序执行（若指定了迭代顺序）。`action` 抛出的异常会原样传给调用者；如果 `action` 在执行过程中结构性地修改了 map（增删映射），本轮遍历结束后会抛出 `ConcurrentModificationException`。`HashMap` 不保证遍历顺序。`Map.forEach` 的默认实现等价于对 `entrySet()` 做增强 `for` 循环并依次调用 `action.accept(entry.getKey(), entry.getValue())`，但写法更紧凑；默认实现不保证此方法的同步或原子性，任何提供原子性保证的实现都必须重写本方法并说明其并发属性。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对每个条目执行的操作，接收键和值两个参数；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |
| `action` 抛出的异常 | 原样传给调用者 |
| 遍历过程中 map 被结构性修改 | `ConcurrentModificationException` |

## 示例

**用 lambda 遍历条目**

<!-- doctest java/util/HashMap/HashMapJob047.java#forEach-basic -->
```java
HashMap<String, Integer> fe = new HashMap<String, Integer>();
fe.put("a", 1);
fe.put("b", 2);
fe.put("c", 3);
Map<String, Integer> collected = new TreeMap<String, Integer>();
fe.forEach((k, v) -> collected.put(k, v * 10));
System.out.println("forEach 收集并放大 10 倍 -> " + collected);
// => forEach 收集并放大 10 倍 -> {a=10, b=20, c=30}
final int[] sum = {0};
fe.forEach((k, v) -> sum[0] += v);
System.out.println("forEach 求和 -> " + sum[0]);
// => forEach 求和 -> 6
try {
    fe.forEach(null);
} catch (NullPointerException ex) {
    System.out.println("action 为 null -> " + ex.getClass().getSimpleName());
// => action 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#forEach}}

## 参见

- {{Jref java.util.HashMap#entrySet}} —— 用增强 `for` 循环遍历条目
- {{Jref java.util.HashMap#replaceAll}} —— 遍历并替换每个条目的值
- {{Jref java.util.HashMap#keySet}} —— 只遍历键
- {{Jref java.util.Map#forEach}} —— `Map` 接口上的通用约定
- [`HashMap`](../index.md) —— 这个类型的全部成员
