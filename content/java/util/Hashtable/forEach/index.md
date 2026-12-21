---
title: forEach()
compat: java.util.Hashtable#forEach
---

# forEach()

```java
public void forEach(java.util.function.BiConsumer<? super K, ? super V> action)
```

## 描述

`Hashtable` 的 **`forEach(BiConsumer action)`** 方法对映射中的每个条目执行指定操作，直到所有条目都被处理或操作抛出异常为止。除非实现另有说明，操作按条目集的迭代顺序执行（若定义了迭代顺序）；操作抛出的异常会传给调用者。

默认实现说明（`@implSpec`）：对当前 `map`，默认实现等价于：

```java
for (Map.Entry<K, V> entry : map.entrySet())
    action.accept(entry.getKey(), entry.getValue());
```

默认实现不对本方法的同步或原子性作任何保证；任何提供原子性保证的实现都必须重写此方法，并说明其并发特性。

此方法在 `Hashtable` 中是同步方法。遍历过程中若表被结构性修改（例如有条目在迭代期间被删除），会抛 `ConcurrentModificationException`。`action` 为 `null` 时立即抛 `NullPointerException`，即使表为空也一样。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对每个条目执行的操作，接收键和值两个参数，不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |
| 遍历期间发现条目被移除 | `ConcurrentModificationException` |

## 示例

**遍历累加与收集**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#forEach-basic -->
```java
Hashtable<String, Integer> table18 = new Hashtable<String, Integer>();
table18.put("a", 1);
table18.put("b", 2);
table18.put("c", 3);
final int[] total = {0};
table18.forEach((k, v) -> total[0] += v);
System.out.println("forEach 求和 -> " + total[0]);
// => forEach 求和 -> 6
final List<String> seen = new ArrayList<String>();
table18.forEach((k, v) -> seen.add(k + "=" + v));
Collections.sort(seen);
System.out.println("forEach 排序后的遍历结果 -> " + seen);
// => forEach 排序后的遍历结果 -> [a=1, b=2, c=3]
try {
    table18.forEach(null);
} catch (NullPointerException ex) {
    System.out.println("action 为 null -> " + ex.getClass().getName());
// => action 为 null -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#forEach}}

## 参见

- {{Jref java.util.Hashtable#entrySet}} —— 可显式遍历的映射视图
- {{Jref java.util.Hashtable#keySet}} —— 键的集合视图
- {{Jref java.util.Hashtable#get}} —— 按单个键读取值
- [`Hashtable`](../index.md) —— 这个类型的全部成员
