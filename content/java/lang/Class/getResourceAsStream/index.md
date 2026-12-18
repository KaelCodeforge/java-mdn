---
title: getResourceAsStream()
compat: java.lang.Class#getResourceAsStream
---

# getResourceAsStream()

```java
public InputStream getResourceAsStream(String name)
```

## 描述

按给定名字查找与某个类关联的资源，找到时返回可读取的 `InputStream`，找不到返回 `null`。

它的查找规则与 `getResource` 完全一致：查找由定义该类的类加载器负责，如果这个对象由引导类加载器加载，则委托给 `ClassLoader.getSystemResourceAsStream`。委托前会先构造绝对资源名：

- 名字以 `/` 开头：绝对名是 `/` 后面的部分，从类路径根开始查找。
- 名字不以 `/` 开头：绝对名是 `当前类所在包名（. 换成 /）/name`。

区别只在于返回形式：`getResource` 给你 `URL`，本方法直接把资源打开成流。返回的流由调用方负责关闭，否则会泄漏文件句柄。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要查找的资源名。以 <code>/</code> 开头表示从类路径根开始；否则相对于当前类所在包。<code>null</code> 会抛出异常。</dd>
</dl>

## 返回值

找到时返回 `java.io.InputStream`，从流的开头读取资源内容；找不到时返回 `null`。调用方需要在用完后关闭这个流。`name` 为 `null` 时不返回，而是抛出 `NullPointerException`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `name` 为 `null` | `NullPointerException` |

## 示例

**读取资源内容**

<!-- doctest java/lang/Class/ClassResourceAccess.java#getResourceAsStream-read -->
```java
InputStream in = ClassResourceAccess.class.getResourceAsStream("ClassResourceAccess.class");
try {
    int magic = in.read();
    System.out.println("首字节是 class 文件魔数 0xCA：" + (magic == 0xCA) + "（十进制 " + magic + "）");
// => 首字节是 class 文件魔数 0xCA：true（十进制 202）
    System.out.println("还能继续读到后续字节：" + (in.read() != -1));
// => 还能继续读到后续字节：true
} finally {
    in.close();
}
```
<!-- /doctest -->

相对当前类的包，读到的第一个字节是 class 文件的魔数 `0xCA`（十进制 202），后面还能继续读到其余字节；用完在 `finally` 里关闭流。

**系统类资源、找不到与 null 名字**

<!-- doctest java/lang/Class/ClassResourceAccess.java#getResourceAsStream-edge -->
```java
InputStream system = String.class.getResourceAsStream("String.class");
try {
    System.out.println("系统类和它的同目录资源可读：" + (system != null && system.read() != -1));
// => 系统类和它的同目录资源可读：true
} finally {
    if (system != null) {
        system.close();
    }
}
System.out.println("找不到返回 null：" + ClassResourceAccess.class.getResourceAsStream("no-such-resource.txt"));
// => 找不到返回 null：null
try {
    ClassResourceAccess.class.getResourceAsStream(null);
} catch (NullPointerException e) {
    System.out.println("name 为 null：" + e.getClass().getSimpleName());
// => name 为 null：NullPointerException
}
```
<!-- /doctest -->

`String.class.getResourceAsStream("String.class")` 能打开系统类文件；不存在的资源返回 `null`；`name` 为 `null` 抛 `NullPointerException`。

## 版本兼容性

{{Compat java.lang.Class#getResourceAsStream}}

## 参见

- {{Jref java.lang.Class#getResource}} —— 只定位资源、返回 `URL` 的版本
- {{Jref java.lang.Class#getClassLoader}} —— 实际执行查找的类加载器
- {{Jref java.lang.Class#getProtectionDomain}} —— 类所在的代码源与安全域
- [`Class`](../index.md) —— 这个类型的全部成员
