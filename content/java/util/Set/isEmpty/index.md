---
title: isEmpty()
compat: java.util.Set#isEmpty
---

# isEmpty()

```java
public abstract boolean isEmpty()
```

## 描述

如果这个 set 不包含任何元素，返回 `true`。

它等价于 `size() == 0`，但语义更直接，读起来也更清楚。

## 返回值

这个 set 不包含元素时返回 `true`，否则返回 `false`。

## 示例

<!-- doctest java/util/Set/SetJob063.java#isEmpty-basic -->
```java
Set<String> emptySet = new LinkedHashSet<String>();
System.out.println("新建 isEmpty -> " + emptySet.isEmpty());
// => 新建 isEmpty -> true
emptySet.add("x");
System.out.println("add 之后 isEmpty -> " + emptySet.isEmpty());
// => add 之后 isEmpty -> false
emptySet.remove("x");
System.out.println("remove 之后 isEmpty -> " + emptySet.isEmpty());
// => remove 之后 isEmpty -> true
System.out.println("与 size() == 0 一致 -> " + (emptySet.size() == 0));
// => 与 size() == 0 一致 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#isEmpty}}

## 参见

- {{Jref java.util.Set#size}} —— 元素的个数
- {{Jref java.util.Set#clear}} —— 清空全部元素
- [`Set`](../index.md) —— 这个接口的全部成员
