---
title: merge()
compat: java.util.Map#merge
---

# merge()

```java
public V merge(K key, V value, java.util.function.BiFunction<? super V, ? super V, ? extends V> remappingFunction)
```

## 描述

`Map` 的 **`merge`** 把一个非 `null` 的新值并入指定键已有的值：键没有映射（或映射到 `null`）时直接放入新值；已有映射时用重映射函数把旧值和新值合并，结果为 `null` 则删除该键的映射。

它在需要把多个映射值合并到同一个键时很有用。例如把字符串 `msg` 追加到已有值后面：

```java
map.merge(key, msg, String::concat)
```

默认实现先取旧值：旧值为 `null` 时新值就是传入的 `value`，否则调用 `remappingFunction.apply(oldValue, value)`；结果非 `null` 则写入，`null` 则删除映射。如果函数抛出未受检异常，异常会原样重抛，当前映射保持不变。

注意 `value` 不能为 `null`；传入 `null` 会立即抛出 `NullPointerException`，无论键之前是否存在映射。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>结果值要关联的键。</dd>
<dt><code>value</code></dt>
<dd>要与键的现有值合并的非 <code>null</code> 值；键没有现有值或现有值为 <code>null</code> 时，直接作为关联值。</dd>
<dt><code>remappingFunction</code></dt>
<dd>键已有值时用旧值和新值重新计算结果的函数；返回 <code>null</code> 表示删除该键的映射。</dd>
</dl>

## 返回值

返回与指定键关联的新值；如果结果值为 `null`（此时映射会被删除），则返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 map 不支持 `put` 操作（可选） | `UnsupportedOperationException` |
| 键或值的类型不允许存入这个 map（可选） | `ClassCastException` |
| `key` 为 `null` 且这个 map 不支持 `null` 键，或 `value` 为 `null`，或 `remappingFunction` 为 `null` | `NullPointerException` |

## 示例

**计数与合并**

<!-- doctest java/util/Map/MapJob044.java#merge-basic -->
```java
Map<String, Integer> freq = new LinkedHashMap<>();
freq.merge("apple", 1, Integer::sum);
freq.merge("banana", 1, Integer::sum);
freq.merge("apple", 1, Integer::sum);
System.out.println("计数后 -> " + freq);
// => 计数后 -> {apple=2, banana=1}
System.out.println("合并已有键 -> " + freq.merge("apple", 5, Integer::sum));
// => 合并已有键 -> 7
System.out.println("合并后 apple -> " + freq.get("apple"));
// => 合并后 apple -> 7
System.out.println("remappingFunction 返回 null 删除 -> " + freq.merge("banana", 1, (oldV, newV) -> null));
// => remappingFunction 返回 null 删除 -> null
System.out.println("删除后 containsKey(\"banana\") -> " + freq.containsKey("banana"));
// => 删除后 containsKey("banana") -> false
```
<!-- /doctest -->

**空值参数**

<!-- doctest java/util/Map/MapJob044.java#merge-errors -->
```java
Map<String, Integer> mergeErr = new HashMap<>();
try {
    mergeErr.merge("a", null, Integer::sum);
} catch (NullPointerException ex) {
    System.out.println("value 为 null -> " + ex.getClass().getSimpleName());
// => value 为 null -> NullPointerException
}
try {
    mergeErr.merge("a", 1, null);
} catch (NullPointerException ex) {
    System.out.println("remappingFunction 为 null -> " + ex.getClass().getSimpleName());
// => remappingFunction 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#merge}}

## 参见

- {{Jref java.util.Map#compute}} —— 只用旧值计算，不接收新值参数
- {{Jref java.util.Map#put}} —— 直接覆盖而不合并
- {{Jref java.util.Map#putIfAbsent}} —— 仅在缺失时放入
- [`Map`](../index.md) —— 这个接口的全部成员
