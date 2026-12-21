---
title: load()
compat: java.lang.Runtime#load
---

# load()

```java
public void load(String filename)
```

## 描述

`Runtime` 的 **`load(String)`** 按文件路径加载指定的本地库，`filename` 必须是**绝对路径**。

例如 `Runtime.getRuntime().load("/home/avh/lib/libX11.so");`。如果去掉平台相关的库前缀、路径和扩展名后，得到的库名（比如 `L`）对应的本地库已经静态链接进虚拟机，则会调用该库导出的 `JNI_OnLoad_L` 函数，而不是尝试动态加载，此时磁盘上甚至不必存在匹配该参数的文件。

否则，`filename` 会以与实现相关的方式映射到本机库映像。加载前若存在安全管理器，会以其 `checkLink` 方法检查 `filename`。本方法与 {{Jref java.lang.Runtime#loadLibrary}} 类似，但接受的是完整文件名而不是库名，因此可以加载任意本地代码文件。`System.load(String)` 是调用本方法的常规便捷方式。

## 参数

<dl class="api-list">
<dt><code>filename</code></dt>
<dd>要加载的本地库文件的绝对路径。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它的 `checkLink` 方法不允许加载指定的动态库 | `SecurityException` |
| `filename` 不是绝对路径；本地库未静态链接进虚拟机；或宿主系统无法把该库映射为本地库映像（例如文件不存在） | `UnsatisfiedLinkError` |
| `filename` 为 `null` | `NullPointerException` |

## 示例

**相对路径与 null 参数**

<!-- doctest java/lang/Runtime/RuntimeJob056.java#load-relative -->
```java
Runtime loadRuntime = Runtime.getRuntime();
try {
    loadRuntime.load("lib/job056.so");
} catch (UnsatisfiedLinkError e) {
    System.out.println("相对路径 -> " + e.getClass().getSimpleName() + "：" + e.getMessage());
// => 相对路径 -> UnsatisfiedLinkError：Expecting an absolute path of the library: lib/job056.so
}
try {
    loadRuntime.load(null);
} catch (NullPointerException e) {
    System.out.println("filename 为 null -> " + e.getClass().getSimpleName());
// => filename 为 null -> NullPointerException
}
```
<!-- /doctest -->

**绝对路径但库不存在**

<!-- doctest java/lang/Runtime/RuntimeJob056.java#load-absolute-missing -->
```java
try {
    Runtime.getRuntime().load("/no/such/dir/libjob056.so");
} catch (UnsatisfiedLinkError e) {
    System.out.println("绝对路径但库不存在 -> " + e.getClass().getSimpleName());
// => 绝对路径但库不存在 -> UnsatisfiedLinkError
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#load}}

## 参见

- {{Jref java.lang.Runtime#loadLibrary}}：按库名而不是完整路径加载
- {{Jref java.lang.Runtime#getRuntime}}：获取当前运行时对象
- [`Runtime`](../index.md)：这个类型的全部成员
