---
title: isEmpty()
compat: java.util.ArrayList#isEmpty
---

# isEmpty()

```java
public boolean isEmpty()
```

## 描述

`ArrayList` 的 **`isEmpty`** 告诉你列表里有没有元素，等价于 `size() == 0`，读起来更清楚。

判断一个列表空不空时，`isEmpty()` 比 `size() == 0` 更好：一眼看出意图，而且对 `LinkedList` 这种 `size()` 可能要数的实现来说更省事（`ArrayList` 两者完全等价）。

### 别用 `null` 判断代替它

```java
List<String> list = ...;
if (list != null && !list.isEmpty()) {   // 正确：先判 null 再判空
    ...
}
```

`list != null` 只说明「这个变量指向某个列表」，不代表列表里有东西。反过来，`isEmpty()` 为 `true` 的列表是**正常的空列表**，不是 `null`——这两件事在 Java 里完全不同，空列表调用任何方法都安全。

## 返回值

| 情况 | 返回值 |
|---|---|
| `size() == 0` | `true` |
| 至少一个元素 | `false` |

## 示例

**空不空的三种状态**

<!-- doctest java/util/ArrayList/Basics.java#is-empty -->
```java
ArrayList<String> box = new ArrayList<String>();
System.out.println("刚造出来: " + box.isEmpty());
// => 刚造出来: true
box.add("东西");
System.out.println("放了一个之后: " + box.isEmpty());
// => 放了一个之后: false
box.clear();
System.out.println("clear 之后: " + box.isEmpty());
// => clear 之后: true
```
<!-- /doctest -->

刚造出来是空，`add` 之后不空，`clear()` 之后又变空。

## 版本兼容性

{{Compat java.util.ArrayList#isEmpty}}

## 参见

- {{Jref java.util.ArrayList#size}} —— 需要具体数字时用它
- {{Jref java.util.ArrayList#clear}} —— 清空之后 `isEmpty()` 为 `true`
