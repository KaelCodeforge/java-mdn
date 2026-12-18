---
title: size()
compat: java.util.HashSet#size
---

# size()

```java
public int size()
```

## 描述

返回这个集合中元素的个数（它的基数）。

重复加入已存在的元素不会让 `size()` 增加；移除不存在的元素也不会让它减少，只有集合内容真的发生变化时计数才改变。判断是否为空可以用 `isEmpty()`。

## 返回值

返回 `int`：集合当前包含的元素个数；空集合返回 `0`。

## 示例

<!-- doctest java/util/HashSet/HashSetJob072.java#size -->
```java
HashSet<String> sized = new HashSet<String>();
System.out.println("空集合 size=" + sized.size());
// => 空集合 size=0
sized.add("a");
sized.add("a");
sized.add("b");
System.out.println("add a、a、b 后 size=" + sized.size());
// => add a、a、b 后 size=2
sized.remove("a");
System.out.println("remove a 后 size=" + sized.size());
// => remove a 后 size=1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.HashSet#size}}

## 参见

- {{Jref java.util.HashSet#isEmpty}}：只判断是否为空
- {{Jref java.util.HashSet#add}}：重复元素不增加大小
- {{Jref java.util.HashSet#remove}}：移除元素后大小减一
- [`HashSet`](../index.md)：这个类型的全部成员
