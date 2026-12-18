---
title: getPackage()
compat: java.lang.Package#getPackage
---

# getPackage()

```java
public static Package getPackage(String name)
```

## 描述

按包名查找 `Package` 对象。查找范围是**调用方类的类加载器**：用它已定义的包来匹配；如果调用方由引导类加载器加载（其类加载器为 `null`），则改为搜索系统类加载器已知的包。

包只有在类加载器创建 `Package` 实例时带上了对应属性，才会有版本与规范信息；这些属性通常来自随类一起分发的清单（manifest）。

这个方法已标记为弃用（deprecated），新代码更推荐通过 `Class.getPackage()` 或 `ClassLoader.getDefinedPackage` 一类的入口拿到包对象。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>要查找的包名，例如 <code>java.lang</code>（点号分隔，结尾不带点号）。</dd>
</dl>

## 返回值

返回查到的 `Package` 对象；**如果当前类加载器没有这个包的信息，或者这个名字对应的包由别的类加载器定义，就返回 `null`**。注意方法只按名字查调用方所在类加载器的包表，不会主动去加载类来“发现”包。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `name` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#getPackage-basic -->
```java
Package found = Package.getPackage("java.lang");
System.out.println("找到 java.lang: " + (found != null && "java.lang".equals(found.getName())));
// => 找到 java.lang: true
System.out.println("不存在的包返回: " + Package.getPackage("no.such.package"));
// => 不存在的包返回: null
annotatedPackage();
System.out.println("别的类加载器定义的 demo.pkg 查不到: " + Package.getPackage("demo.pkg"));
// => 别的类加载器定义的 demo.pkg 查不到: null
try {
    Package.getPackage(null);
} catch (NullPointerException e) {
    System.out.println("name 为 null 抛: " + e.getClass().getSimpleName());
// => name 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

`java.lang` 对当前类加载器是可见的；不存在的包名返回 `null`；由另一个自定义类加载器定义的 `demo.pkg` 查不到，也返回 `null`。

## 版本兼容性

{{Compat java.lang.Package#getPackage}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getPackages}} —— 一次取出当前类加载器已知的全部包
- {{Jref java.lang.Class#getPackage}} —— 已知具体类时更直接的入口
