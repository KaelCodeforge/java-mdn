---
title: toArray()
compat: java.util.ArrayList#toArray
---

# toArray()

```java
public Object[] toArray()
public T[] toArray(T[] array)
```

## 描述

`ArrayList` 的 **`toArray`** 把列表变成数组。两个重载的关键区别是**返回的数组是什么类型**：无参版本只能给 `Object[]`，带数组参数的版本才能给你要的 `String[]`。

在泛型里写 `String[] arr = list.toArray();` 编译不过，就是因为无参版本返回 `Object[]`。别写 `(String[]) list.toArray()` 强转——运行时它对每个元素做类型检查，但这属于绕开类型系统的危险做法，正确写法是 `list.toArray(new String[0])`。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>目标数组。容量够（<code>array.length &gt;= size()</code>）就直接装进它并返回它；不够就按它的<strong>运行时类型</strong>新分配一个正好大小的数组。传 <code>new T[0]</code> 是现在的主流写法（新的 JVM 上分配零长数组几乎免费）。</dd>
</dl>

## 返回值

| 重载 | 返回 | 元素类型 | 长度 |
|---|---|---|---|
| `toArray()` | 新数组 | `Object[]` | `size()` |
| `toArray(new T[0])` | 新数组 | `T[]` | `size()` |
| `toArray(new T[n])`，`n >= size()` | **就是你传进去的那个数组** | `T[]` | `n`，末尾补 `null` |

返回的数组和列表不再共享状态：改数组不影响列表，反之亦然（元素对象本身还是同一批引用）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `array` 为 `null` | `NullPointerException` |
| 元素类型与 `array` 的运行时不兼容 | `ArrayStoreException` |

## 示例

**无参版本得到 `Object[]`**

<!-- doctest java/util/ArrayList/Iterate.java#to-array -->
```java
ArrayList<String> words = new ArrayList<String>(Arrays.asList("a", "b"));
Object[] objs = words.toArray();
System.out.println("得到 " + objs.getClass().getSimpleName() + "，内容 " + Arrays.toString(objs));
// => 得到 Object[]，内容 [a, b]
```
<!-- /doctest -->

打印出来是 `Object[]`——这就是为什么它不能直接赋给 `String[]`。

**指定类型（推荐写法）**

<!-- doctest java/util/ArrayList/Iterate.java#to-array-typed -->
```java
ArrayList<String> typedWords = new ArrayList<String>(Arrays.asList("a", "b"));
String[] typed = typedWords.toArray(new String[0]);
System.out.println("指定类型: " + typed.getClass().getSimpleName() + "，长度 " + typed.length);
// => 指定类型: String[]，长度 2
String[] bigger = new String[5];
String[] filled = typedWords.toArray(bigger);
System.out.println("给大数组会复用并补 null: " + Arrays.toString(filled));
// => 给大数组会复用并补 null: [a, b, null, null, null]
System.out.println("返回值就是传进去的那个数组: " + (filled == bigger));
// => 返回值就是传进去的那个数组: true
```
<!-- /doctest -->

传 `new String[0]` 得到正好大小的 `String[]`；传 `new String[5]` 则直接把元素填进你给的数组、返回同一个对象（打印 `true` 证明是同一个引用），末尾留 `null`。

## 版本兼容性

{{Compat java.util.ArrayList#toArray, java.util.ArrayList#toArray-T}}

## 参见

- {{Jref java.util.Arrays#toString}} —— 数组打印成 `[a, b]`，列表直接打印就有这个效果
- {{Jref java.util.Arrays#asList}} —— 反方向：数组转列表
- {{Jref java.util.ArrayList#subList}} —— 只想转其中一段时先 `subList` 再 `toArray`
