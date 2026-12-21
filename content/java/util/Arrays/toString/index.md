---
title: toString()
compat: java.util.Arrays#toString
---

# toString()

```java
public static String toString(int[] array)
public static String toString(Object[] array)
public static String toString(char[] array)
```

## 描述

`Arrays` 的 **`toString`** 把数组变成 `[1, 2, 3]` 这样的字符串。它是**一维**数组的打印方法；直接 `System.out.println(array)` 只会输出 `[I@1b6d3586` 这种「类型 + 哈希」，因为数组没覆写 `Object.toString`。

共 9 个重载：8 个基本类型 + `Object[]`。

元素本身是对象时，输出的是它的 `toString()` 结果。对 `Object[]` 来说，如果数组中的元素又是数组，它们会通过继承自 `Object` 的 `Object.toString` 方法转换成字符串，该方法描述的是这些数组的*身份*（identity）而不是内容。所以 `Object[]` 里装数组的话，内层数组仍然打印成 `[I@…` 地址——`Arrays.toString` 只走一层。多层数组要用 {{Jref java.util.Arrays#deepToString}}。

对 `Object[]`，此方法返回的值等于 `Arrays.asList(a).toString()` 返回的值，除非 `a` 为 `null`，此时返回字符串 `"null"`。

对基本类型数组，字符串表示由方括号（`"[]"`）包围的数组元素列表组成；相邻元素之间用字符 `", "`（逗号和空格）分隔；元素按对应基本类型的 `String.valueOf` 方法转换成字符串。如果 `a` 为 `null`，返回字符串 `"null"`。

这个方法的实用价值在调试：日志里 `log.info("ids={}", Arrays.toString(ids))` 才能看到内容。SLF4J 的 `{}` 占位符和 `String.format("%s")` 都不会自动展开数组，都得自己调 `Arrays.toString`。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>要打印的数组。为 <code>null</code> 时返回字符串 <code>"null"</code>，不抛异常。</dd>
</dl>

## 返回值

9 个重载（8 个基本类型 + `Object[]`）都返回一个字符串，格式是方括号包住、逗号加空格分隔的元素列表：

| 输入 | 返回 |
|---|---|
| `new int[]{1, 2, 3}` | `"[1, 2, 3]"` |
| `new int[0]` | `"[]"` |
| `new String[]{"a", null}` | `"[a, null]"` |
| `null` | `"null"`（四个字母的字符串，不是 `null` 引用） |
| `new char[]{'a', 'b'}` | `"[a, b]"`，字符原样输出，不是码点 |

## 示例

**别直接 println 数组**

<!-- doctest java/util/Arrays/Compare.java#to-string -->
```java
int[] nums = {1, 2, 3};
System.out.println("nums.toString() 是 [I@ 开头: " + nums.toString().startsWith("[I@"));
// => nums.toString() 是 [I@ 开头: true
System.out.println("Arrays.toString(nums) -> " + Arrays.toString(nums));
// => Arrays.toString(nums) -> [1, 2, 3]
System.out.println("空数组 -> " + Arrays.toString(new int[0]));
// => 空数组 -> []
System.out.println("null -> " + Arrays.toString((int[]) null));
// => null -> null
```
<!-- /doctest -->

第一行用 `startsWith("[I@")` 判断，因为后面的哈希值每次运行都可能不同，不能写死。`null` 那行输出的是字符串 `null`，所以不会抛 `NullPointerException`。

**二维数组：`toString` 不够用**

<!-- doctest java/util/Arrays/Compare.java#to-string-2d -->
```java
int[][] grid = {{1, 2}, {3, 4}};
System.out.println("Arrays.toString(grid) 内层还是地址: " + Arrays.toString(grid).contains("[I@"));
// => Arrays.toString(grid) 内层还是地址: true
System.out.println("Arrays.deepToString(grid) -> " + Arrays.deepToString(grid));
// => Arrays.deepToString(grid) -> [[1, 2], [3, 4]]
```
<!-- /doctest -->

`Arrays.toString(grid)` 打印到内层就停了，内层数组还是地址；`Arrays.deepToString` 才递归到底。

## 版本兼容性

{{Compat java.util.Arrays#toString-int, java.util.Arrays#toString-byte, java.util.Arrays#toString-char, java.util.Arrays#toString-long, java.util.Arrays#toString-float, java.util.Arrays#toString-short, java.util.Arrays#toString-Object, java.util.Arrays#toString-double, java.util.Arrays#toString-boolean}}

## 参见

- {{Jref java.util.Arrays#deepToString}} —— 多维数组的递归打印
- {{Jref java.util.Arrays#equals}} —— 内容比较，同样不能用数组自带的 `equals`
- {{Jref java.util.Arrays#asList}} —— 把数组包装成 `List`，日志里直接打印也行
