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

`Throwable` 的 **`printStackTrace`** 方法把这个异常及其栈回溯打印成文本：三个重载分别输出到标准错误流（即字段 `System.err` 的值）、指定的 `PrintStream` 或指定的 `PrintWriter`。

输出的第一行是本对象 {{Jref java.lang.Throwable#toString}} 的结果，后面的行是之前由 {{Jref java.lang.Throwable#fillInStackTrace}} 记录下来的栈帧信息，每行形如 `at MyClass.mash(MyClass.java:9)`；具体格式取决于实现，但通常如此。栈帧包含在创建异常时（或调用 `fillInStackTrace` 时）记录的调用序列。官方给出的典型输出形如：

```text
java.lang.NullPointerException
	at MyClass.mash(MyClass.java:9)
	at MyClass.crunch(MyClass.java:6)
	at MyClass.main(MyClass.java:3)
```

这是 `main` 调用 `crunch(null)`、`crunch` 再调用 `mash(a)`、`mash` 访问 `b[0]` 时抛出空指针异常所打印的结果。

如果异常有已初始化的非空原因（cause），回溯里一般会带出原因的栈回溯，以 `Caused by: ` 开头。回溯中可能出现包含 `...` 的行：`... n more` 表示该异常栈回溯的剩余部分与引起它的「外层」异常栈回溯底部的 `n` 个栈帧相同；当包装异常是从捕获原因异常的同一个方法中抛出时，这种缩写能大幅缩短输出。官方给出的典型输出形如：

```text
// 调用 e.printStackTrace() 的典型输出
HighLevelException: MidLevelException: LowLevelException
	at Junk.a(Junk.java:13)
	at Junk.main(Junk.java:4)
Caused by: MidLevelException: LowLevelException
	at Junk.c(Junk.java:23)
	at Junk.b(Junk.java:17)
	at Junk.a(Junk.java:11)
	... 1 more
Caused by: LowLevelException
	at Junk.e(Junk.java:30)
	at Junk.d(Junk.java:27)
	at Junk.c(Junk.java:21)
	... 3 more
```

与 `try`-with-resources 语句配合使用的**被抑制的异常**（suppressed exceptions），凡是因交付另一个异常而被抑制的异常，都会打印在该异常的栈回溯下面。被抑制的异常同样以 `Suppressed: ` 开头，并且与 `Caused by:` 不同，它比所属的“包含异常”多缩进一级；`... n more` 记法也用于被抑制的异常。一个异常可以同时带有一个原因和一个或多个被抑制的异常，被抑制的异常也可以有自己的 `Caused by: ` 原因。例如：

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
