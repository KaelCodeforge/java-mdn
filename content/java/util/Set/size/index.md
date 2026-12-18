---
title: size()
compat: java.util.Set#size
---

# size()

```java
public abstract int size()
```

## 描述

返回这个 set 中元素的数量（基数）。如果这个 set 包含的元素超过 `Integer.MAX_VALUE` 个，则返回 `Integer.MAX_VALUE`。

set 不含重复元素，所以同一元素放入多次只会让 `size()` 增加一次。

## 返回值

返回这个 set 中元素的数量（基数），类型为 `int`；空 set 返回 0。

## 示例

<!-- doctest java/util/Set/SetJob063.java#size-basic -->
```java
Set<String> sized = new LinkedHashSet<String>();
System.out.println("空 Set size -> " + sized.size());
// => 空 Set size -> 0
sized.add("a");
sized.add("a");
sized.add("b");
System.out.println("add a、a、b 后 size -> " + sized.size());
// => add a、a、b 后 size -> 2
sized.remove("a");
System.out.println("remove a 后 size -> " + sized.size());
// => remove a 后 size -> 1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Set#size}}

## 参见

- {{Jref java.util.Set#isEmpty}} —— 判断是否为空
- {{Jref java.util.Set#add}} —— 加入元素，可能改变大小
- [`Set`](../index.md) —— 这个接口的全部成员
