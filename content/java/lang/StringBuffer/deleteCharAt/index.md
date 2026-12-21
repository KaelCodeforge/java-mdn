---
title: deleteCharAt()
compat: java.lang.StringBuffer#deleteCharAt
---

# deleteCharAt()

```java
public StringBuffer deleteCharAt(int index)
```

## 描述

`StringBuffer` 的 **`deleteCharAt`** 删除序列中指定位置的 `char`，序列长度相应减少 1。

它删除的是**一个 `char`**（一个 UTF-16 代码单元），不是「一个字」。如果该位置是增补字符（由高、低两个代理组成），本方法只会删掉其中一个代理，留下孤立的另一个；要完整删除一个增补字符，先用 `Character.charCount(sb.codePointAt(index))` 算出它占几个 `char`（官方表述为 `Character.charCount(thisSequence.codePointAt(index))`，其中 `thisSequence` 即本序列），再调用 {{Jref java.lang.StringBuffer#delete}} 删除 `[index, index + charCount)`。

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要删除的 <code>char</code> 的下标，范围是 <code>0</code> 到 <code>length() - 1</code>。</dd>
</dl>

## 返回值

返回**当前这个 `StringBuffer` 对象本身**（`this`），而不是新建的缓冲区；删除后的内容直接反映在原对象上。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index < 0` 或 `index >= length()` | `StringIndexOutOfBoundsException` |

## 示例

**删除单个字符**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#deleteCharAt-basic -->
```java
{
StringBuffer sb = new StringBuffer("hello");
StringBuffer same = sb.deleteCharAt(1);
System.out.println("deleteCharAt(1) -> " + sb);
// => deleteCharAt(1) -> hllo
System.out.println("返回原对象 -> " + (same == sb));
// => 返回原对象 -> true
sb.deleteCharAt(sb.length() - 1);
System.out.println("删掉最后一个 -> " + sb);
// => 删掉最后一个 -> hll

}
```
<!-- /doctest -->

**删除增补字符的半个代理**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#deleteCharAt-surrogate -->
```java
{
StringBuffer sb = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
System.out.println("初始 length -> " + sb.length());
// => 初始 length -> 4
sb.deleteCharAt(1);
System.out.println("删掉高代理后 length -> " + sb.length()
        + "，剩下的是孤立低代理 -> " + (sb.charAt(1) == '\uDE00'));
// => 删掉高代理后 length -> 3，剩下的是孤立低代理 -> true
StringBuffer whole = new StringBuffer("A").appendCodePoint(0x1F600).append("B");
int index = 1;
int count = Character.charCount(whole.codePointAt(index));
whole.delete(index, index + count);
System.out.println("按 Character.charCount 删整个字符 -> " + whole + "，length " + whole.length());
// => 按 Character.charCount 删整个字符 -> AB，length 2

}
```
<!-- /doctest -->

**越界检查**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#deleteCharAt-invalid -->
```java
{
StringBuffer sb = new StringBuffer("ab");
try {
    sb.deleteCharAt(2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index == length -> " + ex.getClass().getName());
// => index == length -> java.lang.StringIndexOutOfBoundsException
}
try {
    sb.deleteCharAt(-1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("index < 0 -> " + ex.getClass().getSimpleName());
// => index < 0 -> StringIndexOutOfBoundsException
}
System.out.println("不变 -> " + sb);
// => 不变 -> ab

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#deleteCharAt}}

## 参见

- {{Jref java.lang.StringBuffer#delete}}：按区间删除，可一次删掉完整增补字符
- {{Jref java.lang.StringBuffer#setCharAt}}：替换而不是删除指定位置的字符
- {{Jref java.lang.StringBuffer#charAt}}：查看指定位置的 `char`
- [`StringBuffer`](../index.md)：这个类型的全部成员
