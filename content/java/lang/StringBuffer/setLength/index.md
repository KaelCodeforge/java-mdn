---
title: setLength()
compat: java.lang.StringBuffer#setLength
---

# setLength()

```java
public void setLength(int newLength)
```

## 描述

`StringBuffer` 的 **`setLength`** 直接把字符序列的长度设为 `newLength`：变短就截断，变长就用空字符（`'\u0000'`）补齐。

具体规则：对每个满足 `0 <= k < newLength` 的下标 `k`，如果 `k` 小于旧长度，新序列下标 `k` 的字符与旧序列相同；否则该字符是空字符 `'\u0000'`。因此 `newLength` 小于当前长度时只保留前 `newLength` 个字符；大于等于当前长度时追加足够多的 `'\u0000'` 使长度达到 `newLength`。`newLength` 必须大于等于 0。

## 参数

<dl class="api-list">
<dt><code>newLength</code></dt>
<dd>新的字符序列长度，必须大于等于 <code>0</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `newLength < 0` | `IndexOutOfBoundsException`（实际抛出其子类 `StringIndexOutOfBoundsException`） |

## 示例

**截断与用空字符补齐**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#setLength-basic -->
```java
{
StringBuffer sb = new StringBuffer("hello");
sb.setLength(3);
System.out.println("setLength(3) -> " + sb + "，length " + sb.length());
// => setLength(3) -> hel，length 3
sb.setLength(5);
System.out.println("setLength(5) 后 length -> " + sb.length());
// => setLength(5) 后 length -> 5
System.out.println("补出来的字符码 -> " + (int) sb.charAt(3) + ", " + (int) sb.charAt(4));
// => 补出来的字符码 -> 0, 0
System.out.println("内容是否以 NUL 补齐 -> " + (sb.charAt(3) == '\0'));
// => 内容是否以 NUL 补齐 -> true

}
```
<!-- /doctest -->

**负数长度抛异常**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#setLength-invalid -->
```java
{
StringBuffer sb = new StringBuffer("abc");
try {
    sb.setLength(-1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("负数 -> " + ex.getClass().getName());
// => 负数 -> java.lang.StringIndexOutOfBoundsException
}
System.out.println("失败后不变 -> " + sb + "，length " + sb.length());
// => 失败后不变 -> abc，length 3

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#setLength}}

## 参见

- {{Jref java.lang.StringBuffer#length}}：查看当前长度
- {{Jref java.lang.StringBuffer#delete}}：按区间删除
- {{Jref java.lang.StringBuffer#ensureCapacity}}：提前保证容量
- [`StringBuffer`](../index.md)：这个类型的全部成员
