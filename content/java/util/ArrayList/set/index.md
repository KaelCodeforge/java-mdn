---
title: set()
compat: java.util.ArrayList#set
---

# set()

```java
public E set(int index, E element)
```

## 描述

`ArrayList` 的 **`set`** 替换指定下标的元素，并把**被换掉的那个**还给你。列表长度不变。

和 `add(int, E)` 的区别只有一点，但很容易搞混：`set` 是「占位」，`add` 是「插队」。`set(2, x)` 之后第 3 个元素变成 `x`、后面的元素一动不动；`add(2, x)` 之后所有元素都往后挪了一位、长度 +1。

返回旧值这个设计常被用来做「取走并替换」，但记住它不会删除任何东西：

```java
String old = list.set(0, "新值");   // old 是原来的第 0 个，列表长度不变
```

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要被替换的位置，取值 <code>0..size() - 1</code>。不能等于 <code>size()</code>——那个位置没有元素可换。</dd>
<dt><code>element</code></dt>
<dd>放进去的新元素。可以为 <code>null</code>。</dd>
</dl>

## 返回值

返回**原来待在这个位置的元素**（类型 `E`），也就是被替换掉的旧元素；新元素不会返回，列表长度不变。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= size()` | `IndexOutOfBoundsException` |

空列表上任何 `set` 都必然越界——想放第一个元素请用 `add`。

## 示例

**替换并拿到旧值**

<!-- doctest java/util/ArrayList/Basics.java#set -->
```java
ArrayList<String> basket = new ArrayList<String>(Arrays.asList("苹果", "香蕉", "橘子"));
System.out.println("set(1) 返回被换掉的那个: " + basket.set(1, "香蕉（熟）"));
// => set(1) 返回被换掉的那个: 香蕉
System.out.println("换完: " + basket);
// => 换完: [苹果, 香蕉（熟）, 橘子]
```
<!-- /doctest -->

`set` 返回的是 `香蕉`（旧值），不是新值——这是 `List.set` 接口的约定，别按 `Map.put` 的习惯猜。

## 版本兼容性

{{Compat java.util.ArrayList#set}}

## 参见

- {{Jref java.util.ArrayList#get}} —— 只看不改
- {{Jref java.util.ArrayList#add}} —— 想加一个而不是换一个
- {{Jref java.util.ArrayList#replaceAll}} —— 想按同一个规则换掉所有元素
