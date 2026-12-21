---
title: replace()
compat: java.util.TreeMap#replace
---

# replace()

```java
public V replace(K key, V value)
public boolean replace(K key, V oldValue, V newValue)
```

## 描述

`TreeMap` 的 **`replace`** 有两个重载，都是「只在条件满足时替换已有键的值」，不会插入新键：

- `replace(K key, V value)`：键当前有映射才把值替换为 `value`，返回旧值。
- `replace(K key, V oldValue, V newValue)`：键当前映射的值等于 `oldValue`（按 `equals` 比较）才替换为 `newValue`，返回是否替换成功。

三参重载比较 `oldValue` 时使用 `Objects.equals`，因此 `oldValue` 为 `null` 也能匹配到值为 `null` 的映射。两参重载在键不存在时返回 `null`，同样可能是旧值本身为 `null`，需要区分时先看 {{Jref java.util.TreeMap#containsKey}}。

## 参数

<dl class="api-list">
<dt><code>key</code></dt>
<dd>要替换值的键，必须能在当前 map 的排序规则下比较。</dd>
<dt><code>value</code></dt>
<dd>两参重载中要给 <code>key</code> 设置的新值。</dd>
<dt><code>oldValue</code></dt>
<dd>三参重载中期望当前关联的值；当前值不等于它时不做替换。</dd>
<dt><code>newValue</code></dt>
<dd>三参重载中替换后的新值。</dd>
</dl>

## 返回值

两个重载返回值不同：

| 重载 | 返回类型 | 含义 |
|---|---|---|
| `replace(K key, V value)` | `V` | 替换成功时返回替换前的旧值；键不存在时返回 `null` 且不插入 |
| `replace(K key, V oldValue, V newValue)` | `boolean` | 当前值等于 `oldValue` 并成功替换时返回 `true`；键不存在或当前值不等时返回 `false`，map 不变 |

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `key` 无法与当前 map 中的键比较，或值类型不可存入 | `ClassCastException` |
| `key` 为 `null`，且 map 使用自然排序或其 `Comparator` 不允许 `null` 键 | `NullPointerException` |

## 示例

两参重载只在键已存在时替换：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#replace-basic -->
```java
TreeMap<String, Integer> replaceMap = new TreeMap<String, Integer>();
replaceMap.put("a", 1);
replaceMap.put("b", 2);
System.out.println("两参 replace 已存在 key 返回旧值 -> " + replaceMap.replace("a", 10) + "，结果 " + replaceMap);
// => 两参 replace 已存在 key 返回旧值 -> 1，结果 {a=10, b=2}
System.out.println("两参 replace 不存在的 key 返回 -> " + replaceMap.replace("z", 26) + "，仍然没有 z -> " + replaceMap);
// => 两参 replace 不存在的 key 返回 -> null，仍然没有 z -> {a=10, b=2}
```
<!-- /doctest -->

三参重载要求旧值匹配：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#replace-old-basic -->
```java
TreeMap<String, Integer> replaceOldMap = new TreeMap<String, Integer>();
replaceOldMap.put("a", 1);
replaceOldMap.put("b", 2);
System.out.println("oldValue 匹配 -> " + replaceOldMap.replace("a", 1, 10) + "，结果 " + replaceOldMap);
// => oldValue 匹配 -> true，结果 {a=10, b=2}
System.out.println("oldValue 不匹配 -> " + replaceOldMap.replace("b", 99, 20) + "，b 仍是 " + replaceOldMap.get("b"));
// => oldValue 不匹配 -> false，b 仍是 2
System.out.println("key 不存在 -> " + replaceOldMap.replace("z", null, 26));
// => key 不存在 -> false
```
<!-- /doctest -->

异常情况：

<!-- doctest java/util/TreeMap/TreeMapNavigable.java#replace-exception -->
```java
TreeMap<String, Integer> replaceExMap = new TreeMap<String, Integer>();
replaceExMap.put("b", 2);
try {
    replaceExMap.replace(null, 9);
} catch (NullPointerException ex) {
    System.out.println("两参 replace 传 null key -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 两参 replace 传 null key -> java.lang.NullPointerException - null
}
try {
    replaceExMap.replace(null, 2, 9);
} catch (NullPointerException ex) {
    System.out.println("三参 replace 传 null key -> " + ex.getClass().getName() + " - " + ex.getMessage());
// => 三参 replace 传 null key -> java.lang.NullPointerException - null
}
try {
    ((TreeMap) replaceExMap).replace(Integer.valueOf(1), 9);
} catch (ClassCastException ex) {
    System.out.println("不可比较的 key 类型 -> " + ex.getClass().getName());
// => 不可比较的 key 类型 -> java.lang.ClassCastException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeMap#replace-T-T, java.util.TreeMap#replace-T-T-T}}

## 参见

- {{Jref java.util.TreeMap#put}}：无条件插入或覆盖
- {{Jref java.util.TreeMap#get}}：读取当前值
- {{Jref java.util.TreeMap#remove}}：删除映射
- {{Jref java.util.TreeMap#replaceAll}}：对全部条目统一替换
- [`TreeMap`](../index.md)：这个类型的全部成员
