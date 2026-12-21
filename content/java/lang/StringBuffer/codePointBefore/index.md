---
title: codePointBefore()
compat: java.lang.StringBuffer#codePointBefore
---

# codePointBefore()

```java
public int codePointBefore(int index)
```

## 描述

`StringBuffer` 的 **`codePointBefore`** 返回指定下标**之前**那个字符的 Unicode 码点。下标指的是 `char` 值（Unicode 代码单元），合法范围是 `1` 到 `length()`。

如果 `index - 1` 处的 `char` 是低代理、`index - 2` 不小于 0 且 `index - 2` 处是高代理，则返回这个代理对对应的增补码点；如果 `index - 1` 处是未配对的低代理或高代理，则返回该代理值本身。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要返回码点的位置之后的下标：读取的是 <code>index - 1</code> 处的字符，因此不能小于 1，也不能大于 <code>length()</code>。</dd>
</dl>

## 返回值

返回 `int`：`index` 之前的 Unicode 码点。若前一个字符是合法代理对的低代理，返回合并后的增补码点；否则返回前一个 `char` 的数值。`index` 小于 1 或大于 `length()` 时抛 `IndexOutOfBoundsException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 1` 或 `index > length()` | `IndexOutOfBoundsException`（实际抛出其子类 `StringIndexOutOfBoundsException`） |

## 示例

**向前读取码点**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Search.java#codePointBefore-basic -->
```java
{
StringBuffer sb = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
System.out.println("codePointBefore(1) -> " + sb.codePointBefore(1));
// => codePointBefore(1) -> 65
System.out.println("codePointBefore(2) -> 高代理 " + Integer.toHexString(sb.codePointBefore(2)).toUpperCase());
// => codePointBefore(2) -> 高代理 D83D
System.out.println("codePointBefore(3) -> " + Integer.toHexString(sb.codePointBefore(3)).toUpperCase());
// => codePointBefore(3) -> 1F600
System.out.println("codePointBefore(4) -> " + sb.codePointBefore(4));
// => codePointBefore(4) -> 66

}
```
<!-- /doctest -->

**边界检查**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Search.java#codePointBefore-bounds -->
```java
{
StringBuffer sb = new StringBuffer("abc");
try {
    sb.codePointBefore(0);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index == 0 -> " + ex.getClass().getName());
// => index == 0 -> java.lang.StringIndexOutOfBoundsException
}
try {
    sb.codePointBefore(4);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index > length -> " + ex.getClass().getSimpleName());
// => index > length -> StringIndexOutOfBoundsException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#codePointBefore}}

## 参见

- {{Jref java.lang.StringBuffer#codePointAt}}：读取指定下标处的码点
- {{Jref java.lang.StringBuffer#charAt}}：读取单个 `char`
- [`StringBuffer`](../index.md)：这个类型的全部成员
