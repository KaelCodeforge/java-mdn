---
title: replaceAll()
compat: java.util.Hashtable#replaceAll
---

# replaceAll()

```java
public void replaceAll(java.util.function.BiFunction<? super K, ? super V, ? extends V> function)
```

## 描述

`Hashtable` 的 **`replaceAll`** 用给定函数逐个计算每个条目的新值并写回表中，是同步方法，一次调用改完整张表。

对每个条目调用 `function.apply(key, value)`，把返回的非 `null` 结果替换原值。函数返回 `null` 时立即抛 `NullPointerException`，因为 `Hashtable` 不允许 `null` 值；若函数在遍历中改动了表结构，会抛 `ConcurrentModificationException`。该实现重写了 `Map` 的默认方法，加了 `synchronized`。

## 参数

<dl class="api-list">
<dt><code>function</code></dt>
<dd>接收键和旧值、返回新值的函数。不能为 <code>null</code>，返回值也不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `function` 为 `null` | `NullPointerException` |
| `function` 对某个条目返回 `null` | `NullPointerException` |
| 遍历过程中表被结构化修改 | `ConcurrentModificationException` |

## 示例

**批量把每个值乘十**

<!-- doctest java/util/Hashtable/HashtableJob037.java#replaceAll-basic -->
```java
Hashtable<String, Integer> all = new Hashtable<>();
all.put("a", 1);
all.put("b", 2);
all.replaceAll((k, v) -> v * 10);
System.out.println("a 变为：" + all.get("a") + "，b 变为：" + all.get("b"));
// => a 变为：10，b 变为：20
try {
    all.replaceAll((k, v) -> null);
} catch (NullPointerException e) {
    System.out.println("函数返回 null 抛：" + e.getClass().getSimpleName());
// => 函数返回 null 抛：NullPointerException
}
try {
    all.replaceAll(null);
} catch (NullPointerException e) {
    System.out.println("函数为 null 抛：" + e.getClass().getSimpleName());
// => 函数为 null 抛：NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#replaceAll}}

## 参见

- {{Jref java.util.Hashtable#replace}} —— 替换单个键的值
- {{Jref java.util.Hashtable#forEach}} —— 只遍历不修改
- [`Hashtable`](../index.md) —— 这个类型的全部成员
