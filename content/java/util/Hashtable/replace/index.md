---
title: replace()
compat: java.util.Hashtable#replace
---

# replace()

```java
public V replace(K key, V value)
public boolean replace(K key, V oldValue, V newValue)
```

## 描述

`Hashtable` 的 **`replace`** 有两个同步重载，都只在键**已经存在**时修改映射，不会像 `put` 那样凭空插入新键：`replace(key, value)` 无条件替换并返回旧值；`replace(key, oldValue, newValue)` 在旧值匹配时才替换，返回布尔值表示是否成功。

- `replace(K key, V value)`：键有映射时把值换成 `value`，返回旧值；键不存在时返回 `null` 且不插入。
- `replace(K key, V oldValue, V newValue)`：只有键存在且当前值等于 `oldValue` 时才把值换成 `newValue` 并返回 `true`；否则返回 `false`，值保持不变。`Hashtable` 用 `synchronized` 重写，比较和替换是原子的。

`Map` 接口给出的默认实现（`@implSpec`）对 `replace(K key, V value)` 等价于：

```java
// replace(K key, V value) 的默认实现
if (map.containsKey(key)) {
    return map.put(key, value);
} else {
    return null;
}
```

对 `replace(K key, V oldValue, V newValue)` 等价于：

```java
// replace(K key, V oldValue, V newValue) 的默认实现
if (map.containsKey(key) && Objects.equals(map.get(key), oldValue)) {
    map.put(key, newValue);
    return true;
} else {
    return false;
}
```

默认实现不保证该方法的同步或原子性属性；任何要提供原子性保证的实现都必须重写此方法并说明其并发属性。`Hashtable` 用 `synchronized` 重写这两个重载，比较和替换是原子的。另外，对于不允许 `null` 值的 map，如果 `oldValue` 为 `null`，默认实现不会抛出 `NullPointerException`，除非 `newValue` 也为 `null`；`Hashtable` 本身不允许 `null` 键和值。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要替换其映射值的键。不能为 <code>null</code>。</dd>
<dt><code>value</code></dt>
<dd>仅 <code>replace(K, V)</code> 使用：要写入的新值。不能为 <code>null</code>。</dd>
<dt><code>oldValue</code></dt>
<dd>仅 <code>replace(K, V, V)</code> 使用：期望的当前值，不匹配就不替换。不能为 <code>null</code>。</dd>
<dt><code>newValue</code></dt>
<dd>仅 <code>replace(K, V, V)</code> 使用：替换后的新值。不能为 <code>null</code>。</dd>
</dl>

## 返回值

- `replace(K key, V value)`：返回键之前映射的旧值；键不存在时返回 `null`，且不会新增映射。官方说明指出，如果实现支持 `null` 值，返回 `null` 也可能表示之前把该键映射到了 `null`；`Hashtable` 不允许 `null` 值，所以这里的 `null` 只表示键不存在。
- `replace(K key, V oldValue, V newValue)`：成功替换返回 `true`；键不存在或旧值不匹配返回 `false`。
- 返回值都不是原对象本身；第一个重载返回的旧值也没有被改动。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 任一重载 `key` 为 `null` | `NullPointerException` |
| `replace(K, V)` 的 `value` 为 `null` | `NullPointerException` |
| `replace(K, V, V)` 的 `oldValue` 或 `newValue` 为 `null` | `NullPointerException` |

此外，`Map` 接口还声明了以下异常：

| 情况 | 抛出的异常 |
|---|---|
| 此 map 不支持 `put` 操作（可选） | `UnsupportedOperationException` |
| 指定键或值的类阻止其被存储到此 map 中 | `ClassCastException` |
| 指定键或值的某个属性阻止其被存储到此 map 中（可选） | `IllegalArgumentException` |

## 示例

**`replace(key, value)` 替换并返回旧值**

<!-- doctest java/util/Hashtable/HashtableJob037.java#replace-basic -->
```java
Hashtable<String, Integer> rep = new Hashtable<>();
rep.put("a", 1);
System.out.println("replace(K, V) 返回旧值：" + rep.replace("a", 5) + "，新值：" + rep.get("a"));
// => replace(K, V) 返回旧值：1，新值：5
System.out.println("键不存在返回：" + rep.replace("missing", 9) + "，没有插入：" + rep.containsKey("missing"));
// => 键不存在返回：null，没有插入：false
```
<!-- /doctest -->

**`replace(key, oldValue, newValue)` 按旧值条件替换**

<!-- doctest java/util/Hashtable/HashtableJob037.java#replace-key-old-new -->
```java
Hashtable<String, Integer> rep2 = new Hashtable<>();
rep2.put("a", 1);
System.out.println("旧值不匹配返回：" + rep2.replace("a", 2, 9) + "，值不变：" + rep2.get("a"));
// => 旧值不匹配返回：false，值不变：1
System.out.println("旧值匹配返回：" + rep2.replace("a", 1, 9) + "，值变为：" + rep2.get("a"));
// => 旧值匹配返回：true，值变为：9
System.out.println("键不存在返回：" + rep2.replace("missing", 1, 2));
// => 键不存在返回：false
```
<!-- /doctest -->

**`null` 参数被拒绝**

<!-- doctest java/util/Hashtable/HashtableJob037.java#replace-null -->
```java
Hashtable<String, Integer> repNull = new Hashtable<>();
repNull.put("a", 1);
try {
    repNull.replace("a", null);
} catch (NullPointerException e) {
    System.out.println("replace(K, null) 抛：" + e.getClass().getSimpleName());
// => replace(K, null) 抛：NullPointerException
}
try {
    repNull.replace("a", null, 2);
} catch (NullPointerException e) {
    System.out.println("replace(K, null, V) 抛：" + e.getClass().getSimpleName());
// => replace(K, null, V) 抛：NullPointerException
}
try {
    repNull.replace("a", 1, null);
} catch (NullPointerException e) {
    System.out.println("replace(K, V, null) 抛：" + e.getClass().getSimpleName() + "，值仍是：" + repNull.get("a"));
// => replace(K, V, null) 抛：NullPointerException，值仍是：1
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#replace-T-T, java.util.Hashtable#replace-T-T-T}}

## 参见

- {{Jref java.util.Hashtable#put}} —— 键不存在时也插入新映射
- {{Jref java.util.Hashtable#putIfAbsent}} —— 只在键缺失时写入
- {{Jref java.util.Hashtable#replaceAll}} —— 用函数批量替换所有值
- [`Hashtable`](../index.md) —— 这个类型的全部成员
