---
title: replaceAll()
compat: java.util.TreeMap#replaceAll
---

# replaceAll()

```java
public void replaceAll(java.util.function.BiFunction<? super K, ? super V, ? extends V> function)
```

## 描述

`TreeMap` 的 **`replaceAll(BiFunction<? super K, ? super V, ? extends V> function)`** 对每个条目调用给定函数，并用函数的返回值替换该条目的值，直到全部条目处理完或函数抛出异常；函数抛出的异常会原样传给调用者。

## 参数

<dl class="api-list">
<dt><code>function</code></dt>
<dd>作用于每个条目的函数，接收键和当前值，返回要写入的新值；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `function` 为 `null` | `NullPointerException` |
| 函数返回的值类型不能存入 map | `ClassCastException` |
| 函数内部抛出的异常 | 原样转发给调用者 |
| 迭代过程中有条目被移除（结构性修改） | `ConcurrentModificationException` |

处理是就地逐条进行的：如果在中间的某个键上函数抛出异常，前面已经处理过的条目**保持已更新的值**，后面的条目尚未处理。

## 示例

统一改写每个值：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#replaceAll-basic -->
```java
TreeMap<String, Integer> replaceAllMap = new TreeMap<String, Integer>();
replaceAllMap.put("b", 2);
replaceAllMap.put("a", 1);
replaceAllMap.replaceAll((key, value) -> value * 10 + key.length());
System.out.println("每个值变成 value * 10 + key.length() -> " + replaceAllMap);
// => 每个值变成 value * 10 + key.length() -> {a=11, b=21}
```
<!-- /doctest -->

`null` 函数与函数异常转发：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#replaceAll-exception -->
```java
TreeMap<String, Integer> replaceAllExMap = new TreeMap<String, Integer>();
replaceAllExMap.put("a", 1);
try {
    replaceAllExMap.replaceAll(null);
} catch (NullPointerException ex) {
    System.out.println("function 为 null -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => function 为 null -> java.lang.NullPointerException - null
}
try {
    replaceAllExMap.replaceAll((key, value) -> {
        throw new IllegalStateException("boom at " + key);
    });
} catch (IllegalStateException ex) {
    System.out.println("函数抛出的异常原样传出 -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 函数抛出的异常原样传出 -> java.lang.IllegalStateException - boom at a
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#replaceAll}}

## 参见

- {{Jref java.util.TreeMap#replace}}：按单个键替换值
- {{Jref java.util.TreeMap#forEach}}：只遍历不修改的对应操作
- {{Jref java.util.TreeMap#values}}：查看替换后的全部值
- [`TreeMap`](../index.md)：这个类型的全部成员
