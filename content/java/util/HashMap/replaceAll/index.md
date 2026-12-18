---
title: replaceAll()
compat: java.util.HashMap#replaceAll
---

# replaceAll()

```java
public void replaceAll(java.util.function.BiFunction<? super K, ? super V, ? extends V> function)
```

## 描述

`HashMap` 的 **`replaceAll`** 用给定函数对每个条目的计算结果替换该条目的值，直到所有条目都被处理或者函数抛出异常。

函数接收条目的键和当前值，返回要写入的新值。函数抛出的异常会原样传给调用者；如果函数在执行过程中结构性地修改了 map，本轮遍历结束后会抛出 `ConcurrentModificationException`。`HashMap` 允许 `null` 值，所以函数返回 `null` 时该键的值会被设为 `null`，而不是删除映射。等价写法是对 `entrySet()` 中的每个条目调用 `entry.setValue(function.apply(entry.getKey(), entry.getValue()))`。

## 参数

<dl class="api-list">
<dt><code>function</code></dt>
<dd>要应用到每个条目的函数，接收键和当前值并返回替换后的新值；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `function` 为 `null` | `NullPointerException` |
| `function` 抛出的异常 | 原样传给调用者 |
| 遍历过程中 map 被结构性修改 | `ConcurrentModificationException` |

## 示例

**批量转换值与返回 null**

<!-- doctest java/util/HashMap/HashMapJob047.java#replaceAll-basic -->
```java
HashMap<String, Integer> ra = new HashMap<String, Integer>();
ra.put("a", 1);
ra.put("b", 2);
ra.put("c", 3);
ra.replaceAll((k, v) -> v * 10);
System.out.println("所有值乘 10 -> " + new TreeMap<String, Integer>(ra));
// => 所有值乘 10 -> {a=10, b=20, c=30}
ra.replaceAll((k, v) -> "b".equals(k) ? null : v + 1);
System.out.println("返回 null 时该键的值变为 null -> " + new TreeMap<String, Integer>(ra));
// => 返回 null 时该键的值变为 null -> {a=11, b=null, c=31}
try {
    ra.replaceAll(null);
} catch (NullPointerException ex) {
    System.out.println("function 为 null -> " + ex.getClass().getSimpleName());
// => function 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashMap#replaceAll}}

## 参见

- {{Jref java.util.HashMap#replace}} —— 替换单个键的值
- {{Jref java.util.HashMap#forEach}} —— 只遍历不修改
- {{Jref java.util.HashMap#entrySet}} —— 通过条目视图逐个修改值
- {{Jref java.util.Map#replaceAll}} —— `Map` 接口上的通用约定
- [`HashMap`](../index.md) —— 这个类型的全部成员
