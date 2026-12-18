---
title: remove()
compat: java.util.Hashtable#remove
---

# remove()

```java
public V remove(Object key)
public boolean remove(Object key, Object value)
```

## 描述

`Hashtable` 的 **`remove`** 有两个重载，都是同步方法：`remove(key)` 无条件删除键并返回它原来的值；`remove(key, value)` 只在当前映射的值等于给定值时才删除，返回是否删除成功。

- `remove(Object key)`：从表中移除该键及其对应值；键不存在时什么都不做。
- `remove(Object key, Object value)`：条件删除，对应 `Map` 接口的同名方法，`Hashtable` 用 `synchronized` 重写，把「比较值」和「删除」合并成一个原子操作。键不存在，或键存在但值不相等时返回 `false` 且不修改表。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要移除的键。不能为 <code>null</code>。</dd>
<dt><code>value</code></dt>
<dd>仅 <code>remove(Object, Object)</code> 使用：期望该键当前映射到的值。不能为 <code>null</code>；值不相等时不删除。</dd>
</dl>

## 返回值

- `remove(Object key)`：返回该键之前映射的值；键没有映射时返回 `null`。由于 `Hashtable` 不允许 `null` 值，`null` 可以明确表示「键原本不在表里」。
- `remove(Object key, Object value)`：删除了条目返回 `true`；键不存在或当前值不等于 `value` 返回 `false`。
- 两种重载都不返回原对象本身。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `remove(Object)` 的 `key` 为 `null` | `NullPointerException` |
| `remove(Object, Object)` 的 `key` 为 `null` | `NullPointerException` |
| `remove(Object, Object)` 的 `value` 为 `null` | `NullPointerException` |

## 示例

**`remove(key)` 删除并返回旧值**

<!-- doctest java/util/Hashtable/HashtableJob037.java#remove-basic -->
```java
Hashtable<String, Integer> rem = new Hashtable<>();
rem.put("a", 1);
System.out.println("remove(Object) 返回被删的值：" + rem.remove("a"));
// => remove(Object) 返回被删的值：1
System.out.println("再次删除不存在的键返回：" + rem.remove("a"));
// => 再次删除不存在的键返回：null
System.out.println("删除后 containsKey：" + rem.containsKey("a"));
// => 删除后 containsKey：false
```
<!-- /doctest -->

**`remove(key, value)` 只在值匹配时删除**

<!-- doctest java/util/Hashtable/HashtableJob037.java#remove-key-value -->
```java
Hashtable<String, Integer> rem2 = new Hashtable<>();
rem2.put("a", 1);
System.out.println("值与键不匹配返回：" + rem2.remove("a", 2) + "，仍在 map 里：" + rem2.containsKey("a"));
// => 值与键不匹配返回：false，仍在 map 里：true
System.out.println("值与键匹配返回：" + rem2.remove("a", 1) + "，还在吗：" + rem2.containsKey("a"));
// => 值与键匹配返回：true，还在吗：false
System.out.println("键不存在返回：" + rem2.remove("missing", 1));
// => 键不存在返回：false
```
<!-- /doctest -->

**`null` 键或 `null` 值的异常**

<!-- doctest java/util/Hashtable/HashtableJob037.java#remove-null -->
```java
Hashtable<String, Integer> remNull = new Hashtable<>();
remNull.put("a", 1);
try {
    remNull.remove(null);
} catch (NullPointerException e) {
    System.out.println("remove(null) 抛：" + e.getClass().getSimpleName());
// => remove(null) 抛：NullPointerException
}
try {
    remNull.remove("a", null);
} catch (NullPointerException e) {
    System.out.println("remove(key, null) 抛：" + e.getClass().getSimpleName() + "，a 仍存在：" + remNull.containsKey("a"));
// => remove(key, null) 抛：NullPointerException，a 仍存在：true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#remove-Object, java.util.Hashtable#remove-Object-Object}}

## 参见

- {{Jref java.util.Hashtable#put}} —— 写入或覆盖映射
- {{Jref java.util.Hashtable#get}} —— 按键取值
- {{Jref java.util.Hashtable#clear}} —— 清空整张表
- [`Hashtable`](../index.md) —— 这个类型的全部成员
