---
title: clone()
compat: java.util.ArrayList#clone
---

# clone()

```java
public Object clone()
```

## 描述

`ArrayList` 的 **`clone`** 复制一份列表；**元素是浅拷贝**——新列表是另一个对象，但里面的元素引用和原来一样。如果元素是可变对象且需要互不影响，得自己逐个复制元素（深拷贝）。

因为返回类型是 `Object`，用它必须强转：

```java
ArrayList<String> copy = (ArrayList<String>) original.clone();
```

更好的写法是 `new ArrayList<>(original)`，编译期就带类型、也不用管 `Cloneable` 那套机制。`clone()` 的价值主要在「我就是想少写点泛型参数」或者继承体系里。

## 返回值

返回一个新的 `ArrayList`，`size()` 相同、顺序相同、元素引用相同：

| 之后的动作 | 影响 |
|---|---|
| 往副本里 `add` / `remove` | 原列表**不受影响**（各自有独立的底层数组） |
| 修改某个元素对象自身的字段 | 两个列表**都受影响**（同一个对象） |

## 示例

**加元素不影响原件**

<!-- doctest java/util/ArrayList/Iterate.java#clone -->
```java
ArrayList<String> origin = new ArrayList<String>(Arrays.asList("a", "b"));
ArrayList<String> copy = (ArrayList<String>) origin.clone();
copy.add("c");
System.out.println("克隆体加了 c: " + copy);
// => 克隆体加了 c: [a, b, c]
System.out.println("原来那个没变: " + origin);
// => 原来那个没变: [a, b]
```
<!-- /doctest -->

副本加了 `c`，原件还是 `[a, b]`——说明底层数组是各自独立的。

**浅拷贝的边界**

```java
ArrayList<StringBuilder> a = new ArrayList<>();
a.add(new StringBuilder("x"));
ArrayList<StringBuilder> b = (ArrayList<StringBuilder>) a.clone();
b.get(0).append("y");
System.out.println(a.get(0));   // xy —— 元素是同一个对象
```

## 版本兼容性

{{Compat java.util.ArrayList#clone}}

## 参见

- {{Jref java.util.ArrayList#ArrayList}} —— `new ArrayList<>(original)`，推荐写法
- {{Jref java.util.ArrayList#toArray}} —— 想要数组而不是列表副本
- {{Jref java.util.ArrayList#subList}} —— 只复制其中一段
