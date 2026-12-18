---
title: Control
compat: java.util.ResourceBundle#Control
---

# Control

`ResourceBundle.Control` 是 `ResourceBundle` 里声明的嵌套类，定义了一组**回调方法**：接收 `ResourceBundle.Control` 参数的 `ResourceBundle.getBundle` 工厂方法在加载资源包的过程中会调用它们，用来决定查找哪些格式、尝试哪些候选区域、如何实例化、如何回退，以及缓存多久。默认实现提供了标准的加载行为；继承并重写其中若干方法，就能启用非标准的资源包格式、改变查找策略或自定义缓存参数。

## 语法

```java
public static class Control
```

## 描述

主要的回调方法如下：

| 方法 | 作用 | 默认行为 |
|---|---|---|
| `getFormats(String baseName)` | 返回要尝试的格式列表 | 返回 `FORMAT_DEFAULT`：先 `java.class`，后 `java.properties` |
| `getCandidateLocales(String baseName, Locale locale)` | 返回候选区域列表，同时也是父链的查找路径 | 由语言、脚本、国家、变体逐级截断，最后落到 `Locale.ROOT` |
| `newBundle(String, Locale, String, ClassLoader, boolean)` | 按基础名、区域、格式和类加载器实例化资源包 | 加载类或读取 `.properties` 文件，找不到返回 `null` |
| `getFallbackLocale(String baseName, Locale locale)` | 当前区域找不到时回退到哪个区域 | 返回当前默认区域 |
| `getTimeToLive(String baseName, Locale locale)` | 缓存实例的存活时间 | 返回 `TTL_NO_EXPIRATION_CONTROL`，即不做过期控制 |
| `needsReload(...)` | 缓存实例过期后是否需要重新加载 | 比较加载时间与源数据最后修改时间 |
| `toBundleName(String baseName, Locale locale)` | 把基础名和区域拼成资源包名 | 例如 `com.example.Messages` 加 `en_US` 得到 `com.example.Messages_en_US` |
| `toResourceName(String bundleName, String suffix)` | 把资源包名转成资源路径 | 把 `.` 换成 `/` 并追加后缀，例如 `com/example/Messages_en_US.properties` |

`toBundleName` 和 `toResourceName` 主要是给重写回调方法时提供便利；`toBundleName` 可以重写以采用不同的资源命名与打包约定，`toResourceName` 是 `final` 的，防止误用错误的分隔符。

除默认实现外，两个静态工厂方法返回常用变体的单例（线程安全）：

- `getControl(List<String> formats)`：指定 `getFormats` 返回的格式，取值必须是 `FORMAT_DEFAULT`、`FORMAT_CLASS` 或 `FORMAT_PROPERTIES` 之一，否则抛 `IllegalArgumentException`。
- `getNoFallbackControl(List<String> formats)`：在上一项的基础上让 `getFallbackLocale` 恒返回 `null`，即不向默认区域回退。

常用的格式常量与缓存常量：

| 常量 | 值 / 含义 |
|---|---|
| `FORMAT_DEFAULT` | 不可变列表 `["java.class", "java.properties"]` |
| `FORMAT_CLASS` | 不可变列表 `["java.class"]` |
| `FORMAT_PROPERTIES` | 不可变列表 `["java.properties"]` |
| `TTL_DONT_CACHE` | `-1`，不缓存已加载的资源包实例 |
| `TTL_NO_EXPIRATION_CONTROL` | `-2`，关闭缓存过期控制 |

### 使用约定与注意事项

- 对同一个基础包的所有 `getBundle` 调用，`getFormats` 返回的格式与 `getCandidateLocales` 返回的候选区域必须保持一致，否则可能返回意料之外的资源包。例如第一次只用 `"java.class"`、第二次只用 `"java.properties"`，第二次仍可能返回第一次已经缓存的基于类的资源包。
- `ResourceBundle.Control` 实例如果被多个线程同时使用，必须是线程安全的；`getBundle` 调用回调方法时**不加同步**。默认实现的各个方法和工厂方法返回的单例都是线程安全的。
- 构造器是 `protected`，通常通过继承匿名或具名子类来定制行为，或者直接用 `getControl` / `getNoFallbackControl` 获取现成实例。

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#Control-basic -->
```java
ResourceBundle.Control formats = ResourceBundle.Control.getControl(ResourceBundle.Control.FORMAT_DEFAULT);
System.out.println("getControl(FORMAT_DEFAULT).getFormats -> " + formats.getFormats("any.Bundle"));
// => getControl(FORMAT_DEFAULT).getFormats -> [java.class, java.properties]
System.out.println("FORMAT_CLASS -> " + ResourceBundle.Control.FORMAT_CLASS);
// => FORMAT_CLASS -> [java.class]
System.out.println("FORMAT_PROPERTIES -> " + ResourceBundle.Control.FORMAT_PROPERTIES);
// => FORMAT_PROPERTIES -> [java.properties]
ResourceBundle.Control classOnlyControl = ResourceBundle.Control.getNoFallbackControl(ResourceBundle.Control.FORMAT_CLASS);
System.out.println("getNoFallbackControl(FORMAT_CLASS).getFormats -> " + classOnlyControl.getFormats("any.Bundle"));
// => getNoFallbackControl(FORMAT_CLASS).getFormats -> [java.class]
System.out.println("无回退 Control 的 getFallbackLocale -> " + classOnlyControl.getFallbackLocale("any.Bundle", Locale.US));
// => 无回退 Control 的 getFallbackLocale -> null
System.out.println("TTL_DONT_CACHE -> " + ResourceBundle.Control.TTL_DONT_CACHE
        + "，TTL_NO_EXPIRATION_CONTROL -> " + ResourceBundle.Control.TTL_NO_EXPIRATION_CONTROL);
// => TTL_DONT_CACHE -> -1，TTL_NO_EXPIRATION_CONTROL -> -2
System.out.println("默认 getTimeToLive -> " + formats.getTimeToLive("com.example.Messages", Locale.US));
// => 默认 getTimeToLive -> -2
System.out.println("toBundleName -> " + formats.toBundleName("com.example.Messages", Locale.US));
// => toBundleName -> com.example.Messages_en_US
System.out.println("toResourceName -> " + formats.toResourceName("com.example.Messages_en_US", "properties"));
// => toResourceName -> com/example/Messages_en_US.properties
try {
    ResourceBundle.Control.getControl(Arrays.asList("xml"));
} catch (IllegalArgumentException ex) {
    System.out.println("未知 format -> " + ex.getClass().getSimpleName());
// => 未知 format -> IllegalArgumentException
}
ResourceBundle.Control custom = new ResourceBundle.Control() {
    @Override
    public Locale getFallbackLocale(String baseName, Locale locale) {
        return null;
    }
};
System.out.println("自定义 Control 的 getFallbackLocale -> " + custom.getFallbackLocale("any.Bundle", Locale.US));
// => 自定义 Control 的 getFallbackLocale -> null
```
<!-- /doctest -->

示例演示了格式常量、`getControl` / `getNoFallbackControl`、缓存常量，以及用匿名子类重写 `getFallbackLocale` 禁用默认区域回退。想让 `getBundle` 只查找 properties 资源，可以传 `ResourceBundle.Control.getControl(FORMAT_PROPERTIES)`；想支持自定义格式（例如 XML 文件），则继承 `Control` 重写 `getFormats` 返回自定义格式名，并在 `newBundle` 里按该格式读取资源、返回自定义的 `ResourceBundle` 子类实例。

## 版本兼容性

{{Compat java.util.ResourceBundle#Control}}

## 参见

- {{Jref java.util.ResourceBundle#getBundle-String-Locale-ClassLoader-ResourceBundleControl}} —— 使用 `Control` 的加载入口
- {{Jref java.util.ResourceBundle#getBundle-String-Locale-ResourceBundleControl}} —— 使用调用方类加载器的重载
- {{Jref java.util.ResourceBundle#clearCache}} —— 清空缓存
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
