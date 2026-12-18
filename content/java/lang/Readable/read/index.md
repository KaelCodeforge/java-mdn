---
title: read()
compat: java.lang.Readable#read
---

# read()

```java
public abstract int read(java.nio.CharBuffer buffer)
```

## 描述

`Readable` 的唯一抽象方法：尝试把字符读入指定的字符缓冲区 `buffer`，返回实际加入缓冲区的 `char` 个数；如果字符源已经到达末尾，返回 `-1`。

读写边界约定：

- 最多只写入 `buffer.remaining()` 个字符，`buffer.position()` 按实际写入的个数向后推进，`limit()` 不变。
- 方法**不会**对缓冲区执行 `flip()` 或 `rewind()`。刚读完时直接 `toString()` 看到的是剩余空间，需要先 `buffer.flip()` 再读取。

## 参数

<dl class="api-list">
<dt><code>buffer</code></dt>
<dd>接收字符的目标缓冲区。它被原样当作字符仓库使用：方法只通过 <code>put</code> 操作修改它。不能为 <code>null</code>，也不能是只读缓冲区。</dd>
</dl>

## 返回值

返回本次**加入缓冲区的 `char` 值个数**（`int`）；如果这个字符源已经到达末尾、没有更多字符可读，则返回 `-1`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 发生 I/O 错误 | `IOException`（实现类声明；`StringReader` 等内存实现不会真正抛出） |
| `buffer` 为 `null` | `NullPointerException` |
| `buffer` 是只读缓冲区 | `java.nio.ReadOnlyBufferException` |

## 示例

**从 `StringReader` 读取**

<!-- doctest java/lang/Readable/ReadableBasics.java#read-string-reader -->
```java
Readable readable = new StringReader("hello");
CharBuffer buffer = CharBuffer.allocate(5);
int count = readable.read(buffer);
System.out.println("首次 read 返回 -> " + count);
// => 首次 read 返回 -> 5
System.out.println("position -> " + buffer.position() + ", limit -> " + buffer.limit());
// => position -> 5, limit -> 5
buffer.flip();
System.out.println("读到的内容 -> " + buffer.toString());
// => 读到的内容 -> hello
```
<!-- /doctest -->

**自定义实现：按缓冲区剩余空间分段读取**

<!-- doctest java/lang/Readable/ReadableBasics.java#read-own-implementation -->
```java
Readable source = new CharArrayReadable("abcdef");
CharBuffer small = CharBuffer.allocate(2);
System.out.println("分段读取 -> " + source.read(small));
// => 分段读取 -> 2
small.flip();
System.out.println("第一段 -> " + small);
// => 第一段 -> ab
small.clear();
System.out.println("分段读取 -> " + source.read(small));
// => 分段读取 -> 2
small.flip();
System.out.println("第二段 -> " + small);
// => 第二段 -> cd
small.clear();
System.out.println("分段读取 -> " + source.read(small));
// => 分段读取 -> 2
small.flip();
System.out.println("第三段 -> " + small);
// => 第三段 -> ef
small.clear();
System.out.println("读到末尾 -> " + source.read(small));
// => 读到末尾 -> -1
```
<!-- /doctest -->

**读到末尾返回 `-1`**

<!-- doctest java/lang/Readable/ReadableBasics.java#read-at-end -->
```java
Readable empty = new StringReader("");
CharBuffer cb = CharBuffer.allocate(4);
System.out.println("空源的返回值 -> " + empty.read(cb));
// => 空源的返回值 -> -1
System.out.println("position 保持不变 -> " + cb.position());
// => position 保持不变 -> 0
```
<!-- /doctest -->

**传入 `null` 缓冲区**

<!-- doctest java/lang/Readable/ReadableBasics.java#read-null-buffer -->
```java
Readable r = new StringReader("abc");
try {
    r.read(null);
} catch (NullPointerException e) {
    System.out.println("传给 read 的 buffer 为 null -> NullPointerException");
// => 传给 read 的 buffer 为 null -> NullPointerException
}
```
<!-- /doctest -->

**传入只读缓冲区**

<!-- doctest java/lang/Readable/ReadableBasics.java#read-only-buffer -->
```java
CharBuffer readOnly = CharBuffer.wrap(new char[] {'a', 'b', 'c'}).asReadOnlyBuffer();
try {
    new StringReader("xyz").read(readOnly);
} catch (java.nio.ReadOnlyBufferException e) {
    System.out.println("只读 buffer -> " + e.getClass().getName());
// => 只读 buffer -> java.nio.ReadOnlyBufferException
}
```
<!-- /doctest -->

**`Reader.read(CharBuffer)` 复用同一约定**

<!-- doctest java/lang/Readable/ReadableBasics.java#read-via-reader -->
```java
java.io.Reader reader = new StringReader("abc");
CharBuffer dst = CharBuffer.allocate(8);
int n = reader.read(dst);
dst.flip();
System.out.println("Reader.read 返回 -> " + n + "，内容 -> " + dst);
// => Reader.read 返回 -> 3，内容 -> abc
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Readable#read}}

## 参见

- [`Readable`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Appendable#append}} —— 对应的写入方向
- {{Jref java.lang.String#length}} —— 字符数量的相关概念
