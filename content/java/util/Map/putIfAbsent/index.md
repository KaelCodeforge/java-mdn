---
title: putIfAbsent()
compat: java.util.Map#putIfAbsent
---

# putIfAbsent()

```java
public V putIfAbsent(K key, V value)
```

## 描述

`Map` 的 **`putIfAbsent`** 在指定键还没有关联值（或映射到 `null`）时把它与给定值关联并返回 `null`，否则返回当前值。

默认实现等价于：

```java
V v = map.get(key);
if (v == null)
    v = map.put(key, value);
return v;
```

默认实现不保证同步或原子性；需要原子性保证的实现类应当重写该方法并说明其并发语义。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要与指定值关联的键。</dd>
<dt><code>value</code></dt>
<dd>要与指定键关联的值。</dd>
</dl>

## 返回值

返回该键之前关联的值；如果之前没有该键的映射，则返回 `null`。如果实现允许 `null` 值，返回 `null` 也可能表示之前该键映射到了 `null`。键已存在且值非 `null` 时不会修改映射，返回该现有值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 map 不支持 `put` 操作（可选） | `UnsupportedOperationException` |
| 键或值的类型不适合这个 map（可选） | `ClassCastException` |
| 键或值为 `null`，且这个 map 不允许 `null` 键或值（可选） | `NullPointerException` |
| 键或值的某些属性阻止它被存入这个 map（可选） | `IllegalArgumentException` |

## 示例

**缺失时写入，已有值时保留**

<!-- doctest java/util/Map/MapJob044.java#putIfAbsent-basic -->
```java
Map<String, Integer> pia = new LinkedHashMap<>();
System.out.println("键缺失时 putIfAbsent -> " + pia.putIfAbsent("a", 1));
// => 键缺失时 putIfAbsent -> null
System.out.println("键已存在 putIfAbsent -> " + pia.putIfAbsent("a", 2));
// => 键已存在 putIfAbsent -> 1
System.out.println("值保持 -> " + pia.get("a"));
// => 值保持 -> 1
pia.put("nullable", null);
System.out.println("值映射到 null 时 putIfAbsent -> " + pia.putIfAbsent("nullable", 7));
// => 值映射到 null 时 putIfAbsent -> null
System.out.println("nullable 现在 -> " + pia.get("nullable"));
// => nullable 现在 -> 7
```
<!-- /doctest -->

**只读 map 与 null 键**

<!-- doctest java/util/Map/MapJob044.java#putIfAbsent-errors -->
```java
Map<String, Integer> fixedPia = Collections.unmodifiableMap(new HashMap<String, Integer>());
try {
    fixedPia.putIfAbsent("a", 1);
} catch (UnsupportedOperationException ex) {
    System.out.println("只读 map putIfAbsent -> " + ex.getClass().getSimpleName());
// => 只读 map putIfAbsent -> UnsupportedOperationException
}
Map<String, Integer> piaTree = new TreeMap<>();
try {
    piaTree.putIfAbsent(null, 1);
} catch (NullPointerException ex) {
    System.out.println("自然顺序 TreeMap 的 null 键 -> " + ex.getClass().getSimpleName());
// => 自然顺序 TreeMap 的 null 键 -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#putIfAbsent}}

## 参见

- {{Jref java.util.Map#computeIfAbsent}} —— 缺失时按函数计算值
- {{Jref java.util.Map#put}} —— 无条件覆盖
- {{Jref java.util.Map#replace}} —— 仅在已有映射时替换
- [`Map`](../index.md) —— 这个接口的全部成员
