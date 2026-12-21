---
title: replaceAll()
compat: java.util.Map#replaceAll
---

# replaceAll()

```java
public void replaceAll(java.util.function.BiFunction<? super K, ? super V, ? extends V> function)
```

## 描述

`Map` 的 **`replaceAll`** 用给定函数对每个条目的计算结果替换该条目的值，直到所有条目都被处理，或者函数抛出异常为止。

函数抛出的异常会转交给调用者。默认实现等价于遍历 `entrySet()`，对每个条目执行 `entry.setValue(function.apply(entry.getKey(), entry.getValue()))`；如果遍历过程中发现条目已被移除，会抛出 `ConcurrentModificationException`。

默认实现不保证同步或原子性；需要原子性保证的实现类应当重写该方法并说明其并发语义。如果函数的某次调用抛出异常、或返回的值不允许存入 map，已经处理过的条目会保留这些修改。

## 参数

<dl class="api-list">
<dt><code>function</code></dt>
<dd>要应用到每个条目的函数，接收键和当前值，返回新的值。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| map 的条目集合迭代器不支持 `setValue` 操作 | `UnsupportedOperationException` |
| 替换值的类型阻止它被存入这个 map（部分情况可选） | `ClassCastException` |
| `function` 为 `null`；或替换值为 `null` 且这个 map 不允许 `null` 值（部分情况可选） | `NullPointerException` |
| 替换值的某些属性阻止它被存入这个 map（可选） | `IllegalArgumentException` |
| 迭代过程中发现某个条目被移除 | `ConcurrentModificationException` |

## 示例

**批量转换值**

<!-- doctest java/util/Map/MapJob044.java#replaceAll-basic -->
```java
Map<String, Integer> ra = new LinkedHashMap<>();
ra.put("a", 1);
ra.put("b", 2);
ra.replaceAll((k, v) -> v * 10);
System.out.println("replaceAll 乘 10 后 -> " + ra);
// => replaceAll 乘 10 后 -> {a=10, b=20}
ra.replaceAll((k, v) -> k.equals("a") ? v + 1 : v);
System.out.println("只改 a 后 -> " + ra);
// => 只改 a 后 -> {a=11, b=20}
```
<!-- /doctest -->

**空函数与只读 map**

<!-- doctest java/util/Map/MapJob044.java#replaceAll-errors -->
```java
Map<String, Integer> raErr = new LinkedHashMap<>();
raErr.put("a", 1);
try {
    raErr.replaceAll(null);
} catch (NullPointerException ex) {
    System.out.println("function 为 null -> " + ex.getClass().getSimpleName());
// => function 为 null -> NullPointerException
}
Map<String, Integer> fixedRA = Collections.unmodifiableMap(new LinkedHashMap<>(raErr));
try {
    fixedRA.replaceAll((k, v) -> v + 1);
} catch (UnsupportedOperationException ex) {
    System.out.println("只读 map replaceAll -> " + ex.getClass().getSimpleName());
// => 只读 map replaceAll -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#replaceAll}}

## 参见

- {{Jref java.util.Map#forEach}} —— 只读取键值对，不修改
- {{Jref java.util.Map#compute}} —— 按单个键计算新值
- {{Jref java.util.Map#replace}} —— 替换单个条目的值
- [`Map`](../index.md) —— 这个接口的全部成员
