---
title: Arrays
compat: java.util.Arrays
---

# Arrays

**`Arrays`** 是数组的静态工具箱：排序、二分查找、复制、填充、比较、打印，以及把数组接进集合与流的桥。它全是 `static` 方法，没有公开构造器，不能 `new`。

## 描述

数组是 Java 里唯一带下标语法（`a[i]`）的容器，但它**没有方法**——`int[]` 上没有 `sort()`、`toString()`、`length()`，只有一个 `length` 字段。JDK 把数组最常用的操作集中到 `Arrays` 这一个类里，所以操作数组时你的第一反应应该是"`Arrays` 里有没有现成的"。

```java
public class Arrays
```

按官方 javadoc：本类包含用于操作数组（例如排序和查找）的各种方法。本类还包含一个静态工厂，允许把数组当作列表来查看（即 `asList`）。

除非另有说明，本类中的方法在指定的数组引用为 `null` 时都会抛出 `NullPointerException`。

本类中各方法的文档包含对*实现*的简要描述。这些描述应被视为*实现说明*（implementation notes），而不是*规范*（specification）的一部分。实现者可以自由改用其他算法，只要遵守规范本身即可。（例如，`sort(Object[])` 使用的算法不必是归并排序，但它必须是*稳定的*。）

本类是 Java Collections Framework 的成员。

按用途分成五组：

- **排序与查找**：{{Jref java.util.Arrays#sort}} 就地升序排序（基本类型用双轴快排，对象用稳定的归并排序），{{Jref java.util.Arrays#parallelSort}} 是它的多核版本；{{Jref java.util.Arrays#binarySearch}} 在**已排序**的数组上二分查找，找不到时返回的不是 -1 而是负的插入点。
- **复制与填充**：{{Jref java.util.Arrays#copyOf}} 按新长度复制（长则截断、短则补默认值），{{Jref java.util.Arrays#copyOfRange}} 复制一段（`to` 可以超过数组长度），{{Jref java.util.Arrays#fill}} 填同一值。
- **比较与哈希**：{{Jref java.util.Arrays#equals}} 按内容比较（不是引用），{{Jref java.util.Arrays#deepEquals}} 递归比较二维数组，{{Jref java.util.Arrays#hashCode}} / {{Jref java.util.Arrays#deepHashCode}} 给出基于内容的哈希。
- **打印**：{{Jref java.util.Arrays#toString}} 输出 `[1, 2, 3]`（直接 `println(array)` 只会得到 `[I@1b6d3586`），{{Jref java.util.Arrays#deepToString}} 处理多层数组，还能识别自引用。
- **与集合、流的桥**：{{Jref java.util.Arrays#asList}} 把数组包装成固定长度的 `List`，{{Jref java.util.Arrays#stream}} / {{Jref java.util.Arrays#spliterator}} 接进 Stream 和并行遍历，{{Jref java.util.Arrays#setAll}} / {{Jref java.util.Arrays#parallelSetAll}} 按下标生成元素，{{Jref java.util.Arrays#parallelPrefix}} 求原地前缀累积。

几个必须记住的边界：

| 想做的事 | 别用 | 用 |
|---|---|---|
| 判断两个数组内容是否相同 | `a.equals(b)`（比引用，恒 `false`） | `Arrays.equals(a, b)` |
| 打印数组 | `System.out.println(a)`（输出地址） | `Arrays.toString(a)` |
| 往固定列表里加元素 | `Arrays.asList(...).add(x)`（抛 `UnsupportedOperationException`） | `new ArrayList<>(Arrays.asList(...))` |
| 把 `int[]` 变成 `List<Integer>` | `Arrays.asList(nums)`（得到 1 个元素的 `List<int[]>`） | 循环装箱或 `Arrays.stream(nums).boxed()` |

**基本类型数组是特例**：`Arrays` 给 `int[]`、`long[]`、`double[]`、`byte[]`、`char[]`、`short[]`、`float[]`、`boolean[]` 各写了一套重载，因为这些类型不是 `Object`，套不进泛型。所以 `asList`、`stream` 这类泛型方法对基本类型数组会把它当成**单个元素**，只有 `sort`、`equals`、`toString`、`fill`、`copyOf` 这些逐类型重载才认识它。

{{Members java.util.Arrays}}

## 版本兼容性

下表逐行列出全部 155 个重载的兼容情况：

{{Compat java.util.Arrays}}

{{MemberCompat java.util.Arrays}}

## 参见

- [sort()](sort/) / [binarySearch()](binarySearch/) —— 排序与查找，查找前必须先排序
- [equals()](equals/) / [hashCode()](hashCode/) —— 数组的内容比较与内容哈希
- [toString()](toString/) / [deepToString()](deepToString/) —— 打印数组，别再输出地址
- [asList()](asList/) / [stream()](stream/) —— 数组与集合、流的互转
- [`java.util`](../index.md) —— 本包全部类型
