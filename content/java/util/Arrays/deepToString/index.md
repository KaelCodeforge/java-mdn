---
title: deepToString()
compat: java.util.Arrays#deepToString
---

# deepToString()

```java
public static String deepToString(Object[] array)
```

## 描述

`Arrays` 的 **`deepToString`** 递归打印**任意层数**的数组：`int[][]` 变成 `[[1, 2], [3, 4]]`。它只有一个签名，只接受 `Object[]`。`int[][]` 的元素是 `int[]`，能装进 `Object[]`；而一维 `int[]` 不是 `Object[]`，根本传不进来。

自引用的处理是这个方法独有的：实现里维护一个「已见过」的数组清单，再次遇到同一个数组时输出 `[...]`，而不是无限递归。这也是 Javadoc 明确保证的行为。

一维基本类型数组用它纯属碰壁：`deepToString(int[])` 直接编译失败。一维数组的打印永远是 {{Jref java.util.Arrays#toString}} 的活儿，两者不要混。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>要打印的多维数组，只接受 <code>Object[]</code>。为 <code>null</code> 时返回字符串 <code>"null"</code>。</dd>
</dl>

## 返回值

返回递归展开后的字符串；`array` 为 `null` 时返回字符串 `"null"`。与 {{Jref java.util.Arrays#toString}} 的输出对比如下：

| 输入 | `Arrays.toString` | `Arrays.deepToString` |
|---|---|---|
| `int[]` | `[1, 2, 3]` | 编译不过：`int[]` 不是 `Object[]` |
| `int[][]` | `[[I@…, [I@…]`（内层是地址） | `[[1, 2], [3, 4]]` |
| `Object[]` 套 `String[]` | 内层打印成地址 | 全部展开 |
| 自引用数组（`a[0] = a`） | 无限递归 / 栈溢出 | 输出 `[...]` 停住 |

## 示例

**二维数组：两个方法的分水岭**

<!-- doctest java/util/Arrays/Compare.java#to-string-2d -->
```java
int[][] grid = {{1, 2}, {3, 4}};
System.out.println("Arrays.toString(grid) 内层还是地址: " + Arrays.toString(grid).contains("[I@"));
// => Arrays.toString(grid) 内层还是地址: true
System.out.println("Arrays.deepToString(grid) -> " + Arrays.deepToString(grid));
// => Arrays.deepToString(grid) -> [[1, 2], [3, 4]]
```
<!-- /doctest -->

第一行只判断"输出里是不是含 `[I@`"（地址尾数每次运行不同，不能写死）：`Arrays.toString` 打到内层就原形毕露，`deepToString` 才递归到底。

**自引用数组**

<!-- doctest java/util/Arrays/Compare.java#deep-to-string-cycle -->
```java
Object[] self = new Object[1];
self[0] = self;
System.out.println("自引用 -> " + Arrays.deepToString(self));
// => 自引用 -> [[...]]
```
<!-- /doctest -->

`self[0] = self` 让数组「包含自己」。`deepToString` 识别出循环，用 `[...]` 收尾；这个场景交给 `Arrays.toString` 就没有输出了。

## 版本兼容性

{{Compat java.util.Arrays#deepToString}}

## 参见

- {{Jref java.util.Arrays#toString}} —— 一维数组的打印，`int[]` 只有它能接
- {{Jref java.util.Arrays#deepEquals}} —— 配套的递归比较
- {{Jref java.util.Arrays#deepHashCode}} —— 配套的递归哈希
