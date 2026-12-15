---
title: of()
compat: java.util.EnumSet#of
generated: true
---

# of()

`EnumSet` 的 `of` 是静态方法，接收 1 个参数，返回 `EnumSet<E>`，共 6 个重载。

```java
public static EnumSet<E> of(E element)
public static EnumSet<E> of(E element, E otherElement)
public static EnumSet<E> of(E first, E[] rest)
public static EnumSet<E> of(E element, E otherElement, E element3)
public static EnumSet<E> of(E element, E otherElement, E element3, E element4)
public static EnumSet<E> of(E element, E otherElement, E element3, E element4, E element5)
```

> 规范原文：Creates an enum set initially containing the specified element. Overloadings of this method exist to initialize an enum set with one through five elements. A sixth overloading is provided that uses the varargs feature. This overloading may be used to create an enum set initially containing an arbitrary number of elements, but is likely to run slower than the overloadings that do not use varargs

> 其余重载：Creates an enum set initially containing the specified elements. Overloadings of this method exist to initialize an enum set with one through five elements. A sixth overloading is provided that uses the varargs feature. This overloading may be used to create an enum set initially containing an arbit…

> 其余重载：Creates an enum set initially containing the specified elements. This factory, whose parameter list uses the varargs feature, may be used to create an enum set initially containing an arbitrary number of elements, but it is likely to run slower than the overloadings that do not use varargs

## 参数

*下面的释义是 javadoc 原文。*

<dl class="api-list">
<dt><code>element</code></dt>
<dd>the element that this set is to contain initially</dd>
<dt><code>otherElement</code></dt>
<dd>another element that this set is to contain initially</dd>
<dt><code>first</code></dt>
<dd>an element that the set is to contain initially</dd>
<dt><code>rest</code></dt>
<dd>the remaining elements the set is to contain initially</dd>
<dt><code>element3</code></dt>
<dd>another element that this set is to contain initially</dd>
<dt><code>element4</code></dt>
<dd>another element that this set is to contain initially</dd>
<dt><code>element5</code></dt>
<dd>another element that this set is to contain initially</dd>
</dl>

## 返回值

- an enum set initially containing the specified element
- an enum set initially containing the specified elements

## 异常

| 情况 | 抛出的异常 |
|---|---|
| if e is null | `NullPointerException` |

## 示例

<!-- 示例待补 -->

这个成员还没有手写示例；签名、参数与规范原文已经能查清事实，示例等写它的时候补。

## 版本兼容性

{{Compat java.util.EnumSet#of-T, java.util.EnumSet#of-T-T, java.util.EnumSet#of-T-T-2, java.util.EnumSet#of-T-T-T, java.util.EnumSet#of-T-T-T-T, java.util.EnumSet#of-T-T-T-T-T}}

## 参见

- {{Jref java.util.EnumSet#allOf}} —— 同类的方法，放在一起看更清楚
- {{Jref java.util.EnumSet#clone}} —— 同类的方法，放在一起看更清楚
- [`EnumSet`](../index.md) —— 这个类型的全部成员