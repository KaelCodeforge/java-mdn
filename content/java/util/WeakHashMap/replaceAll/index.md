---
title: replaceAll()
compat: java.util.WeakHashMap#replaceAll
---

# replaceAll()

```java
public void replaceAll(java.util.function.BiFunction<? super K, ? super V, ? extends V> function)
```

## 描述

用给定函数作用于每个条目得到的结果替换该条目的值，直到所有条目都处理完或者函数抛出异常。函数抛出的异常会原样传给调用方。

`Map.replaceAll` 的默认实现等价于遍历 `entrySet()`并对每个条目执行 `entry.setValue(function.apply(entry.getKey(), entry.getValue()))`；`WeakHashMap` 重写为直接扫描内部表，跳过键已被回收的失效条目，并在每个条目之后检查结构计数：如果函数在调用期间结构性修改了 map（例如调用 `remove`、`put` 新键），会抛 `ConcurrentModificationException`。`WeakHashMap` 允许 `null` 值，因此函数返回 `null` 是合法的，会把对应条目的值设为 `null`。

## 参数

<dl class="api-list">
<dt><code>function</code></dt>
<dd>要应用到每个条目的函数，接收键和旧值，返回新值。不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `function` 为 `null` | `NullPointerException` |
| 此 map 的条目集迭代器不支持 `set` 操作 | `UnsupportedOperationException` |
| 替换值的类使它无法被存储在此 map 中 | `ClassCastException` |
| 指定的函数为 `null`，或替换值为 `null` 且此 map 不允许 `null` 值 | `NullPointerException` |
| 替换值的类型不适用于此 map | `ClassCastException`（可选） |
| 函数或替换值为 `null`，且此 map 不允许 `null` 键或值 | `NullPointerException`（可选） |
| 替换值的某些属性使它无法被存储在此 map 中 | `IllegalArgumentException`（可选） |
| 迭代期间发现某个条目已被移除 | `ConcurrentModificationException` |
| 函数执行期间 map 被结构性修改（发现条目被移除等） | `ConcurrentModificationException` |
| `function` 自身抛出的异常 | 原样传给调用方 |

## 示例

**批量替换值**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#replaceAll-basic -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
map.put("乙", 2);
map.replaceAll((key, value) -> value * 10);
System.out.println("replaceAll 后 get(甲): " + map.get("甲") + "，get(乙): " + map.get("乙"));
// => replaceAll 后 get(甲): 10，get(乙): 20
map.replaceAll((key, value) -> null);
System.out.println("函数返回 null 后 containsKey(甲): " + map.containsKey("甲") + "，get(甲): " + map.get("甲"));
// => 函数返回 null 后 containsKey(甲): true，get(甲): null
```
<!-- /doctest -->

**`function` 为 `null`**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#replaceAll-null -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
try {
    map.replaceAll(null);
} catch (NullPointerException e) {
    System.out.println("function 为 null 抛: " + e.getClass().getSimpleName());
// => function 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

**函数抛出的异常原样传出**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#replaceAll-exception -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
try {
    map.replaceAll((key, value) -> {
        throw new IllegalStateException("函数出错: " + key);
    });
} catch (IllegalStateException e) {
    System.out.println("function 抛出的异常原样传出: " + e.getMessage());
// => function 抛出的异常原样传出: 函数出错: 甲
}
```
<!-- /doctest -->

**函数里修改 map 结构**

<!-- doctest java/util/WeakHashMap/WeakHashMapBasics.java#replaceAll-cme -->
```java
WeakHashMap<String, Integer> map = new WeakHashMap<String, Integer>();
map.put("甲", 1);
map.put("乙", 2);
try {
    map.replaceAll((key, value) -> {
        map.remove("乙");
        return value + 1;
    });
} catch (ConcurrentModificationException e) {
    System.out.println("函数里结构性修改抛: " + e.getClass().getSimpleName());
// => 函数里结构性修改抛: ConcurrentModificationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.WeakHashMap#replaceAll}}

## 参见

- {{Jref java.util.WeakHashMap#forEach}}：只读遍历每个条目
- {{Jref java.util.WeakHashMap#put}}：写入单个值
- {{Jref java.util.WeakHashMap#entrySet}}：`Map` 默认实现所遍历的视图
- [`WeakHashMap`](../index.md)：这个类型的全部成员
