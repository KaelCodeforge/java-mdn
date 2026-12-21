---
title: search()
compat: java.util.Stack#search
---

# search()

```java
public int search(Object object)
```

## 描述

`search()` 返回对象在栈中的**从 1 开始的位置**：如果对象 `o` 是栈中的一个元素，返回离栈顶最近的那一次出现距栈顶的距离；栈顶元素的距离视为 `1`。

比较时使用 `equals` 方法把 `o` 与栈中的元素逐一比较，因此值相等的不同对象也会被找到。因为返回的是距栈顶的距离，同一个元素在越靠栈底的位置返回的数字越大。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>要查找的对象。</dd>
</dl>

## 返回值

返回 `int`：对象在栈中时，返回它距栈顶的从 1 开始的位置；返回值为 `-1` 表示对象不在栈中。

## 示例

**不同位置与找不到**

<!-- doctest java/util/Stack/StackJob083.java#search-basic -->
```java
Stack<String> stack = new Stack<String>();
stack.push("甲");
stack.push("乙");
stack.push("丙");
System.out.println("search(丙) 栈顶距离 1: " + stack.search("丙"));
// => search(丙) 栈顶距离 1: 1
System.out.println("search(甲) 栈底距离 3: " + stack.search("甲"));
// => search(甲) 栈底距离 3: 3
System.out.println("search(丁) 不在栈中: " + stack.search("丁"));
// => search(丁) 不在栈中: -1
```
<!-- /doctest -->

**重复元素取离栈顶最近的一次，并按 `equals` 比较**

<!-- doctest java/util/Stack/StackJob083.java#search-duplicate-nearest-top -->
```java
Stack<String> stack = new Stack<String>();
stack.push("甲");
stack.push("乙");
stack.push("甲");
System.out.println("重复元素返回离栈顶最近的: " + stack.search("甲"));
// => 重复元素返回离栈顶最近的: 1
System.out.println("用 equals 比较: " + stack.search(new String("乙")));
// => 用 equals 比较: 2
System.out.println("search(null) 不在栈中: " + stack.search(null));
// => search(null) 不在栈中: -1
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Stack#search}}

## 参见

- {{Jref java.util.Stack#push}}：压入元素
- {{Jref java.util.Stack#peek}}：查看栈顶元素
- [`Stack`](../index.md) —— 这个类型的全部成员
