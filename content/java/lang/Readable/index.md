---
title: Readable
compat: java.lang.Readable
---

# Readable

**`Readable`** 是「字符来源」的接口：它只规定一个方法 `read(CharBuffer)`，调用方传入一个 `CharBuffer`，实现类把字符放进这个缓冲区。

```java
public interface Readable
```

## 描述

`Readable` 表示一个字符源（source of characters）。`Readable` 中的字符通过 `CharBuffer` 提供给 `read` 方法的调用者：调用方准备好缓冲区，调用 `read(cb)`，实现类把读到的字符写入缓冲区，并返回本次写入的字符个数；读到末尾时返回 `-1`。

这个接口只有一个抽象方法 {{Jref java.lang.Readable#read}}，因此也是一个函数式接口，可以用 lambda 实现，但实际开发中更常见的是直接使用已有的实现：

| 实现类 | 说明 |
|---|---|
| `java.io.Reader` 及其子类（`StringReader`、`InputStreamReader`、`FileReader` 等） | 字符流读取的基类，实现了 `Readable`；`Reader.read(CharBuffer)` 会从流中读入字符并放入缓冲区 |
| `java.nio.CharBuffer` | 字符缓冲区本身也实现了 `Readable`，从当前 position 起读取字符到目标缓冲区 |
| 自定义类 | 只要实现 `read(CharBuffer)`，就能作为字符源被接受 `Readable` 参数的 API 使用 |

**`read` 的缓冲约定。** 传入的 `CharBuffer` 被当作仓库原样使用：方法只对缓冲区做 `put` 操作，**不会**替你 `flip()` 或 `rewind()`。所以读完以后，通常要自己调用 `buffer.flip()` 把位置切回 0，才能读取刚才写入的内容。同时，`read` 最多只能写入 `buffer.remaining()` 个字符，实现类应当尊重缓冲区的剩余空间。

**怎么实现。** 实现类需要读取 `cb.remaining()` 判断还有多少空间，把至多这么多字符放进 `cb`，返回实际放入的个数；源已经到达末尾时返回 `-1`。`cb` 为 `null` 时抛 `NullPointerException`，为只读缓冲区时抛 `ReadOnlyBufferException`，底层读取失败时抛受检异常 `IOException`。因为接口方法声明了 `IOException`，实现类可以抛出它，调用方也要处理。

## 示例

**通过 `Reader` 读取到 `CharBuffer`**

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

**自己实现 `Readable` 并分段读取**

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

**读到末尾与非法缓冲区**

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

{{Members java.lang.Readable}}

## 版本兼容性

{{Compat java.lang.Readable}}

{{MemberCompat java.lang.Readable}}

## 参见

- [`read()`](./read/index.md) —— 唯一的抽象方法：参数、返回值与异常
- [`Appendable`](../Appendable/index.md) —— 与之相对的「写入字符」接口，`CharBuffer` 同时实现了两者
- [`CharSequence`](../CharSequence/index.md) —— 可读的字符序列抽象
- [`Character`](../Character/index.md) —— 字符相关工具
- [`java.lang`](../index.md) —— 本包全部类型
