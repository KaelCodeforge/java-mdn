---
title: getResource()
compat: java.lang.Class#getResource
---

# getResource()

```java
public URL getResource(String name)
```

## 描述

按给定名字查找与某个类关联的资源，返回资源的 `URL`；找不到返回 `null`。

查找规则由定义该类的类加载器实现，本方法把工作委托给该对象的类加载器；如果这个对象由引导类加载器加载，则委托给 `ClassLoader.getSystemResource`。

在委托之前，会先按下面的算法把相对名拼成**绝对资源名**：

- 名字以 `/` 开头：绝对名就是 `/` 后面剩下的部分，从类路径根开始查找。
- 名字不以 `/` 开头：绝对名形如 `modified_package_name/name`，其中 `modified_package_name` 是当前 `Class` 对象所在包的名字，并把 `.` 换成 `/`。

例如 `String.class.getResource("String.class")` 会去查 `java/lang/String.class`；`SomeClass.class.getResource("/a/b.txt")` 则不管 `SomeClass` 在哪个包，都去查类路径根下的 `a/b.txt`。本方法只负责定位，返回的 `URL` 可能指向目录、`jar:` 条目或 `file:` 文件，具体由类加载器决定。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要查找的资源名。以 <code>/</code> 开头表示从类路径根开始的绝对路径；否则相对于当前类所在包（包名里的 <code>.</code> 换成 <code>/</code>）。</dd>
</dl>

## 返回值

找到时返回指向该资源的 `java.net.URL`；找不到时返回 `null`。返回 `URL` 不代表资源一定可读，需要实际打开流如 `openStream()` 才能确认。

## 示例

**相对名：相对当前类的包查找**

<!-- doctest java/lang/Class/ClassResourceAccess.java#getResource-relative -->
```java
URL self = ClassResourceAccess.class.getResource("ClassResourceAccess.class");
System.out.println("同目录的相对名找到自身 class 文件：" + (self != null));
// => 同目录的相对名找到自身 class 文件：true
System.out.println("路径以文件名结尾：" + self.getPath().endsWith("ClassResourceAccess.class"));
// => 路径以文件名结尾：true
System.out.println("协议：" + self.getProtocol());
// => 协议：file
```
<!-- /doctest -->

不带 `/` 的名字相对当前类所在目录解析，因此能直接找到与类放在一起的自身 class 文件；返回的 `URL` 协议是 `file`，路径以资源文件名结尾。

**绝对名与找不到的情况**

<!-- doctest java/lang/Class/ClassResourceAccess.java#getResource-absolute -->
```java
URL stringClass = ClassResourceAccess.class.getResource("/java/lang/String.class");
System.out.println("以 / 开头从类路径根开始找：" + (stringClass != null));
// => 以 / 开头从类路径根开始找：true
System.out.println("String.class.getResource(\"String.class\") 指向同一个文件："
        + stringClass.getPath().equals(String.class.getResource("String.class").getPath()));
// => String.class.getResource("String.class") 指向同一个文件：true
System.out.println("找不到返回 null：" + ClassResourceAccess.class.getResource("no-such-resource.txt"));
// => 找不到返回 null：null
System.out.println("根路径下找不到也返回 null：" + ClassResourceAccess.class.getResource("/no/such/resource.txt"));
// => 根路径下找不到也返回 null：null
```
<!-- /doctest -->

以 `/` 开头时从类路径根查找，所以能定位到系统类 `java/lang/String.class`，与 `String.class.getResource("String.class")` 指向同一个文件；资源不存在时返回 `null`。

## 版本兼容性

{{Compat java.lang.Class#getResource}}

## 参见

- {{Jref java.lang.Class#getResourceAsStream}} —— 直接打开资源输入流
- {{Jref java.lang.Class#getClassLoader}} —— 实际执行查找的类加载器
- {{Jref java.lang.Class#getProtectionDomain}} —— 类所在的代码源与安全域
- [`Class`](../index.md) —— 这个类型的全部成员
