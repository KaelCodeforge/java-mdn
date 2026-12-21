---
title: Package
compat: java.lang.Package
---

# Package

**`Package`** 描述一个 Java 包的元信息：包名、规范（specification）的标题/版本/供应商、实现（implementation）的标题/版本/供应商、是否密封，以及写在 `package-info` 上的包注解。

## 描述

`Package` 对象里保存着某个包的**实现与规范版本信息**。这些信息由加载该包中类的 `ClassLoader` 实例获取并提供，通常来自随类一起分发的清单（manifest，即 jar 的 `META-INF/MANIFEST.MF`）。

```java
public class Package implements java.lang.reflect.AnnotatedElement
```

### 规范与实现

构成一个包的类集合可能实现了某份**规范**，由三个字符串标识：规范标题（specification title）、规范版本号（specification version）、规范供应商（specification vendor）。应用可以问这个包是否兼容某个版本，详见 {{Jref java.lang.Package#isCompatibleWith}}。

规范版本号由**点号分隔的非负十进制整数**组成，例如 `2.0` 或 `1.2.3.4.5.6.7`，用来表示主版本、次版本、修订号等可扩展的层级。每一段数字字符以 `Character.isDigit` 返回 `true` 为准。其形式语法如下：

- `SpecificationVersion`：`Digits RefinedVersion_opt`，即若干数字，后面可选地跟一个细化版本部分；
- `RefinedVersion`：`.` 后接 `Digits`，或者 `.` 后接 `Digits` 再接另一个 `RefinedVersion`；
- `Digits`：单个 `Digit`，或 `Digits` 再接 `Digit`；
- `Digit`：任何 `Character.isDigit` 返回 `true` 的字符，例如 `0`、`1`、`2` 等。

**实现**信息另外由实现标题、实现版本、实现供应商三个字符串标识：它们用来在出问题时准确报告涉及的包是哪一个实现。三者的内容完全由供应商自行决定；实现版本文本没有任何规定的语法，只应与该供应商为该包提供的其他实现版本字符串做**相等比较**，不要按大小比较。

### 类加载器与包对象

在**同一个 `ClassLoader` 实例内**，来自同一个包的所有类共享同一个 `Package` 对象；不同的类加载器可能各自持有自己的 `Package` 实例。这些 `Package` 对象由定义该包的 `ClassLoader#definePackage` 创建。正因为如此，`Package` 的查找方法都是围绕“调用方的类加载器”展开的：

- {{Jref java.lang.Package#getPackage}}：按包名在调用方类加载器里查找一个包，找不到返回 `null`；
- {{Jref java.lang.Package#getPackages}}：取出调用方类加载器当前已知的全部包。

需要注意，包只有在类加载器创建 `Package` 实例时带上了相应属性，才会有规范与实现信息；从普通目录（没有清单）加载的类，这些 getter 都返回 `null`，`toString()` 也只剩包名。默认包（没有 `package` 语句）里的类则根本拿不到 `Package` 对象。

### 密封

如果清单里把 `Sealed` 设为 `true`，这个包就被**密封**：它要求该包下的所有类都必须来自同一个代码源，其他来源不能再向这个包追加类。用 {{Jref java.lang.Package#isSealed}} 可以查看包是否密封，以及是否针对某个代码源地址密封。

### 包注解

`Package` 实现了 `java.lang.reflect.AnnotatedElement`，因此可以读取写在包声明上的注解（`package-info.java`）。查询注解时，`Package` 会定位并读取同包的 `package-info` 类；如果包里没有 `package-info`，所有注解查询都得到空结果（`null`、`false` 或空数组）。相关方法包括 {{Jref java.lang.Package#getAnnotation}}、{{Jref java.lang.Package#isAnnotationPresent}}、{{Jref java.lang.Package#getAnnotations}}、{{Jref java.lang.Package#getAnnotationsByType}}，以及对应的 `getDeclared*` 系列。

### 示例

<!-- doctest java/lang/Package/PackageJob052.java#class-overview -->
```java
Package pkg = String.class.getPackage();
System.out.println("同一类加载器同包共享对象: " + (pkg == Thread.class.getPackage()));
// => 同一类加载器同包共享对象: true
System.out.println("包名: " + pkg.getName());
// => 包名: java.lang
System.out.println("toString 示例: " + annotatedPackage());
// => toString 示例: package demo.pkg
```
<!-- /doctest -->

同一类加载器下，同一包里的类拿到的是同一个 `Package` 对象；`toString()` 的输出是 `package` 加包名，有规范信息时再附加标题和版本。

{{Members java.lang.Package}}

## 版本兼容性

下表汇总本类全部成员的兼容情况：

{{Compat java.lang.Package}}

{{MemberCompat java.lang.Package}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`ClassLoader`](../ClassLoader/index.md) —— 负责创建并提供 `Package` 对象的类加载器
- {{Jref java.lang.Class#getPackage}} —— 从类对象取得它所属的包
- {{Jref java.lang.ClassLoader#getPackage}} —— 类加载器侧按名字查找包
- {{Jref java.lang.Package#isCompatibleWith}} —— 比较规范版本
