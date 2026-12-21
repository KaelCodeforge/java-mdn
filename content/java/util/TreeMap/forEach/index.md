---
title: forEach()
compat: java.util.TreeMap#forEach
---

# forEach()

```java
public void forEach(java.util.function.BiConsumer<? super K, ? super V> action)
```

## 描述

`TreeMap` 的 **`forEach`** 对映射中的每个条目执行给定操作，直到所有条目都处理完或操作抛出异常为止；除非实现另有说明，操作按条目集的迭代顺序执行，`TreeMap` 的条目集迭代顺序也就是**按键升序**。操作抛出的异常会传给调用方。

`Map.forEach` 的默认实现等价于对 `entrySet()` 做增强 `for` 循环并依次调用 `action.accept(entry.getKey(), entry.getValue())`；默认实现不保证此方法的同步或原子性，任何提供原子性保证的实现都必须重写本方法并说明其并发属性。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>对每个条目执行的操作，接收键和值两个参数；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |
| 遍历过程中发现条目被移除（结构性修改） | `ConcurrentModificationException` |

## 示例

**按升序回调每个条目**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#forEach-basic -->
```java
TreeMap<Integer, String> eachMap = new TreeMap<>();
eachMap.put(3, "three");
eachMap.put(1, "one");
eachMap.put(2, "two");
final StringBuilder order = new StringBuilder();
eachMap.forEach((k, v) -> order.append(k).append('=').append(v).append(' '));
System.out.println("回调顺序 -> " + order.toString().trim());
// => 回调顺序 -> 1=one 2=two 3=three
final int[] sum = {0};
eachMap.forEach((k, v) -> sum[0] += k);
System.out.println("键求和 -> " + sum[0]);
// => 键求和 -> 6
```
<!-- /doctest -->

**null 操作与遍历中修改映射**

<!-- doctest java/util/TreeMap/TreeMapJob028.java#forEach-errors -->
```java
TreeMap<Integer, String> eachNull = new TreeMap<>();
eachNull.put(1, "one");
try {
    eachNull.forEach(null);
} catch (NullPointerException e) {
    System.out.println("action 为 null -> " + e.getClass().getSimpleName());
// => action 为 null -> NullPointerException
}
TreeMap<Integer, String> eachMutable = new TreeMap<>();
eachMutable.put(1, "one");
eachMutable.put(2, "two");
eachMutable.put(3, "three");
try {
    eachMutable.forEach((k, v) -> {
        if (k == 2) {
            eachMutable.remove(k);
        }
    });
} catch (ConcurrentModificationException e) {
    System.out.println("遍历中结构性修改 -> " + e.getClass().getSimpleName());
// => 遍历中结构性修改 -> ConcurrentModificationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#forEach}}

## 参见

- {{Jref java.util.TreeMap#entrySet}} —— 以集合视图遍历条目
- {{Jref java.util.TreeMap#replaceAll}} —— 用函数替换每个条目的值
- [`TreeMap`](../index.md) —— 这个类型的全部成员
