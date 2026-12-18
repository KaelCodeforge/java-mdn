---
title: size()
compat: java.util.ArrayList#size
---

# size()

```java
public int size()
```

## 描述

`ArrayList` 的 **`size`** 返回当前存了几个元素。它是 `int` 字段的直读，常数时间。

**`size()` 不是容量。** 底层数组可以长 10、`size()` 是 0；也可以长 1000、`size()` 是 2。容量是「预留了多少格子」，`size()` 是「真正用了几格」。唯一的例外是列表「满了」的时候，此时两者相等。

### 常见用法

```java
if (list.size() == 0) { ... }        // 不如 list.isEmpty() 直白
for (int i = 0; i < list.size(); i++) { ... }
int last = list.get(list.size() - 1);   // 最后一个元素
```

在循环条件里写 `i < list.size()` 是可以的（每次重新算，开销几乎为零），但**别在循环里改变列表长度**——那会让下标错位。

`size()` 最大可到 `Integer.MAX_VALUE - 8` 左右（再大 `ArrayList` 会抛 `OutOfMemoryError`，因为数组长度是 `int`）。要装更多元素，`ArrayList` 不是合适的选择。

## 返回值

| 情况 | 返回值 |
|---|---|
| 刚 `new` 出来 | `0` |
| 装了 `n` 个元素 | `n` |
| 调用过 `clear()` | 回到 `0` |

最大可到 `Integer.MAX_VALUE - 8` 左右（再大 `ArrayList` 会抛 `OutOfMemoryError`，因为数组长度是 `int`）。

## 示例

**长度随增删变化**

<!-- doctest java/util/ArrayList/Basics.java#size -->
```java
ArrayList<String> letters = new ArrayList<String>();
System.out.println("空: size=" + letters.size());
// => 空: size=0
letters.add("a");
letters.add("b");
System.out.println("加两个: size=" + letters.size());
// => 加两个: size=2
letters.remove(0);
System.out.println("删一个: size=" + letters.size());
// => 删一个: size=1
```
<!-- /doctest -->

`add` 两次从 0 变 2，`remove(0)` 后变回 1。

## 版本兼容性

{{Compat java.util.ArrayList#size}}

## 参见

- {{Jref java.util.ArrayList#isEmpty}} —— 只关心「空不空」时更清楚
- {{Jref java.util.ArrayList#get}} —— 上界来自 `size()`
- {{Jref java.util.ArrayList#ensureCapacity}} —— 想动的是容量，不是 `size`
