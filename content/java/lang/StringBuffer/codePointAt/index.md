---
title: codePointAt()
compat: java.lang.StringBuffer#codePointAt
---

# codePointAt()

```java
public int codePointAt(int index)
```

## 描述

`StringBuffer` 的 **`codePointAt`** 返回指定下标处的 Unicode 码点。下标指的是 `char` 值（Unicode 代码单元），范围是 `0` 到 `length() - 1`。

如果给定下标处的 `char` 是高代理（high-surrogate），并且下一个下标小于序列长度、其 `char` 是低代理（low-surrogate），则返回这一对代理对应的增补码点（补充字符的完整码点）；否则直接返回下标处的 `char` 值。也就是说，当 `index` 指向代理对的高代理时，返回的是完整码点；指向低代理时，返回的是低代理本身的数值。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要读取码点的 <code>char</code> 下标，范围是 <code>0</code> 到 <code>length() - 1</code>。</dd>
</dl>

## 返回值

返回 `int`：该位置的 Unicode 码点。普通 BMP 字符返回其 `char` 值；若该位置是合法代理对的高代理，返回合并后的增补码点（例如 `0x1F600`）。`index` 为负数或不小于 `length()` 时抛 `IndexOutOfBoundsException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= length()` | `IndexOutOfBoundsException`（实际抛出其子类 `StringIndexOutOfBoundsException`） |

## 示例

**普通字符、代理对与低代理位置**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Search.java#codePointAt-basic -->
```java
{
StringBuffer sb = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
System.out.println("length -> " + sb.length());
// => length -> 4
System.out.println("codePointAt(0) -> " + sb.codePointAt(0));
// => codePointAt(0) -> 65
System.out.println("codePointAt(1) -> " + Integer.toHexString(sb.codePointAt(1)).toUpperCase()
        + "（" + sb.codePointAt(1) + "）");
// => codePointAt(1) -> 1F600（128512）
System.out.println("codePointAt(2) -> 低代理 " + Integer.toHexString(sb.codePointAt(2)).toUpperCase());
// => codePointAt(2) -> 低代理 DE00
System.out.println("codePointAt(3) -> " + sb.codePointAt(3));
// => codePointAt(3) -> 66

}
```
<!-- /doctest -->

**越界访问抛异常**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Search.java#codePointAt-bounds -->
```java
{
StringBuffer sb = new StringBuffer("hi");
try {
    sb.codePointAt(-1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("负下标 -> " + ex.getClass().getName());
// => 负下标 -> java.lang.StringIndexOutOfBoundsException
}
try {
    sb.codePointAt(2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index == length -> " + ex.getClass().getSimpleName());
// => index == length -> StringIndexOutOfBoundsException
}

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#codePointAt}}

## 参见

- {{Jref java.lang.StringBuffer#codePointBefore}}：读取指定下标之前的码点
- {{Jref java.lang.StringBuffer#charAt}}：只读单个 `char`
- {{Jref java.lang.StringBuffer#appendCodePoint}}：按码点追加字符
- [`StringBuffer`](../index.md)：这个类型的全部成员
