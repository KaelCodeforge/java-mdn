---
title: contains()
compat: java.util.Hashtable#contains
---

# contains()

```java
public boolean contains(Object value)
```

## 描述

`Hashtable` 的 **`contains(Object value)`** 方法测试此哈希表中是否存在某个键映射到指定的值。这个操作比 {{Jref java.util.Hashtable#containsKey}} 更昂贵，因为需要扫描全部条目；它的功能与 {{Jref java.util.Hashtable#containsValue}} 完全相同（后者是集合框架 `Map` 接口的一部分）。

判断值是否相等使用值对象的 `equals` 方法。

## 参数

<dl class="api-list">
<dt><code>value</code></dt>
<dd>要查找的值，不能为 <code>null</code>。</dd>
</dl>

## 返回值

当且仅当此哈希表中存在某个键映射到 `value`（按 `equals` 判定）时返回 `true`，否则返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `value` 为 `null` | `NullPointerException` |

## 示例

**按值查找**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#contains-basic -->
```java
Hashtable<String, String> table11 = new Hashtable<String, String>();
table11.put("a", "one");
table11.put("b", "one");
table11.put("c", "two");
System.out.println("contains(\"one\") -> " + table11.contains("one"));
// => contains("one") -> true
System.out.println("contains(\"three\") -> " + table11.contains("three"));
// => contains("three") -> false
System.out.println("contains(new String(\"two\")) -> " + table11.contains(new String("two")));
// => contains(new String("two")) -> true
```
<!-- /doctest -->

**查找 null 值**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#contains-null -->
```java
Hashtable<String, String> table12 = new Hashtable<String, String>();
try {
    table12.contains(null);
} catch (NullPointerException ex) {
    System.out.println("contains(null) -> " + ex.getClass().getName());
// => contains(null) -> java.lang.NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#contains}}

## 参见

- {{Jref java.util.Hashtable#containsValue}} —— 功能相同的 Map 接口方法
- {{Jref java.util.Hashtable#containsKey}} —— 按键查找，更快
- {{Jref java.util.Hashtable#get}} —— 按键取出对应的值
- [`Hashtable`](../index.md) —— 这个类型的全部成员
