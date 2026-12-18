---
title: replace()
compat: java.util.Map#replace
---

# replace()

```java
public V replace(K key, V value)
public boolean replace(K key, V oldValue, V newValue)
```

## 描述

`Map` 的 **`replace`** 有两个重载：两参数版本在键已有映射时替换它的值；三参数版本只在键当前映射到指定旧值时才替换。

- `replace(K key, V value)`：只在指定键当前映射到某个值时才替换该条目。默认实现等价于 `containsKey(key)` 成立时执行 `put(key, value)`。
- `replace(K key, V oldValue, V newValue)`：只在指定键当前映射到 `oldValue` 时才替换为 `newValue`。默认实现等价于检查 `containsKey(key)` 且 `Objects.equals(get(key), oldValue)`，成立则 `put(key, newValue)`，否则什么也不做。对于不支持 `null` 值的 map，当 `oldValue` 为 `null` 且 `newValue` 不为 `null` 时，默认实现不会抛出 `NullPointerException`。

两个版本的默认实现都不保证同步或原子性；需要原子性保证的实现类应当重写并说明其并发语义。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要替换其关联值的键。</dd>
<dt><code>value</code></dt>
<dd>两参数版本中要与指定键关联的新值。</dd>
<dt><code>oldValue</code></dt>
<dd>三参数版本中期望与该键当前关联的旧值；只有当前值与之相等才会替换。</dd>
<dt><code>newValue</code></dt>
<dd>三参数版本中要与指定键关联的新值。</dd>
</dl>

## 返回值

- `replace(K key, V value)`：返回该键之前关联的值；如果之前没有该键的映射则返回 `null`（如果实现允许 `null` 值，返回 `null` 也可能表示之前映射到 `null`）。
- `replace(K key, V oldValue, V newValue)`：值被替换时返回 `true`；键不存在或当前值不等于 `oldValue` 时返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个 map 不支持 `put` 操作（可选） | `UnsupportedOperationException` |
| 指定键或值的类型阻止它被存入这个 map | `ClassCastException` |
| 指定的键或值为 `null`，且这个 map 不允许 `null` 键或值；或 `oldValue` 为 `null` 且 map 不允许 `null` 值（可选） | `NullPointerException` |
| 指定键或值的某些属性阻止它被存入这个 map | `IllegalArgumentException` |

## 示例

**存在即替换与条件替换**

<!-- doctest java/util/Map/MapJob044.java#replace-basic -->
```java
Map<String, Integer> rep = new LinkedHashMap<>();
rep.put("a", 1);
rep.put("b", 2);
System.out.println("replace(k, v) 存在键返回旧值 -> " + rep.replace("a", 10));
// => replace(k, v) 存在键返回旧值 -> 1
System.out.println("replace(k, v) 不存在键 -> " + rep.replace("z", 9));
// => replace(k, v) 不存在键 -> null
System.out.println("replace(k, old, new) 旧值不匹配 -> " + rep.replace("b", 99, 20));
// => replace(k, old, new) 旧值不匹配 -> false
System.out.println("replace(k, old, new) 旧值匹配 -> " + rep.replace("b", 2, 20));
// => replace(k, old, new) 旧值匹配 -> true
System.out.println("当前内容 -> " + rep);
// => 当前内容 -> {a=10, b=20}
```
<!-- /doctest -->

**只读 map**

<!-- doctest java/util/Map/MapJob044.java#replace-errors -->
```java
Map<String, Integer> fixedRep = Collections.unmodifiableMap(Collections.singletonMap("a", 1));
try {
    fixedRep.replace("a", 2);
} catch (UnsupportedOperationException ex) {
    System.out.println("只读 map replace(k, v) -> " + ex.getClass().getSimpleName());
// => 只读 map replace(k, v) -> UnsupportedOperationException
}
try {
    fixedRep.replace("a", 1, 2);
} catch (UnsupportedOperationException ex) {
    System.out.println("只读 map replace(k, old, new) -> " + ex.getClass().getSimpleName());
// => 只读 map replace(k, old, new) -> UnsupportedOperationException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Map#replace-T-T, java.util.Map#replace-T-T-T}}

## 参见

- {{Jref java.util.Map#put}} —— 无条件写入或覆盖
- {{Jref java.util.Map#compute}} —— 通过函数计算替换值
- {{Jref java.util.Map#replaceAll}} —— 批量替换所有条目的值
- [`Map`](../index.md) —— 这个接口的全部成员
