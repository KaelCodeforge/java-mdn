---
title: in
compat: java.lang.System#in
---

# in

```java
public static final InputStream in
```

## 描述

`System` 的 **`in`** 字段是“标准”输入流。这个流已经打开，可以直接从中读取输入数据。它通常对应键盘输入，或宿主环境、用户指定的其他输入源。

## 字段值

类型为 `InputStream`。它被声明为 `static final`，引用本身不能再被赋值；但可以通过 `System.setIn` 重新指定标准输入流。默认情况下它指向虚拟机启动时的标准输入。

## 示例

下面的示例临时用内存中的字节数组替换标准输入，读取一个字节后恢复原来的流：

<!-- doctest java/lang/System/SystemJob038Examples.java#in-basic -->
```java
System.out.println("System.in 非 null -> " + (System.in != null));
// => System.in 非 null -> true
System.out.println("System.in 是 InputStream -> " + (System.in instanceof InputStream));
// => System.in 是 InputStream -> true
InputStream savedIn = System.in;
int firstByte;
try {
    System.setIn(new ByteArrayInputStream(new byte[] {'h', 'i'}));
    firstByte = System.in.read();
} finally {
    System.setIn(savedIn);
}
System.out.println("重定向后读取第一个字节 -> " + firstByte);
// => 重定向后读取第一个字节 -> 104
System.out.println("标准输入流已恢复 -> " + (System.in == savedIn));
// => 标准输入流已恢复 -> true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#in}}

## 参见

- {{Jref java.lang.System#out}}：标准输出流
- {{Jref java.lang.System#err}}：标准错误输出流
- {{Jref java.lang.System#setIn}}：重新指定标准输入流
- [`System`](../index.md)：这个类型的全部成员
