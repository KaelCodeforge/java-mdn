---
title: isSealed()
compat: java.lang.Package#isSealed
---

# isSealed()

```java
public boolean isSealed()
public boolean isSealed(java.net.URL url)
```

## 描述

判断这个包是否**密封**（sealed）。密封包要求该包下的所有类都必须来自同一份代码源（同一个 jar 或同一个目录）：一旦包的清单里写了 `Sealed: true`，其他来源的同名包就不能再向这个包追加类。

无参重载只看这个包有没有密封源；带 `url` 的重载则判断它**是否针对指定的代码源地址密封**。密封信息同样来自类加载时读取的清单：没有清单或清单里没写 `Sealed: true` 的包一律不密封。

带 `url` 重载的实现是以传入的 `url` 调用 `equals` 与密封源比较，所以传 `null` 会抛出 `NullPointerException`。

## 参数

<dl class="api-list">
<dt><code>url</code></dt>
<dd>要比较的代码源地址（通常是 jar 文件的 URL）。只有与定义这个包时记录的密封源相等时，带参重载才返回 <code>true</code>。</dd>
</dl>

## 返回值

- `isSealed()`：包已密封返回 `true`，否则返回 `false`。它等价于“密封源不为 `null`”。
- `isSealed(URL url)`：当 `url` 等于该包的密封源时返回 `true`；包未密封，或 `url` 是另一个地址，都返回 `false`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 调用 `isSealed(URL)` 时 `url` 为 `null` | `NullPointerException` |

## 示例

<!-- doctest java/lang/Package/PackageJob052.java#isSealed-basic -->
```java
Package runtime = String.class.getPackage();
System.out.println("java.lang 未密封: " + runtime.isSealed());
// => java.lang 未密封: false
System.out.println("没有清单的 demo.pkg 未密封: " + annotatedPackage().isSealed());
// => 没有清单的 demo.pkg 未密封: false
Package sealed = manifestPackage("2.3", true);
System.out.println("清单里写了 Sealed: true 的包: " + sealed.isSealed());
// => 清单里写了 Sealed: true 的包: true
```
<!-- /doctest -->

<!-- doctest java/lang/Package/PackageJob052.java#isSealed-url -->
```java
Package sealed2 = manifestPackage("2.3", true);
System.out.println("对定义它的 jar 地址密封: " + sealed2.isSealed(demoJarUrl));
// => 对定义它的 jar 地址密封: true
System.out.println("对另一个地址不密封: " + sealed2.isSealed(new URL("file:/tmp/other.jar")));
// => 对另一个地址不密封: false
Package open = manifestPackage("2.3", false);
System.out.println("未密封的包对任何地址都是 false: " + open.isSealed(demoJarUrl));
// => 未密封的包对任何地址都是 false: false
try {
    open.isSealed((URL) null);
} catch (NullPointerException e) {
    System.out.println("url 为 null 抛: " + e.getClass().getSimpleName());
// => url 为 null 抛: NullPointerException
}
```
<!-- /doctest -->

清单里写了 `Sealed: true` 的包才密封；带参重载只对定义它的那个 jar 地址返回 `true`，对其他地址或未密封的包都返回 `false`。

## 版本兼容性

{{Compat java.lang.Package#isSealed, java.lang.Package#isSealed-URL}}

## 参见

- [`Package`](../index.md) —— 这个类型的全部成员
- {{Jref java.lang.Package#getSpecificationTitle}} —— 同样来自清单的规范信息
- {{Jref java.lang.Package#isCompatibleWith}} —— 比较规范版本
