---
title: loadLibrary()
compat: java.lang.Runtime#loadLibrary
---

# loadLibrary()

```java
public void loadLibrary(String libraryName)
```

## 描述

`Runtime` 的 **`loadLibrary(String)`** 按库名加载本地库，`libname` 不能包含平台相关的库前缀、文件扩展名或路径。

如果名为 `libname` 的本地库已经静态链接进虚拟机，则会调用该库导出的 `JNI_OnLoad_libname` 函数；否则会从系统库位置加载 `libname`，并以与实现相关的方式映射为本地库映像。加载前若存在安全管理器，会以其 `checkLink` 方法检查 `libname`。

`System.loadLibrary(String)` 是调用本方法的常规便捷方式。使用本地方法时常见做法是把本地代码放进名为 `LibFile` 的库文件，然后在类里写一个静态初始化块：

```java
static { System.loadLibrary("LibFile"); }
```

这样类被加载并初始化时，本地方法的实现也会一并加载。对同一个库名多次调用本方法时，第二次及之后的调用会被忽略。

## 参数

<dl class="api-list">
<dt><code>libraryName</code></dt>
<dd>要加载的库名，只写名字，不能带路径分隔符、平台库前缀或文件扩展名。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它的 `checkLink` 方法不允许加载指定的动态库 | `SecurityException` |
| `libname` 包含文件路径分隔符；本地库未静态链接进虚拟机；或宿主系统无法把该库映射为本地库映像（例如库名不存在） | `UnsatisfiedLinkError` |
| `libname` 为 `null` | `NullPointerException` |

## 示例

**非法库名与 null 参数**

<!-- doctest java/lang/Runtime/RuntimeJob056.java#loadLibrary-invalid-name -->
```java
Runtime libRuntime = Runtime.getRuntime();
try {
    libRuntime.loadLibrary("lib/job056");
} catch (UnsatisfiedLinkError e) {
    System.out.println("库名含路径分隔符 -> " + e.getClass().getSimpleName() + "：" + e.getMessage());
// => 库名含路径分隔符 -> UnsatisfiedLinkError：Directory separator should not appear in library name: lib/job056
}
try {
    libRuntime.loadLibrary(null);
} catch (NullPointerException e) {
    System.out.println("libraryName 为 null -> " + e.getClass().getSimpleName());
// => libraryName 为 null -> NullPointerException
}
```
<!-- /doctest -->

**库不存在**

<!-- doctest java/lang/Runtime/RuntimeJob056.java#loadLibrary-not-found -->
```java
try {
    Runtime.getRuntime().loadLibrary("job056_no_such_library");
} catch (UnsatisfiedLinkError e) {
    System.out.println("系统库路径找不到 -> " + e.getClass().getSimpleName());
// => 系统库路径找不到 -> UnsatisfiedLinkError
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Runtime#loadLibrary}}

## 参见

- {{Jref java.lang.Runtime#load}}：按绝对路径加载本地库
- {{Jref java.lang.Runtime#getRuntime}}：获取当前运行时对象
- [`ClassLoader`](../../ClassLoader/index.md)：更细粒度的类与本地库加载控制
