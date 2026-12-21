---
title: forEach()
compat: java.util.LinkedHashMap#forEach
---

# forEach()

```java
public void forEach(java.util.function.BiConsumer<? super K, ? super V> action)
```

## 描述

`LinkedHashMap` 的 **`forEach`** 对 map 中的每个条目执行给定的操作，直到所有条目处理完毕或者操作抛出异常为止。`LinkedHashMap` 按自身的迭代顺序（插入顺序或访问顺序）依次把键和值传给操作。

除非实现类另有规定，操作按条目集的迭代顺序执行（如果指定了迭代顺序）。`Map` 接口的默认实现（`@implSpec`）等价于：

```java
// forEach 的默认实现
for (Map.Entry<K, V> entry : map.entrySet()) {
    action.accept(entry.getKey(), entry.getValue());
}
```

默认实现不保证该方法的同步或原子性属性；任何要提供原子性保证的实现都必须重写此方法并说明其并发属性。`LinkedHashMap` 重写为直接沿双向链表遍历，因此顺序与 map 的迭代顺序严格一致。操作抛出的异常会原样传给调用方。遍历过程中不能对 map 做结构性修改，否则会抛出 `ConcurrentModificationException`；通过条目调用 `setValue` 修改值不属于结构性修改。操作本身也不能为 `null`。

## 参数

<dl class="api-list">
<dt><code>action</code></dt>
<dd>对每个条目要执行的操作，接收键和值两个参数；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `action` 为 `null` | `NullPointerException` |
| 遍历过程中发现条目被移除（结构性修改） | `ConcurrentModificationException` |

## 示例

**按迭代顺序执行操作与 null 检查**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#forEach-order -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
    map.put("b", 2);
    map.put("a", 1);
    map.put("c", 3);
    StringBuilder order = new StringBuilder();
    map.forEach((k, v) -> order.append(k).append('=').append(v).append(' '));
    System.out.println("遍历顺序 -> " + order.toString().trim());
// => 遍历顺序 -> b=2 a=1 c=3
    LinkedHashMap<String, Integer> access = new LinkedHashMap<String, Integer>(16, 0.75f, true);
    access.put("x", 1);
    access.put("y", 2);
    access.get("x");
    StringBuilder accessOrder = new StringBuilder();
    access.forEach((k, v) -> accessOrder.append(k).append(' '));
    System.out.println("访问顺序 map -> " + accessOrder.toString().trim());
// => 访问顺序 map -> y x
    try {
        map.forEach(null);
    } catch (NullPointerException ex) {
        System.out.println("null action -> " + ex.getClass().getSimpleName());
// => null action -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedHashMap#forEach}}

## 参见

- {{Jref java.util.LinkedHashMap#entrySet}}：用 for-each 遍历条目
- {{Jref java.util.LinkedHashMap#replaceAll}}：按函数批量替换值
- {{Jref java.util.LinkedHashMap#keySet}}：只遍历键
- [`LinkedHashMap`](../index.md)：这个类型的全部成员
