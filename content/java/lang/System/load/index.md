---
title: load()
compat: java.lang.System#load
---

# load()

```java
public static void load(String filename)
```

## 描述

`System` 的 **`load(String filename)`** 加载由 `filename` 参数指定的本地库。`filename` 必须是绝对路径名。

如果去掉平台相关的库前缀、路径和文件扩展名之后，`filename` 表示的是一个名为 L 的库，并且名为 L 的本地库已经与虚拟机**静态链接**，那么虚拟机会调用该库导出的 `JNI_OnLoad_L` 函数，而不会尝试加载动态库；这种情况下与参数匹配的文件不必存在于文件系统中。更多细节参见 JNI 规范。

否则，`filename` 会按与实现相关的方式映射到某个本地库映像。`System.load(name)` 等价于 `Runtime.getRuntime().load(name)`。

## 参数

<dl class="api-list">
<dt><code>filename</code></dt>
<dd>要加载的本地库文件的绝对路径名，不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它的 `checkLink` 方法不允许加载该动态库 | `SecurityException` |
| `filename` 不是绝对路径名；或者本地库未与虚拟机静态链接，且宿主系统无法把该文件映射为本地库映像（例如文件不存在） | `UnsatisfiedLinkError` |
| `filename` 为 `null` | `NullPointerException` |

## 示例

以下示例只演示错误路径，不真正加载存在的本地库：

<!-- doctest java/lang/System/SystemJob038Examples.java#load-errors -->
```java
try {
    System.load("/no/such/directory/libjob038.dylib");
} catch (UnsatisfiedLinkError e) {
    System.out.println("不存在的绝对路径 -> UnsatisfiedLinkError");
// => 不存在的绝对路径 -> UnsatisfiedLinkError
}
try {
    System.load("relative/libjob038.dylib");
} catch (UnsatisfiedLinkError e) {
    System.out.println("相对路径 -> UnsatisfiedLinkError");
// => 相对路径 -> UnsatisfiedLinkError
}
try {
    System.load(null);
} catch (NullPointerException e) {
    System.out.println("filename 为 null -> NullPointerException");
// => filename 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#load}}

## 参见

- {{Jref java.lang.System#loadLibrary}}：按库名加载（不含路径和扩展名）
- {{Jref java.lang.System#mapLibraryName}}：把库名映射为平台相关的文件名
- {{Jref java.lang.Runtime#load}}：转发的目标方法
- {{Jref java.lang.ClassLoader#findLibrary}}：类加载器定位本地库的钩子
- [`System`](../index.md)：这个类型的全部成员
