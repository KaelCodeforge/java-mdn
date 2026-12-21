---
title: getChars()
compat: java.lang.String#getChars
---

# getChars()

```java
public void getChars(int sourceBegin, int sourceEnd, char[] destination, int destinationBegin)
```

## 描述

`String` 的 **`getChars()`** 方法把字符串中的一段字符复制到调用方提供的 `char` 数组里，不用为整串分配数组。

官方定义：把本字符串中的字符复制到目标字符数组中。第一个被复制的字符位于下标 `sourceBegin`，最后一个被复制的字符位于下标 `sourceEnd - 1`（因此共复制 `sourceEnd - sourceBegin` 个字符）。这些字符被复制到 `destination` 的子数组中，从下标 `destinationBegin` 开始，到下标 `destinationBegin + (sourceEnd - sourceBegin) - 1` 结束。

## 参数

<dl class="api-list">
<dt><code>sourceBegin</code></dt>
<dd>源字符串起始下标（含），从 0 开始。</dd>
<dt><code>sourceEnd</code></dt>
<dd>源字符串结束下标（不含），最大值 <code>length()</code>。区间是左闭右开的 <code>[sourceBegin, sourceEnd)</code>。</dd>
<dt><code>destination</code></dt>
<dd>目标字符数组，不能为 <code>null</code>；已有内容会被覆盖，不会被清空。</dd>
<dt><code>destinationBegin</code></dt>
<dd>写入 <code>destination</code> 的起始下标；必须满足 <code>destinationBegin + (sourceEnd - sourceBegin) &lt;= destination.length</code>。</dd>
</dl>

结果写在 `destination` 里，复制的元素个数恒为 `sourceEnd - sourceBegin`。`getChars` 按 UTF-16 代码单元逐个搬，不做任何编码转换，也不修改字符串本身（`String` 不可变）。下标和 `length()` 是同一套单位：代理对（emoji、生僻字）占两个元素，从中间切开会得到半个代理对。

异常分两类：源端越界（`sourceBegin < 0`、`sourceEnd > length()`、`sourceBegin > sourceEnd`）抛 `StringIndexOutOfBoundsException`；目标端放不下（空间不够或 `destinationBegin < 0`）抛 `ArrayIndexOutOfBoundsException`。

官方 javadoc 将异常统一记为抛出 `IndexOutOfBoundsException`，满足以下任一条件即会抛出：

- `sourceBegin` 为负；
- `sourceBegin` 大于 `sourceEnd`；
- `sourceEnd` 大于本字符串的长度；
- `destinationBegin` 为负；
- `destinationBegin + (sourceEnd - sourceBegin)` 大于 `destination.length`。

与相近方法的区别：

| 方法 | 取多少 | 是否新建数组 | 典型场景 |
|---|---|---|---|
| `getChars(...)` | 指定区间 | 否，复用调用方数组 | 循环里反复用同一块缓冲区 |
| {{Jref java.lang.String#toCharArray}} | 整串 | 是 | 一次性拿到全部字符 |
| {{Jref java.lang.String#charAt}} | 单个 | 否 | 只取一两个字符 |

## 返回值

没有返回值。

## 示例

**拷到数组开头与指定偏移**

第二段先把 `pad` 填成 `_`，再把 `s[1..3)` 写到 `pad[2..4)`，未覆盖的位置保持原值：

<!-- doctest java/lang/String/StaticFactory.java#getChars-basic -->
```java
String s3 = "中文abc";
char[] copy = new char[s3.length()];
s3.getChars(0, s3.length(), copy, 0);
System.out.println("全量复制     -> " + Arrays.toString(copy));
// => 全量复制     -> [中, 文, a, b, c]
char[] pad = new char[5];
Arrays.fill(pad, '_');
s3.getChars(1, 3, pad, 2);
System.out.println("destinationBegin=2   -> " + Arrays.toString(pad));
// => destinationBegin=2   -> [_, _, 文, a, _]
```
<!-- /doctest -->

**越界异常**

<!-- doctest java/lang/String/StaticFactory.java#getChars-bounds -->
```java
String s4 = "hello";
char[] ok = new char[5];
try { s4.getChars(0, 3, new char[2], 0); } catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("destination 太短     -> ArrayIndexOutOfBoundsException");
// => destination 太短     -> ArrayIndexOutOfBoundsException
}
try { s4.getChars(-1, 3, ok, 0); } catch (StringIndexOutOfBoundsException e) {
    System.out.println("sourceBegin<0   -> StringIndexOutOfBoundsException");
// => sourceBegin<0   -> StringIndexOutOfBoundsException
}
try { s4.getChars(0, 99, ok, 0); } catch (StringIndexOutOfBoundsException e) {
    System.out.println("sourceEnd 越界  -> StringIndexOutOfBoundsException");
// => sourceEnd 越界  -> StringIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.String#getChars}}

## 参见

- {{Jref java.lang.String#toCharArray}} —— 复制整串，返回新数组
- {{Jref java.lang.String#String-char-int-int}} —— 反方向：从数组区间构造字符串
