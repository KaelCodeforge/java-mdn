---
title: put()
compat: java.util.Map#put
---

# put()

```java
public abstract V put(K key, V value)
```

## 描述

`Map` 的 **`put`** 把指定的值与指定的键关联（可选操作）；如果 map 之前已包含该键的映射，旧值会被新值替换。

说一个 map `m` 包含键 `k` 的映射，当且仅当 `m.containsKey(k)` 返回 `true`。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与指定值关联的键。</dd>
<dt><code>value</code></dt>
<dd>要与指定键关联的值。</dd>
</dl>

## 返回值

返回该键**之前**关联的值；如果之前没有该键的映射，则返回 `null`。如果实现允许 `null` 值，返回 `null` 也可能表示之前该键显式映射到了 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 map 不支持 `put` 操作 | `UnsupportedOperationException` |
| 键或值的类型阻止它被存入这个 map | `ClassCastException` |
| 键或值为 `null`，且这个 map 不允许 `null` 键或值 | `NullPointerException` |
| 键或值的某些属性阻止它被存入这个 map | `IllegalArgumentException` |

## 示例

**覆盖与返回旧值**

<!-- doctest java/util/Map/MapJob044.java#put-basic -->
```java
Map<String, Integer> putMap = new HashMap<>();
System.out.println("首次 put -> " + putMap.put("a", 1));
// => 首次 put -> null
System.out.println("再次 put -> " + putMap.put("a", 2));
// => 再次 put -> 1
System.out.println("put 新键 -> " + putMap.put("b", 3));
// => put 新键 -> null
System.out.println("当前内容 -> " + new TreeMap<>(putMap));
// => 当前内容 -> {a=2, b=3}
```
<!-- /doctest -->

**只读 map 与 null 键**

<!-- doctest java/util/Map/MapJob044.java#put-errors -->
```java
Map<String, Integer> fixedPut = Collections.unmodifiableMap(new HashMap<String, Integer>());
try {
    fixedPut.put("a", 1);
} catch (UnsupportedOperationException ex) {
    System.out.println("只读 map put -> " + ex.getClass().getSimpleName());
// => 只读 map put -> UnsupportedOperationException
}
Map<String, Integer> putTree = new TreeMap<>();
try {
    putTree.put(null, 1);
} catch (NullPointerException ex) {
    System.out.println("自然顺序 TreeMap 的 null 键 -> " + ex.getClass().getSimpleName());
// => 自然顺序 TreeMap 的 null 键 -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#put}}

## 参见

- {{Jref java.util.Map#putIfAbsent}} —— 只有键缺失时才放入
- {{Jref java.util.Map#get}} —— 取出键对应的值
- {{Jref java.util.Map#remove}} —— 移除映射
- [`Map`](../index.md) —— 这个接口的全部成员
