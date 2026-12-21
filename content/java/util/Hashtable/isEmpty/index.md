---
title: isEmpty()
compat: java.util.Hashtable#isEmpty
---

# isEmpty()

```java
public boolean isEmpty()
```

## 描述

`Hashtable` 的 **`isEmpty()`** 方法测试此哈希表是否没有任何键映射到值，即条目数为零。

等价于判断 {{Jref java.util.Hashtable#size}} 是否返回 `0`；方法是同步的。

## 返回值

如果此哈希表不含任何条目，返回 `true`；否则返回 `false`。

## 示例

**新建、放入与清空后的状态**

<!-- doctest java/util/Hashtable/HashtableJob036Members.java#isEmpty-basic -->
```java
Hashtable<String, Integer> table22 = new Hashtable<String, Integer>();
System.out.println("新建后 isEmpty() -> " + table22.isEmpty());
// => 新建后 isEmpty() -> true
table22.put("a", 1);
System.out.println("put 后 isEmpty() -> " + table22.isEmpty());
// => put 后 isEmpty() -> false
table22.clear();
System.out.println("clear 后 isEmpty() -> " + table22.isEmpty());
// => clear 后 isEmpty() -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#isEmpty}}

## 参见

- {{Jref java.util.Hashtable#size}} —— 读取条目数量
- {{Jref java.util.Hashtable#clear}} —— 清空所有条目
- [`Hashtable`](../index.md) —— 这个类型的全部成员
