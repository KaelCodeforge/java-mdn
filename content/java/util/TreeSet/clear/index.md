---
title: clear()
compat: java.util.TreeSet#clear
---

# clear()

`TreeSet` 的 **`clear`** 移除集合中的全部元素；调用返回后集合为空。

```java
public void clear()
```

## 说明

清空后 `size()` 为 0、`isEmpty()` 返回 `true`，集合本身仍可继续使用，比较器等设置保持不变。

## 返回值

没有返回值。

## 示例

**清空集合**

<!-- doctest java/util/TreeSet/TreeSetJob043.java#clear-basic -->
```java
TreeSet<String> cleared = new TreeSet<>();
cleared.add("a");
cleared.add("b");
System.out.println("clear 前 size -> " + cleared.size());
// => clear 前 size -> 2
cleared.clear();
System.out.println("clear 后 size -> " + cleared.size() + "，isEmpty -> " + cleared.isEmpty());
// => clear 后 size -> 0，isEmpty -> true
cleared.clear();
System.out.println("对空集合再 clear -> " + cleared.size());
// => 对空集合再 clear -> 0
cleared.add("c");
System.out.println("clear 后仍可使用 -> " + cleared);
// => clear 后仍可使用 -> [c]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.TreeSet#clear}}

## 参见

- {{Jref java.util.TreeSet#isEmpty}} —— 判断是否已清空
- {{Jref java.util.TreeSet#remove}} —— 只移除一个元素
- {{Jref java.util.TreeSet#size}} —— 查看清空后的元素数量
- [`TreeSet`](../index.md) —— 这个类型的全部成员
