---
title: delete()
compat: java.lang.StringBuffer#delete
---

# delete()

```java
public StringBuffer delete(int start, int end)
```

## 描述

`StringBuffer` 的 **`delete`** 删除当前序列中从 `start` 到 `end - 1` 的字符（左闭右开区间），把剩下的字符拼在一起。

删除的子串从 `start` 开始，延伸到下标 `end - 1` 的字符；如果 `end` 超出序列末尾（没有这样的字符），就删到序列末尾。`start` 等于 `end` 时不做任何改动。它返回**当前这个 `StringBuffer` 对象本身**，可以链式调用；只删一个字符也可以用 {{Jref java.lang.StringBuffer#deleteCharAt}}。

## 参数

<dl class="api-list">
<dt><code>start</code></dt>
<dd>要删除子串的起始下标（含），不能为负，不能大于 <code>length()</code>，也不能大于 <code>end</code>。</dd>
<dt><code>end</code></dt>
<dd>要删除子串的结束下标（不含）。大于 <code>length()</code> 时按 <code>length()</code> 处理。</dd>
</dl>

## 返回值

返回**当前这个 `StringBuffer` 对象本身**（`this`），而不是新建的缓冲区；删除后的内容直接反映在原对象上。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `start < 0`、`start > length()` 或 `start > end` | `StringIndexOutOfBoundsException` |

## 示例

**删除区间、空区间与超出末尾的 end**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#delete-basic -->
```java
{
StringBuffer sb = new StringBuffer("abcdef");
StringBuffer same = sb.delete(1, 4);
System.out.println("delete(1,4) -> " + sb);
// => delete(1,4) -> aef
System.out.println("返回原对象 -> " + (same == sb));
// => 返回原对象 -> true
StringBuffer sb2 = new StringBuffer("abcdef");
sb2.delete(3, 3);
System.out.println("delete(3,3) 空区间 -> " + sb2);
// => delete(3,3) 空区间 -> abcdef
sb2.delete(2, 100);
System.out.println("end 超过 length 自动截到末尾 -> " + sb2);
// => end 超过 length 自动截到末尾 -> ab

}
```
<!-- /doctest -->

**非法区间抛异常，失败时内容不变**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Edit.java#delete-invalid -->
```java
{
StringBuffer sb = new StringBuffer("abcdef");
try {
    sb.delete(4, 2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("start > end -> " + ex.getClass().getName());
// => start > end -> java.lang.StringIndexOutOfBoundsException
}
try {
    sb.delete(-1, 2);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("start < 0 -> " + ex.getClass().getSimpleName());
// => start < 0 -> StringIndexOutOfBoundsException
}
try {
    sb.delete(10, 12);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("start > length -> " + ex.getClass().getSimpleName());
// => start > length -> StringIndexOutOfBoundsException
}
System.out.println("失败后不变 -> " + sb);
// => 失败后不变 -> abcdef

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#delete}}

## 参见

- {{Jref java.lang.StringBuffer#deleteCharAt}}：只删除指定下标的一个 `char`
- {{Jref java.lang.StringBuffer#replace}}：用新字符串替换指定区间
- {{Jref java.lang.StringBuffer#insert}}：在指定位置插入内容
- [`StringBuffer`](../index.md)：这个类型的全部成员
