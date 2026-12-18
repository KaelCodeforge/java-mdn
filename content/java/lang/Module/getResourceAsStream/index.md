---
title: getResourceAsStream()
compat: java.lang.Module#getResourceAsStream
---

# getResourceAsStream()

```java
public InputStream getResourceAsStream(String name)
```

## 描述

`Module` 的 **`getResourceAsStream(String)`** 打开一个输入流，读取这个模块里的资源；资源不在这个模块里、或者被封装且调用方无权定位时返回 `null`。

`name` 是以 `/` 分隔的资源路径。与 `Class.getResourceAsStream` 一样，它把请求委托给模块的类加载器（`ClassLoader.findResource(String, String)`），传入模块名（未命名模块传 `null`）和资源名；如果资源名以 `/` 开头，会先去掉这个前导斜杠。

命名模块里的资源可能被**封装**，使其他模块的代码找不到它。判断规则：

- 资源名以 `.class` 结尾时不被封装。
- 从资源名派出**包名**：取最后一个 `/` 之前的子串，把其中的 `/` 换成 `.`（忽略前导 `/`）。例如 `a/b/c/foo.properties` 的包名是 `a.b.c`。如果这个包名是该模块里的包，那么只有当该包至少对调用方模块开放（`isOpen`）时，调用方才能定位这个资源；如果资源不在模块的任何包里（例如 `META-INF/MANIFEST.MF`，`META-INF` 不是合法包名），则不被封装。

这个方法对调用方敏感：它检查的是发起调用的代码所在模块能否访问该资源。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>资源名，以 <code>/</code> 分隔的路径；前导 <code>/</code> 会被忽略。不能为 <code>null</code>。</dd>
</dl>

## 返回值

返回读取资源的 `InputStream`；资源不在这个模块里、或资源被封装且调用方模块无权定位时返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 读取资源时发生 I/O 错误 | `IOException` |
| `name` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Module/ModuleJob051Resources.java#getResourceAsStream -->
```java
Module base = Object.class.getModule();
Module unnamed = ModuleJob051Resources.class.getModule();
InputStream objectClass = base.getResourceAsStream("java/lang/Object.class");
System.out.println("读取 java.base 的 Object.class 非空: " + (objectClass != null));
// => 读取 java.base 的 Object.class 非空: true
int first = objectClass.read();
objectClass.close();
System.out.println("前导斜杠会被去掉: " + (base.getResourceAsStream("/java/lang/Object.class") != null));
// => 前导斜杠会被去掉: true
System.out.println("资源不存在返回 null: " + base.getResourceAsStream("no/such/File.txt"));
// => 资源不存在返回 null: null
System.out.println("未开放包（java.util）里的资源被封装，调用方拿到 null: "
        + base.getResourceAsStream("java/util/currency.data"));
// => 未开放包（java.util）里的资源被封装，调用方拿到 null: null
System.out.println("META-INF 不是合法包名，资源不被封装: "
        + (base.getResourceAsStream("META-INF/services/java.nio.file.spi.FileSystemProvider") != null));
// => META-INF 不是合法包名，资源不被封装: true
InputStream self = unnamed.getResourceAsStream("ModuleJob051Resources.class");
System.out.println("未命名模块能读自己的类文件: " + (self != null));
// => 未命名模块能读自己的类文件: true
self.close();
System.out.println("未命名模块资源不存在返回 null: " + unnamed.getResourceAsStream("no/such/File.txt"));
// => 未命名模块资源不存在返回 null: null
System.out.println("第一个字节大于 0: " + (first > 0));
// => 第一个字节大于 0: true
try {
    base.getResourceAsStream(null);
} catch (NullPointerException e) {
    System.out.println("getResourceAsStream(null): " + e.getClass().getSimpleName());
// => getResourceAsStream(null): NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Module#getResourceAsStream}}

## 参见

- {{Jref java.lang.Module#getPackages}} —— 资源包名与模块里的包对照
- {{Jref java.lang.Module#isOpen-String-Module}} —— 包是否对调用方开放
- [`Module`](../index.md) —— 这个类型的全部成员
