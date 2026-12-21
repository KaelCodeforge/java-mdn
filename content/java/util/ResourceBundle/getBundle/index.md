---
title: getBundle()
compat: java.util.ResourceBundle#getBundle
---

# getBundle()

```java
public static final ResourceBundle getBundle(String baseName)
public static final ResourceBundle getBundle(String baseName, java.util.Locale locale)
public static ResourceBundle getBundle(String baseName, java.util.Locale locale, ClassLoader loader)
public static ResourceBundle getBundle(String baseName, java.util.Locale targetLocale, ClassLoader loader, java.util.ResourceBundle.Control control)
public static final ResourceBundle getBundle(String baseName, java.util.Locale targetLocale, java.util.ResourceBundle.Control control)
public static final ResourceBundle getBundle(String baseName, java.util.ResourceBundle.Control control)
```

## 描述

`ResourceBundle` 的 **`getBundle`** 工厂方法按基础名和区域（以及可选的类加载器和 `ResourceBundle.Control`）定位并加载资源包。它是获取资源包的标准入口：查找本地化资源、回退到默认区域、组装父链和缓存实例这些工作都由它完成。

返回的实例默认会被**缓存**：同样的基础名、区域和类加载器再次调用 `getBundle`，很可能拿到同一个对象（可以用 `==` 检查）。返回的包已经带好完整的父链，找不到键时会沿父链回退。

### 默认加载过程

不传入 `control` 时，`getBundle` 等价于传入一个默认的 `ResourceBundle.Control`，除非通过 `ResourceBundleControlProvider` SPI 安装了自定义实现（在 `ResourceBundle` 类加载时检测，多个提供者时用 `ServiceLoader` 返回的第一个）。

**候选资源包名称**

框架用基础名、目标区域和默认区域依次生成**候选名称**。区域的语言、脚本、国家、变体分段逐级截断，拼在基础名后面：

```
getBundle 依次尝试的候选基础名：
baseName + "_" + language + "_" + script + "_" + country + "_" + variant
baseName + "_" + language + "_" + script + "_" + country
baseName + "_" + language + "_" + script
baseName + "_" + language + "_" + country + "_" + variant
baseName + "_" + language + "_" + country
baseName + "_" + language
```

最后一段为空的候选名称连下划线一起省略；变体里含下划线时会再按截断后的变体生成候选名。例如区域为德语加变体 `JAVA` 时，候选名是 `MyResource_de__JAVA`、`MyResource_de`。

框架按顺序逐个尝试候选名称，对每个名称先生成类名，再生成属性文件名：

1. 先用类加载器加载对应的类：如果类存在、是 `ResourceBundle` 的子类、可访问且能实例化，就创建实例作为结果。
2. 否则把候选名里的 `.` 换成 `/` 并加上 `.properties`，用 `ClassLoader.getResource` 查找资源文件，找到就用它创建 `PropertyResourceBundle`。

**回退与父链**

如果所有候选名称都没找到，就调用 `Control.getFallbackLocale` 拿到默认区域，再按上述过程找一遍；仍然找不到就只看基础名对应的基础包；基础包也没有，则抛出 `MissingResourceException`。

找到结果资源包后，会用同一次查找中剩余的候选区域继续实例化上级资源包，并依次通过 {{Jref java.util.ResourceBundle#setParent}} 把它们串成**父链**，直到候选列表用完或者当前包已经有非 `null` 的父包。最后的父链末端是基础包。

例如提供了 `MyResources.class`、`MyResources.properties`、`MyResources_fr.properties`、`MyResources_fr_CH.class`、`MyResources_en.properties`、默认区域为 `en_GB` 时：

| 请求的区域 | 结果与父链 |
|---|---|
| `fr_CH` | `MyResources_fr_CH.class`，父包 `MyResources_fr.properties`，再父包 `MyResources.class` |
| `fr_FR` | `MyResources_fr.properties`，父包 `MyResources.class` |
| `de_DE` | 回退到默认区域的 `MyResources_en.properties`，父包 `MyResources.class` |

同名的 `.class` 与 `.properties` 并存时类优先：`MyResources_fr_CH.class` 会遮蔽 `MyResources_fr_CH.properties`。

### 带 Control 的加载过程

传入 `control` 的重载按以下步骤加载：先查缓存，缓存里的实例及其所有父包都未过期就直接返回；否则依次用 `control.getFormats` 得到格式列表、用 `control.getCandidateLocales` 得到候选区域列表，对「候选区域 × 格式」的每种组合调用 `control.newBundle` 尝试实例化；再根据 `control.getFallbackLocale` 处理回退；最后按候选区域列表补全父链。缓存过期时会调用 `control.needsReload` 判断是否需要重新加载，`newBundle` 返回 `null` 的结果也会被作为「不存在」的占位缓存起来，避免重复查找。

## 参数

<dl class="api-list">
<dt><code>baseName</code></dt>
<dd>资源包的基础名，是一个完全限定的类名（例如 <code>com.example.Messages</code>）。为 <code>null</code> 时抛出 <code>NullPointerException</code>。</dd>
<dt><code>locale</code></dt>
<dd>期望加载的资源包对应的区域（<code>Locale</code>）。不传时使用当前默认区域；为 <code>null</code> 时抛出 <code>NullPointerException</code>。</dd>
<dt><code>loader</code></dt>
<dd>用来加载资源包的类加载器。为 <code>null</code> 时抛出 <code>NullPointerException</code>。不传时使用调用方类的类加载器（以 <code>ResourceBundle</code> 的权限执行）。</dd>
<dt><code>targetLocale</code></dt>
<dd>带 <code>control</code> 的重载里，期望加载的资源包对应的区域。</dd>
<dt><code>control</code></dt>
<dd>为资源包加载过程提供信息的控制对象（查找格式、候选区域、回退区域、缓存策略等）。为 <code>null</code> 时抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

返回与基础名和区域匹配的 `ResourceBundle`，具体含义按重载不同：

- `getBundle(baseName)`：使用默认区域，返回匹配的资源包；没有本地化变体时就是基础包。
- `getBundle(baseName, locale)`：使用指定区域，返回匹配的资源包或按规则回退后的资源包。
- `getBundle(baseName, locale, loader)`：用指定类加载器查找，返回与指定区域匹配的资源包。
- `getBundle(baseName, targetLocale, loader, control)`：按给定 `control` 指定的规则查找并实例化资源包。
- `getBundle(baseName, targetLocale, control)` 与 `getBundle(baseName, control)`：分别使用指定区域和默认区域，按给定 `control` 查找。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `baseName`、`locale`、`targetLocale`、`loader` 或 `control` 中任一必需参数为 `null` | `NullPointerException` |
| 指定基础名（任何候选区域）都找不到资源包 | `MissingResourceException` |
| 传入的 `control` 行为不合规范（例如 `getCandidateLocales` 返回 `null`） | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#getBundle-basic -->
```java
String defaultsName = "ResourceBundleBasics$Defaults";
ResourceBundle def = ResourceBundle.getBundle(defaultsName);
System.out.println("getBundle(baseName) -> " + def.getString("title") + "，locale 为 ROOT: "
        + def.getLocale().equals(Locale.ROOT));
// => getBundle(baseName) -> Default title，locale 为 ROOT: true
ResourceBundle fr2 = ResourceBundle.getBundle(messagesName, Locale.FRENCH);
System.out.println("getBundle(baseName, locale) -> " + fr2.getString("greeting"));
// => getBundle(baseName, locale) -> Bonjour
System.out.println("同样参数再次调用命中缓存，返回同一实例 -> "
        + (fr2 == ResourceBundle.getBundle(messagesName, Locale.FRENCH)));
// => 同样参数再次调用命中缓存，返回同一实例 -> true
ResourceBundle frByLoader = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
System.out.println("getBundle(baseName, locale, loader) 也是同一实例 -> " + (fr2 == frByLoader));
// => getBundle(baseName, locale, loader) 也是同一实例 -> true
ResourceBundle.Control classOnly = ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_CLASS);
ResourceBundle de1 = ResourceBundle.getBundle(messagesName, Locale.GERMAN, classOnly);
System.out.println("getBundle(baseName, locale, control) -> " + de1.getString("greeting")
        + "，locale 为 ROOT: " + de1.getLocale().equals(Locale.ROOT));
// => getBundle(baseName, locale, control) -> Hello，locale 为 ROOT: true
ResourceBundle de2 = ResourceBundle.getBundle(messagesName, Locale.GERMAN, loader, classOnly);
System.out.println("getBundle(baseName, locale, loader, control) 命中缓存同一实例 -> " + (de1 == de2));
// => getBundle(baseName, locale, loader, control) 命中缓存同一实例 -> true
ResourceBundle defWithControl = ResourceBundle.getBundle(defaultsName, classOnly);
System.out.println("getBundle(baseName, control) -> " + defWithControl.getString("title"));
// => getBundle(baseName, control) -> Default title
try {
    ResourceBundle.getBundle("ResourceBundleBasics$NoSuchBundle");
} catch (MissingResourceException ex) {
    System.out.println("找不到资源包 -> " + ex.getClass().getSimpleName());
// => 找不到资源包 -> MissingResourceException
}
try {
    ResourceBundle.getBundle(null);
} catch (NullPointerException ex) {
    System.out.println("baseName 为 null -> " + ex.getClass().getSimpleName());
// => baseName 为 null -> NullPointerException
}
try {
    ResourceBundle.getBundle(messagesName, Locale.FRENCH, (ClassLoader) null);
} catch (NullPointerException ex) {
    System.out.println("loader 为 null -> " + ex.getClass().getSimpleName());
// => loader 为 null -> NullPointerException
}
try {
    ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader, null);
} catch (NullPointerException ex) {
    System.out.println("control 为 null -> " + ex.getClass().getSimpleName());
// => control 为 null -> NullPointerException
}
```
<!-- /doctest -->

示例中 `Messages_fr` 覆盖了 `greeting` 和 `ok`，父包是 `Messages`；用 `Control.getNoFallbackControl(FORMAT_CLASS)` 禁用默认区域回退后，请求 `de` 只会在德语候选和基础包之间查找，最终返回区域为 `Locale.ROOT` 的基础包。

## 版本兼容性

{{Compat java.util.ResourceBundle#getBundle-String, java.util.ResourceBundle#getBundle-String-Locale, java.util.ResourceBundle#getBundle-String-Locale-ClassLoader, java.util.ResourceBundle#getBundle-String-Locale-ClassLoader-ResourceBundleControl, java.util.ResourceBundle#getBundle-String-Locale-ResourceBundleControl, java.util.ResourceBundle#getBundle-String-ResourceBundleControl}}

## 参见

- [`ResourceBundle.Control`](../Control/index.md) —— 自定义查找格式、候选区域与缓存策略
- {{Jref java.util.ResourceBundle#clearCache}} —— 清空已缓存的资源包
- {{Jref java.util.ResourceBundle#getLocale}} —— 查看最终返回的是哪个区域的资源包
- {{Jref java.util.ResourceBundle#getObject}} —— 从加载到的资源包中取值
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
