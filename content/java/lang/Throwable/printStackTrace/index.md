---
title: printStackTrace()
compat: java.lang.Throwable#printStackTrace
---

# printStackTrace()

```java
public void printStackTrace()
public void printStackTrace(java.io.PrintStream printStream)
public void printStackTrace(java.io.PrintWriter value)
```

## 描述

`Throwable` 的 **`printStackTrace`** 方法把这个异常及其栈回溯打印成文本：三个重载分别输出到标准错误流 `System.err`、指定的 `PrintStream` 或指定的 `PrintWriter`。

输出的第一行是本对象 {{Jref java.lang.Throwable#toString}} 的结果，后面的行是之前由 {{Jref java.lang.Throwable#fillInStackTrace}} 记录下来的栈帧信息，每行形如 `at MyClass.mash(MyClass.java:9)`；具体格式取决于实现，但通常如此。栈帧包含在创建异常时（或调用 `fillInStackTrace` 时）记录的调用序列。

如果异常有已初始化的非空原因，回溯里一般会带出原因的栈回溯，以 `Caused by: ` 开头；原因与被包装异常共享的底部栈帧用 `... n more` 省略。同理，被抑制的异常打印在所属异常的回溯下面，以 `Suppressed: ` 开头，并比所属异常多缩进一级；被抑制的异常也可以有自己的 `Caused by: ` 原因。例如：

```text
java.lang.Throwable: Main block
        at Foo3.main(Foo3.java:7)
        Suppressed: Resource$CloseFailException: Resource ID = 2
                at Resource.close(Resource.java:26)
                at Foo3.main(Foo3.java:5)
        Caused by: java.lang.IllegalStateException: I did it
                at Foo3.main(Foo3.java:8)
```

## 参数

<dl class="api-list">
<dt><code>printStream</code></dt>
<dd>接收输出的 <code>PrintStream</code>。</dd>
<dt><code>value</code></dt>
<dd>接收输出的 <code>PrintWriter</code>。</dd>
</dl>

## 返回值

没有返回值。

## 示例

**打印到 System.err**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#printStackTrace-noarg -->
```java
PrintStream savedErr = System.err;
ByteArrayOutputStream errBuf = new ByteArrayOutputStream();
System.setErr(new PrintStream(errBuf, true, "UTF-8"));
try {
    new Throwable("写入标准错误").printStackTrace();
} finally {
    System.setErr(savedErr);
}
String errText = errBuf.toString("UTF-8");
System.out.println("首行: " + errText.substring(0, errText.indexOf('\n')));
// => 首行: java.lang.Throwable: 写入标准错误
System.out.println("第二行以 at 开头: " + errText.split("\n")[1].startsWith("\tat "));
// => 第二行以 at 开头: true
```
<!-- /doctest -->

**打印到 PrintStream**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#printStackTrace-printstream -->
```java
ByteArrayOutputStream streamBuf = new ByteArrayOutputStream();
new IllegalStateException("打印到流").printStackTrace(new PrintStream(streamBuf, true, "UTF-8"));
String streamText = streamBuf.toString("UTF-8");
System.out.println("首行: " + streamText.substring(0, streamText.indexOf('\n')));
// => 首行: java.lang.IllegalStateException: 打印到流
```
<!-- /doctest -->

**打印到 PrintWriter**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#printStackTrace-printwriter -->
```java
StringWriter writer = new StringWriter();
new Throwable("打印到 Writer").printStackTrace(new PrintWriter(writer));
String writerText = writer.toString();
System.out.println("首行: " + writerText.substring(0, writerText.indexOf('\n')));
// => 首行: java.lang.Throwable: 打印到 Writer
```
<!-- /doctest -->

**同时带出原因与被抑制的异常**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#printStackTrace-cause-and-suppressed -->
```java
class ResourceRich implements AutoCloseable {
    @Override
    public void close() {
        throw new IllegalStateException("关闭时出错");
    }
}
ByteArrayOutputStream richBuf = new ByteArrayOutputStream();
try {
    try (ResourceRich resource = new ResourceRich()) {
        throw new IllegalArgumentException("处理时出错");
    }
} catch (IllegalArgumentException e) {
    e.initCause(new UnsupportedOperationException("根本原因"));
    e.printStackTrace(new PrintStream(richBuf, true, "UTF-8"));
}
String richText = richBuf.toString("UTF-8");
System.out.println("包含 Suppressed: " + richText.contains("Suppressed: java.lang.IllegalStateException: 关闭时出错"));
// => 包含 Suppressed: true
System.out.println("包含 Caused by: " + richText.contains("Caused by: java.lang.UnsupportedOperationException: 根本原因"));
// => 包含 Caused by: true
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Throwable#printStackTrace, java.lang.Throwable#printStackTrace-PrintStream, java.lang.Throwable#printStackTrace-PrintWriter}}

## 参见

- {{Jref java.lang.Throwable#getStackTrace}} —— 以结构化数组取得同一份栈信息
- {{Jref java.lang.Throwable#toString}} —— 要打印的第一行
- {{Jref java.lang.Throwable#getCause}} —— 打印 `Caused by:` 依据的原因
- {{Jref java.lang.Throwable#getSuppressed}} —— 打印 `Suppressed:` 依据的抑制异常
- [`Throwable`](../index.md) —— 这个类型的全部成员
