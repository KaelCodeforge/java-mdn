---
title: charAt()
compat: java.lang.StringBuffer#charAt
---

# charAt()

```java
public char charAt(int index)
```

## 描述

`StringBuffer` 的 **`charAt`** 返回序列中指定下标处的 `char` 值。下标从 `0` 开始，依次递增，合法范围是 `0` 到 `length() - 1`，和访问数组下标的方式一样。

它按 UTF-16 代码单元取值：如果该位置是代理项（surrogate），返回的就是那个代理 `char`，而不是完整的 Unicode 字符。要按 Unicode 码点访问，见 {{Jref java.lang.StringBuffer#codePointAt}}。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要读取的字符下标，必须大于等于 <code>0</code> 且小于 <code>length()</code>。</dd>
</dl>

## 返回值

返回指定下标处的 UTF-16 代码单元，类型是 `char`。如果在高代理位置返回高代理值、在低代理位置返回低代理值，两个 `char` 合起来才是完整的增补字符。`index` 为负数或不小于 `length()` 时抛 `IndexOutOfBoundsException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= length()` | `IndexOutOfBoundsException`（实际抛出其子类 `StringIndexOutOfBoundsException`） |

## 示例

**读取普通字符与代理项**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#charAt-basic -->
```java
{
StringBuffer sb = new StringBuffer("hello");
System.out.println("charAt(0) -> " + sb.charAt(0));
// => charAt(0) -> h
System.out.println("charAt(4) -> " + sb.charAt(4));
// => charAt(4) -> o
StringBuffer emoji = new StringBuffer("A").appendCodePoint(0x1F600);
System.out.println("length -> " + emoji.length());
// => length -> 3
System.out.println("charAt(1) 是高代理 -> " + Integer.toHexString(emoji.charAt(1)).toUpperCase());
// => charAt(1) 是高代理 -> D83D
System.out.println("charAt(2) 是低代理 -> " + Integer.toHexString(emoji.charAt(2)).toUpperCase());
// => charAt(2) 是低代理 -> DE00

}
```
<!-- /doctest -->

**越界访问抛异常**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#charAt-bounds -->
```java
{
StringBuffer sb = new StringBuffer("hi");
try {
    sb.charAt(2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("charAt(length) -> " + ex.getClass().getName());
// => charAt(length) -> java.lang.StringIndexOutOfBoundsException
}
try {
    sb.charAt(-1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("charAt(-1) -> " + ex.getClass().getSimpleName());
// => charAt(-1) -> StringIndexOutOfBoundsException
}
StringBuffer empty = new StringBuffer();
try {
    empty.charAt(0);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("空缓冲 charAt(0) -> " + ex.getClass().getSimpleName());
// => 空缓冲 charAt(0) -> StringIndexOutOfBoundsException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#charAt}}

## 参见

- {{Jref java.lang.StringBuffer#codePointAt}}：按 Unicode 码点读取字符
- {{Jref java.lang.StringBuffer#setCharAt}}：修改指定下标的字符
- {{Jref java.lang.StringBuffer#length}}：下标的合法上界
- [`StringBuffer`](../index.md)：这个类型的全部成员
