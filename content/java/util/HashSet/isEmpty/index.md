---
title: isEmpty()
compat: java.util.HashSet#isEmpty
---

# isEmpty()

```java
public boolean isEmpty()
```

## 描述

如果集合不含任何元素就返回 `true`。

它等价于 `size() == 0`，但不必计算元素个数，读起来也更直接，适合在遍历或取值前做守卫判断。刚构造出来或者刚调用过 `clear()` 的集合为空。

## 返回值

返回 `boolean`：集合不含任何元素（大小为 0）时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/HashSet/HashSetJob072.java#isEmpty -->
```java
HashSet<String> emptySet = new HashSet<String>();
System.out.println("新建: isEmpty=" + emptySet.isEmpty());
// => 新建: isEmpty=true
emptySet.add("a");
System.out.println("add 后: isEmpty=" + emptySet.isEmpty());
// => add 后: isEmpty=false
emptySet.remove("a");
System.out.println("remove 后: isEmpty=" + emptySet.isEmpty());
// => remove 后: isEmpty=true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashSet#isEmpty}}

## 参见

- {{Jref java.util.HashSet#size}}：元素个数，为空时为 0
- {{Jref java.util.HashSet#clear}}：清空整个集合
- {{Jref java.util.HashSet#add}}：加入元素后不再为空
- [`HashSet`](../index.md)：这个类型的全部成员
