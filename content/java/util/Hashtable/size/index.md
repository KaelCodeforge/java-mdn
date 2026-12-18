---
title: size()
compat: java.util.Hashtable#size
---

# size()

```java
public int size()
```

## 描述

`Hashtable` 的 **`size`** 返回表中键的个数，也就是键值映射的对数。方法带 `synchronized`，读取到的是调用时刻的一致计数。

返回值为 `0` 表示表为空，此时 `isEmpty()` 也返回 `true`。容量（内部桶数组长度）和元素个数不是一回事：`size()` 数的是实际存放的条目。

## 返回值

返回 `int`，即当前表中键的数量；空表返回 `0`，不会返回负数。

## 示例

**新增、删除、清空时 size 的变化**

<!-- doctest java/util/Hashtable/HashtableJob037.java#size-basic -->
```java
Hashtable<String, Integer> sizes = new Hashtable<>();
System.out.println("新建后 size：" + sizes.size());
// => 新建后 size：0
sizes.put("a", 1);
sizes.put("b", 2);
System.out.println("放两个键后 size：" + sizes.size());
// => 放两个键后 size：2
sizes.remove("a");
System.out.println("删掉一个后 size：" + sizes.size());
// => 删掉一个后 size：1
sizes.clear();
System.out.println("清空后 size：" + sizes.size());
// => 清空后 size：0
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Hashtable#size}}

## 参见

- {{Jref java.util.Hashtable#isEmpty}} —— 判断是否没有任何映射
- {{Jref java.util.Hashtable#put}} —— 新增映射会使 size 加一
- {{Jref java.util.Hashtable#remove}} —— 删除映射会使 size 减一
- [`Hashtable`](../index.md) —— 这个类型的全部成员
