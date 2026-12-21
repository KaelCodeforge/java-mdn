---
title: putAll()
compat: java.util.Map#putAll
---

# putAll()

```java
public abstract void putAll(java.util.Map<? extends K, ? extends V> map)
```

## 描述

`Map` 的 **`putAll`** 把指定 map 中的全部映射复制到当前 map 中（可选操作）。

这次调用的效果等价于：对指定 map 中每个从键 `k` 到值 `v` 的映射，在当前 map 上调用一次 `put(k, v)`。因此已有的同名键会被覆盖。如果在操作进行期间修改了指定的 map，该操作的行为未定义。

## 参数

<dl class="api-list">
<dt><code>map</code></dt>
<dd>要复制到当前 map 中的映射集合。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 map 不支持 `putAll` 操作 | `UnsupportedOperationException` |
| 指定 map 中某个键或值的类型阻止它被存入这个 map | `ClassCastException` |
| 指定的 map 为 `null`；或当前 map 不允许 `null` 键或值，而指定 map 中含有 `null` 键或值 | `NullPointerException` |
| 指定 map 中某个键或值的属性阻止它被存入这个 map | `IllegalArgumentException` |

## 示例

**批量复制与覆盖**

<!-- doctest java/util/Map/MapJob044.java#putAll-basic -->
```java
Map<String, Integer> target = new LinkedHashMap<>();
target.put("a", 1);
Map<String, Integer> source = new LinkedHashMap<>();
source.put("a", 10);
source.put("b", 2);
target.putAll(source);
System.out.println("putAll 后 -> " + new TreeMap<>(target));
// => putAll 后 -> {a=10, b=2}
```
<!-- /doctest -->

**只读 map 与空源**

<!-- doctest java/util/Map/MapJob044.java#putAll-errors -->
```java
Map<String, Integer> fixedPutAll = Collections.unmodifiableMap(new HashMap<String, Integer>());
try {
    fixedPutAll.putAll(Collections.singletonMap("a", 1));
} catch (UnsupportedOperationException ex) {
    System.out.println("只读 map putAll -> " + ex.getClass().getSimpleName());
// => 只读 map putAll -> UnsupportedOperationException
}
Map<String, Integer> paErr = new HashMap<>();
try {
    paErr.putAll(null);
} catch (NullPointerException ex) {
    System.out.println("源 map 为 null -> " + ex.getClass().getSimpleName());
// => 源 map 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#putAll}}

## 参见

- {{Jref java.util.Map#put}} —— 写入单个键值对
- {{Jref java.util.Map#entrySet}} —— 取得全部键值对
- [`Map`](../index.md) —— 这个接口的全部成员
