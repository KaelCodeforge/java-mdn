---
title: deepEquals()
compat: java.util.Objects#deepEquals
---

# deepEquals()

```java
public static boolean deepEquals(Object object, Object other)
```

## 描述

`Objects` 的 **`deepEquals`** 是 `Objects.equals` 的数组感知版本：参数是数组时按**内容**逐层比较，而不是比引用。

`Objects.equals(object, other)` 内部调的是 `object.equals(other)`，而数组不重写 `equals`——两个内容相同的 `int[]` 会判为不相等。`deepEquals` 遇到数组就转给 `Arrays.deepEquals`，能把嵌套数组一层层比下去。

## 参数

<dl class="api-list">
<dt><code>object</code></dt>
<dd>第一个对象，可以是数组、普通对象或 <code>null</code>。</dd>
<dt><code>other</code></dt>
<dd>第二个对象，可以是数组、普通对象或 <code>null</code>。</dd>
</dl>

## 返回值

| 情况 | 返回值 |
|---|---|
| 两个都是 `null` | `true` |
| 同一个引用 | `true` |
| 都是数组 | 内容逐层相等（`Arrays.deepEquals`） |
| 都不是数组 | 退化成 `Objects.equals(a, b)` |
| 一个是数组、一个不是 | `false` |

## 示例

**数组按内容比**

<!-- doctest java/util/Objects/Utility.java#deep-equals -->
```java
int[] a1 = {1, 2};
int[] a2 = {1, 2};
System.out.println("两个 int[] 直接 equals: " + a1.equals(a2));
// => 两个 int[] 直接 equals: false
System.out.println("用 Objects.deepEquals: " + Objects.deepEquals(a1, a2));
// => 用 Objects.deepEquals: true
Object[] nested1 = {new int[] {1}, "x"};
Object[] nested2 = {new int[] {1}, "x"};
System.out.println("嵌套数组: " + Objects.deepEquals(nested1, nested2));
// => 嵌套数组: true
```
<!-- /doctest -->

`int[]` 直接 `equals` 给 `false`（比的是引用），`Objects.deepEquals` 给 `true`（比的是内容）。嵌套的 `Object[][]` 也能一层层比到叶子。

**`a.equals(b)` / `Objects.equals` / `deepEquals` 三者对比**

| 写法 | 普通对象 | 一维数组 | 嵌套数组 |
|---|---|---|---|
| `a.equals(b)` | 看类怎么实现 | 比引用 | 比引用 |
| `Objects.equals(a, b)` | 安全版 `equals` | 比引用 | 比引用 |
| `Objects.deepEquals(a, b)` | 同 `Objects.equals` | 比内容 | 逐层比内容 |

## 版本兼容性

{{Compat java.util.Objects#deepEquals}}

## 参见

- {{Jref java.util.Objects#equals}} —— 不涉及数组时的版本
- {{Jref java.util.Arrays#deepEquals}} —— 真正干活的就是它
- {{Jref java.util.Arrays#deepHashCode}} —— 与它配对的哈希计算
