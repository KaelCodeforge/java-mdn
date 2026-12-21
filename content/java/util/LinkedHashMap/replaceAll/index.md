---
title: replaceAll()
compat: java.util.LinkedHashMap#replaceAll
---

# replaceAll()

```java
public void replaceAll(java.util.function.BiFunction<? super K, ? super V, ? extends V> function)
```

## 描述

`LinkedHashMap` 的 **`replaceAll`** 用给定函数作用于每个条目，并用函数结果替换该条目的值，直到所有条目处理完毕或函数抛出异常为止；函数抛出的异常会原样传给调用方。

`LinkedHashMap` 按自身的迭代顺序（插入顺序或访问顺序）逐个处理条目，与默认实现「遍历 `entrySet()` 并对每个条目调用 `entry.setValue(function.apply(key, value))`」效果相同。`LinkedHashMap` 允许 `null` 值，因此函数返回 `null` 是合法的，对应条目的值会被设为 `null`。函数不能为 `null`；处理过程中不能对 map 做结构性修改，否则会抛出 `ConcurrentModificationException`。

默认实现等价于对 map 执行：

```java
for (Map.Entry<K, V> entry : map.entrySet())
    entry.setValue(function.apply(entry.getKey(), entry.getValue()));
```

默认实现不保证本方法的同步或原子性属性；任何提供原子性保证的实现都必须重写此方法并说明其并发属性。

## 参数

<dl class="api-list">
<dt><code>function</code></dt>
<dd>要应用到每个条目的函数，接收键和旧值，返回新值；不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `function` 抛出的异常 | 原样传给调用方 |
| 本 map 的条目集迭代器不支持 `set` 操作 | `UnsupportedOperationException` |
| 替换值的类不允许存入本 map | `ClassCastException` |
| 替换值的类型不适合本 map（可选） | `ClassCastException` |
| `function` 为 `null`，或替换值为 `null` 且本 map 不允许 `null` 值 | `NullPointerException` |
| `function` 或替换值为 `null`，且本 map 不允许 `null` 键或值（可选） | `NullPointerException` |
| 替换值的某个属性不允许存入本 map（可选） | `IllegalArgumentException` |
| 处理过程中发现条目被移除（结构性修改） | `ConcurrentModificationException` |

## 示例

**批量替换与返回 null、null 函数**

<!-- doctest java/util/LinkedHashMap/LinkedHashMapJob069.java#replaceAll-basic -->
```java
{
    LinkedHashMap<String, Integer> map = new LinkedHashMap<String, Integer>();
    map.put("b", 2);
    map.put("a", 1);
    map.put("c", 3);
    map.replaceAll((k, v) -> v * 10);
    System.out.println("所有值乘 10 -> " + map);
// => 所有值乘 10 -> {b=20, a=10, c=30}
    map.replaceAll((k, v) -> null);
    System.out.println("函数返回 null -> " + map);
// => 函数返回 null -> {b=null, a=null, c=null}
    try {
        map.replaceAll(null);
    } catch (NullPointerException ex) {
        System.out.println("null function -> " + ex.getClass().getSimpleName());
// => null function -> NullPointerException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.LinkedHashMap#replaceAll}}

## 参见

- {{Jref java.util.LinkedHashMap#forEach}}：按顺序遍历每个条目
- {{Jref java.util.LinkedHashMap#entrySet}}：逐条修改值
- {{Jref java.util.LinkedHashMap#get}}：按键取值
- [`LinkedHashMap`](../index.md)：这个类型的全部成员
