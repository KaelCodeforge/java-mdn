---
title: forEach()
compat: java.util.Map#forEach
---

# forEach()

```java
public void forEach(java.util.function.BiConsumer<? super K, ? super V> action)
```

## 描述

`Map` 的 **`forEach`** 对 map 中的每个条目执行给定的操作，直到所有条目都被处理，或者操作抛出异常为止。

除非实现类另有说明，操作按条目集合的迭代顺序执行（如果该 map 规定了迭代顺序）；操作抛出的异常会转交给调用者。默认实现等价于遍历 `entrySet()` 并对每个条目调用 `action.accept(entry.getKey(), entry.getValue())`。

默认实现不保证同步或原子性；需要原子性保证的实现类应当重写该方法并说明其并发语义。遍历过程中若发现条目已被移除，会抛出 `ConcurrentModificationException`；修改 map 的正确做法通常是改用迭代器或先收集要修改的内容。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>要对每个条目执行的操作，接收键和值两个参数。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |
| 迭代过程中发现某个条目被移除 | `ConcurrentModificationException` |

## 示例

**用 lambda 消费键值对**

<!-- doctest java/util/Map/MapJob044.java#forEach-basic -->
```java
Map<String, Integer> forEachMap = new LinkedHashMap<>();
forEachMap.put("x", 1);
forEachMap.put("y", 2);
forEachMap.put("z", 3);
StringBuilder visited = new StringBuilder();
forEachMap.forEach((k, v) -> {
    if (visited.length() > 0) {
        visited.append(", ");
    }
    visited.append(k).append("=").append(v * 10);
});
System.out.println("forEach 后拼接 -> " + visited);
// => forEach 后拼接 -> x=10, y=20, z=30
final int[] sum = {0};
forEachMap.forEach((k, v) -> sum[0] += v);
System.out.println("累加值 -> " + sum[0]);
// => 累加值 -> 6
```
<!-- /doctest -->

**空操作与遍历中修改**

<!-- doctest java/util/Map/MapJob044.java#forEach-errors -->
```java
Map<String, Integer> feErr = new HashMap<>();
feErr.put("a", 1);
try {
    feErr.forEach(null);
} catch (NullPointerException ex) {
    System.out.println("action 为 null -> " + ex.getClass().getSimpleName());
// => action 为 null -> NullPointerException
}
Map<String, Integer> modMap = new LinkedHashMap<>();
modMap.put("a", 1);
modMap.put("b", 2);
modMap.put("c", 3);
try {
    modMap.forEach((k, v) -> {
        if (k.equals("a")) {
            modMap.remove("b");
        }
    });
} catch (ConcurrentModificationException ex) {
    System.out.println("遍历中删除条目 -> " + ex.getClass().getSimpleName());
// => 遍历中删除条目 -> ConcurrentModificationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#forEach}}

## 参见

- {{Jref java.util.Map#entrySet}} —— 需要同时访问键值时也可以直接遍历它
- {{Jref java.util.Map#replaceAll}} —— 用函数批量替换每个值
- [`Map`](../index.md) —— 这个接口的全部成员
