---
title: mapLibraryName()
compat: java.lang.System#mapLibraryName
---

# mapLibraryName()

```java
public static String mapLibraryName(String libraryName)
```

## 描述

`System` 的 **`mapLibraryName(String libraryName)`** 把库名映射为表示本地库的平台相关字符串，例如按平台约定补上库前缀和文件扩展名。它与 `loadLibrary` 配合使用：`loadLibrary` 接收的是不带前后缀的库名，而实际的文件名由平台决定。

## 参数

<dl class="api-list">
<dt><code>libraryName</code></dt>
<dd>要映射的本地库名称，不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回 `String`：平台相关的本地库文件名。不同平台格式不同，同一输入在同一平台上每次映射的结果一致；映射结果一定包含传入的库名，但不等于原始库名（平台会添加前缀或后缀）。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `libraryName` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#mapLibraryName-basic -->
```java
String mapped = System.mapLibraryName("demo");
System.out.println("映射结果包含库名 -> " + mapped.contains("demo"));
// => 映射结果包含库名 -> true
System.out.println("映射结果不等于原始库名 -> " + !mapped.equals("demo"));
// => 映射结果不等于原始库名 -> true
System.out.println("相同库名每次映射结果一致 -> " + mapped.equals(System.mapLibraryName("demo")));
// => 相同库名每次映射结果一致 -> true
try {
    System.mapLibraryName(null);
} catch (NullPointerException e) {
    System.out.println("libraryName 为 null -> NullPointerException");
// => libraryName 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#mapLibraryName}}

## 参见

- {{Jref java.lang.System#loadLibrary}}：按库名加载本地库
- {{Jref java.lang.System#load}}：按绝对路径加载本地库
- {{Jref java.lang.ClassLoader#findLibrary}}：类加载器把库名映射为文件名的钩子
- [`System`](../index.md)：这个类型的全部成员
