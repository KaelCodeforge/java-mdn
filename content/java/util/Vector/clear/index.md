---
title: clear()
compat: java.util.Vector#clear
---

# clear()

```java
public void clear()
```

## 描述

`Vector.clear()` 移除表中的所有元素。调用返回后 `Vector` 为空；如果中途抛出了异常则另当别论。

它等价于老式的 `removeAllElements()`：把所有槽位上的引用清为 `null` 并把元素个数置零，便于垃圾回收；底层数组和容量不会因此缩小。清空后的 `Vector` 可以继续添加元素。

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#clear -->
```java
Vector<String> cleared = new Vector<String>(Arrays.asList("甲", "乙", "丙"));
cleared.clear();
System.out.println("clear 后: " + cleared + "，size=" + cleared.size() + "，isEmpty=" + cleared.isEmpty());
// => clear 后: []，size=0，isEmpty=true
System.out.println("容量保留: " + cleared.capacity());
// => 容量保留: 3
cleared.add("新");
System.out.println("还能继续用: " + cleared);
// => 还能继续用: [新]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#clear}}

## 参见

- {{Jref java.util.Vector#removeAllElements}} —— 功能相同的老式方法
- {{Jref java.util.Vector#isEmpty}} —— 判断是否为空
- {{Jref java.util.Vector#trimToSize}} —— 清空后想把容量也缩掉时用
- [`Vector`](../index.md) —— 这个类型的全部成员
