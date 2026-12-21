---
title: toArray()
compat: java.util.Collection#toArray
---

# toArray()

```java
public abstract Object[] toArray()
public abstract T[] toArray(T[] array)
```

## 描述

把集合里的全部元素转成一个数组，是集合 API 与数组 API 之间的桥梁。无参版本返回 `Object[]`；带数组参数的版本把元素填进传入的数组（装得下就直接复用，装不下就按传入数组的运行时类型新建一个）。

两个版本都保证：如果集合的迭代器有确定的顺序，返回的数组也按同样的顺序排列。返回的数组不与集合共享引用，调用方可以随意修改。带参数版本在传入数组比集合多出空位时，会把紧跟在集合末尾后面的那个元素置为 `null`；`toArray(new Object[0])` 与无参 `toArray()` 功能相同。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>用来存放元素的数组。如果它足够大，元素就存进它里面并原样返回；否则按它的运行时类型分配一个大小等于集合元素数的新数组。</dd>
</dl>

## 返回值

无参版本返回包含全部元素的 `Object[]`；带参数版本返回包含全部元素的 `T[]`。当传入数组足够大时，返回的就是传入的同一个数组对象（身份相同）；否则返回新分配的数组。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 传入数组的运行时类型不是集合中每个元素运行时类型的父类型 | `ArrayStoreException` |
| 传入的数组为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/util/Collection/CollectionJob058.java#to-array -->
```java
Collection<String> words = new ArrayList<String>(Arrays.asList("a", "b"));
Object[] plain = words.toArray();
System.out.println("无参 toArray: " + Arrays.toString(plain));
// => 无参 toArray: [a, b]
String[] typed = words.toArray(new String[0]);
System.out.println("String[]: " + Arrays.toString(typed) + ", 类型 " + typed.getClass().getSimpleName());
// => String[]: [a, b], 类型 String[]
String[] spare = new String[4];
spare[3] = "旧值";
String[] reused = words.toArray(spare);
System.out.println("复用同一数组: " + (reused == spare) + ", 内容 " + Arrays.toString(reused));
// => 复用同一数组: true, 内容 [a, b, null, 旧值]
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Collection#toArray, java.util.Collection#toArray-T}}

## 参见

- {{Jref java.util.Collection#size}}：数组长度等于元素个数
- {{Jref java.util.Collection#iterator}}：另一种逐元素取出的方式
- [`Collection`](../index.md)：这个接口的全部成员
