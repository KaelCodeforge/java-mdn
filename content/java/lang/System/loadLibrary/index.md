---
title: loadLibrary()
compat: java.lang.System#loadLibrary
---

# loadLibrary()

```java
public static void loadLibrary(String libraryName)
```

## 描述

`System` 的 **`loadLibrary(String libraryName)`** 加载由 `libraryName` 参数指定的本地库。`libraryName` 不能包含任何平台相关的库前缀、文件扩展名或路径。

如果名为 `libraryName` 的本地库已经与虚拟机**静态链接**，虚拟机会调用该库导出的 `JNI_OnLoad_<libraryName>` 函数，更多细节参见 JNI 规范。否则，`libraryName` 会从系统库位置加载，并按与实现相关的方式映射为本地库映像。`System.loadLibrary(name)` 等价于 `Runtime.getRuntime().loadLibrary(name)`。

## 参数

<dl class="api-list">
<dt><code>libraryName</code></dt>
<dd>本地库的名称，不含平台相关的库前缀、文件扩展名或路径，不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它的 `checkLink` 方法不允许加载该动态库 | `SecurityException` |
| `libraryName` 参数包含文件路径；或者本地库未与虚拟机静态链接，且宿主系统无法把它映射为本地库映像（例如在库搜索路径中找不到） | `UnsatisfiedLinkError` |
| `libraryName` 为 `null` | `NullPointerException` |

## 示例

以下示例只演示错误路径：

<!-- doctest java/lang/System/SystemJob038Examples.java#loadLibrary-errors -->
```java
try {
    System.loadLibrary("job038_definitely_missing_lib");
} catch (UnsatisfiedLinkError e) {
    System.out.println("不存在的库名 -> UnsatisfiedLinkError");
// => 不存在的库名 -> UnsatisfiedLinkError
}
try {
    System.loadLibrary("sub/dir");
} catch (UnsatisfiedLinkError e) {
    System.out.println("库名包含路径分隔符 -> UnsatisfiedLinkError");
// => 库名包含路径分隔符 -> UnsatisfiedLinkError
}
try {
    System.loadLibrary(null);
} catch (NullPointerException e) {
    System.out.println("libraryName 为 null -> NullPointerException");
// => libraryName 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#loadLibrary}}

## 参见

- {{Jref java.lang.System#load}}：按绝对路径加载本地库
- {{Jref java.lang.System#mapLibraryName}}：把库名映射为平台相关的文件名
- {{Jref java.lang.Runtime#loadLibrary}}：转发的目标方法
- {{Jref java.lang.ClassLoader#findLibrary}}：类加载器定位本地库的钩子
- [`System`](../index.md)：这个类型的全部成员
