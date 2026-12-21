---
title: hashCode()
compat: java.util.Hashtable#hashCode
---

# hashCode()

```java
public int hashCode()
```

## 描述

`Hashtable` 的 **`hashCode()`** 方法按 `Map` 接口的定义返回此映射的哈希码值：映射的哈希码等于其 `entrySet()` 中每个条目的哈希码之和。

单个映射条目的哈希码为 `key.hashCode() ^ value.hashCode()`（异或），空映射的哈希码为 `0`。满足 `equals` 相等的两个映射，其 `hashCode()` 必然相等。

## 返回值

返回此映射的哈希码值，类型为 `int`；空表返回 `0`。结果由全部键值对的哈希值决定，与表的遍历顺序无关。

## 示例

**与条目哈希之和一致**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#hashCode-basic -->
```java
Hashtable<String, Integer> table21 = new Hashtable<String, Integer>();
table21.put("a", 1);
table21.put("b", 2);
int manual = 0;
for (Map.Entry<String, Integer> e : table21.entrySet()) {
    manual += e.getKey().hashCode() ^ e.getValue().hashCode();
}
System.out.println("hashCode() 等于各 entry hashCode 之和 -> " + (table21.hashCode() == manual));
// => hashCode() 等于各 entry hashCode 之和 -> true
Hashtable<String, Integer> table21b = new Hashtable<String, Integer>();
table21b.put("b", 2);
table21b.put("a", 1);
System.out.println("映射相同则 hashCode 相同 -> " + (table21.hashCode() == table21b.hashCode()));
// => 映射相同则 hashCode 相同 -> true
System.out.println("空表的 hashCode() -> " + new Hashtable<String, Integer>().hashCode());
// => 空表的 hashCode() -> 0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#hashCode}}

## 参见

- {{Jref java.util.Hashtable#equals}} —— 内容相等性判断
- {{Jref java.util.Hashtable#entrySet}} —— 参与求和的条目视图
- [`Hashtable`](../index.md) —— 这个类型的全部成员
