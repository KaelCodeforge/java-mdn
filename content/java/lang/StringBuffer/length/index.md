---
title: length()
compat: java.lang.StringBuffer#length
---

# length()

```java
public int length()
```

## 描述

`StringBuffer` 的 **`length`** 返回当前字符序列的长度，也就是字符的个数（按 UTF-16 代码单元计）。

长度随 `append`、`insert`、`delete`、`replace`、`setLength` 等操作变化：每次追加或插入增加相应字符数，删除则减少。缓冲区内部另有 `capacity()` 表示存储空间大小，`length()` 永远不超过当前容量。

## 返回值

返回 `int`：当前字符序列的长度，空序列返回 `0`。增补字符（如 emoji）由一对代理 `char` 表示，在这两个 `char` 上按 2 计数。

## 示例

**追加、删除后的长度**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#length-basic -->
```java
{
StringBuffer sb = new StringBuffer();
System.out.println("空 -> " + sb.length());
// => 空 -> 0
sb.append("hello");
System.out.println("append hello -> " + sb.length());
// => append hello -> 5
sb.appendCodePoint(0x1F600);
System.out.println("追加一个增补字符 -> " + sb.length());
// => 追加一个增补字符 -> 7
sb.delete(0, 5);
System.out.println("delete(0,5) 后 -> " + sb.length());
// => delete(0,5) 后 -> 2

}
```
<!-- /doctest -->

**长度与容量不是一回事**

<!-- doctest java/lang/StringBuffer/StringBufferJob042Core.java#length-vs-capacity -->
```java
{
StringBuffer sb = new StringBuffer(100);
System.out.println("capacity 100、尚未写入 -> length " + sb.length() + "，capacity " + sb.capacity());
// => capacity 100、尚未写入 -> length 0，capacity 100
sb.append("abc");
System.out.println("写入 3 个字符 -> length " + sb.length() + "，capacity " + sb.capacity());
// => 写入 3 个字符 -> length 3，capacity 100

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.StringBuffer#length}}

## 参见

- {{Jref java.lang.StringBuffer#capacity}}：内部存储容量
- {{Jref java.lang.StringBuffer#setLength}}：直接修改当前长度
- {{Jref java.lang.StringBuffer#charAt}}：按长度范围访问下标
- [`StringBuffer`](../index.md)：这个类型的全部成员
