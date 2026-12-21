---
title: remove()
compat: java.util.Map#remove
---

# remove()

```java
public abstract V remove(Object key)
public boolean remove(Object key, Object value)
```

## 描述

`Map` 的 **`remove`** 有两个重载：单参数版本按键移除映射并返回旧值；两参数版本只在键当前恰好映射到指定值时才移除该条目。

- `remove(Object key)`：如果 map 中存在从键 `k` 到值 `v` 的映射且满足 `(key==null ? k==null : key.equals(k))`，则移除该映射；调用返回后，map 将不再包含该键的映射。
- `remove(Object key, Object value)`：只在条目当前映射到指定值时移除它：默认实现等价于 `containsKey(key) && Objects.equals(get(key), value)` 成立时调用 `remove(key)`，否则什么也不做。它常用于并发或检查后更新的场景。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要从 map 中移除其映射的键；两参数版本中还要与指定值匹配。</dd>
<dt><code>value</code></dt>
<dd>两参数版本中期望与该键当前关联的值；只有当前值与之相等才会移除。</dd>
</dl>

## 返回值

- `remove(Object key)`：返回该键之前关联的值，没有映射时返回 `null`（如果允许 `null` 值，则 `null` 也可能表示之前映射到 `null`）。
- `remove(Object key, Object value)`：条目被移除时返回 `true`；键不存在或当前值不匹配时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 map 不支持 `remove` 操作（可选） | `UnsupportedOperationException` |
| 键或值的类型不适合这个 map（可选） | `ClassCastException` |
| 键或值为 `null`，且这个 map 不允许 `null` 键或值（可选） | `NullPointerException` |

## 示例

**两种删除方式**

<!-- doctest java/util/Map/MapJob044.java#remove-basic -->
```java
Map<String, Integer> rm = new LinkedHashMap<>();
rm.put("a", 1);
rm.put("b", 2);
rm.put("c", 3);
System.out.println("remove(Object) 删 a -> " + rm.remove("a"));
// => remove(Object) 删 a -> 1
System.out.println("remove 不存在的键 -> " + rm.remove("z"));
// => remove 不存在的键 -> null
System.out.println("remove(key, value) 值不匹配 -> " + rm.remove("b", 99));
// => remove(key, value) 值不匹配 -> false
System.out.println("remove(key, value) 值匹配 -> " + rm.remove("b", 2));
// => remove(key, value) 值匹配 -> true
System.out.println("剩余 -> " + rm);
// => 剩余 -> {c=3}
```
<!-- /doctest -->

**只读 map**

<!-- doctest java/util/Map/MapJob044.java#remove-errors -->
```java
Map<String, Integer> fixedRm = Collections.unmodifiableMap(Collections.singletonMap("a", 1));
try {
    fixedRm.remove("a");
} catch (UnsupportedOperationException ex) {
    System.out.println("只读 map remove(key) -> " + ex.getClass().getSimpleName());
// => 只读 map remove(key) -> UnsupportedOperationException
}
try {
    fixedRm.remove("a", 1);
} catch (UnsupportedOperationException ex) {
    System.out.println("只读 map remove(key, value) -> " + ex.getClass().getSimpleName());
// => 只读 map remove(key, value) -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#remove-Object, java.util.Map#remove-Object-Object}}

## 参见

- {{Jref java.util.Map#clear}} —— 清空所有映射
- {{Jref java.util.Map#replace}} —— 用新值替换已有映射
- {{Jref java.util.Map#compute}} —— 按计算结果更新或删除映射
- [`Map`](../index.md) —— 这个接口的全部成员
