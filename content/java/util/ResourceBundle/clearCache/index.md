---
title: clearCache()
compat: java.util.ResourceBundle#clearCache
---

# clearCache()

`ResourceBundle` 的 **`clearCache`** 方法清空资源包缓存：无参重载清掉用调用方类加载器加载的全部资源包，带 `ClassLoader` 的重载只清掉用指定类加载器加载的那些。`getBundle` 默认会缓存实例并重复返回同一个对象，清空缓存后下一次 `getBundle` 会重新加载并创建新实例。

```java
public static final void clearCache()
public static final void clearCache(ClassLoader loader)
```

## 参数

<dl class="api-list">
<dt><code>loader</code></dt>
<dd>要清理其缓存条目的类加载器；为 <code>null</code> 时抛出 <code>NullPointerException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `clearCache(ClassLoader)` 的 `loader` 为 `null` | `NullPointerException` |

## 说明

无参重载使用**调用方**的类加载器（调用 `clearCache()` 的那个类所属的类加载器），而不是 `ResourceBundle` 自身的类加载器。清理后再次调用 `getBundle` 仍会命中同一套查找与父链逻辑，只是拿到的是新创建的实例，内容相同。

缓存的生命周期也可以交给 `ResourceBundle.Control` 控制：通过 `getTimeToLive` 决定缓存多久（返回 `TTL_DONT_CACHE` 表示不缓存，返回 `TTL_NO_EXPIRATION_CONTROL` 表示不做过期控制），过期后由 `needsReload` 判断是否重新加载。

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#clearCache-basic -->
```java
ResourceBundle before = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
ResourceBundle cached = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
System.out.println("清缓存前两次 getBundle 返回同一实例 -> " + (before == cached));
// => 清缓存前两次 getBundle 返回同一实例 -> true
ResourceBundle.clearCache();
ResourceBundle after = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
System.out.println("clearCache() 后重新加载，不再是同一实例 -> " + (before != after));
// => clearCache() 后重新加载，不再是同一实例 -> true
System.out.println("内容仍然相同 -> " + after.getString("greeting"));
// => 内容仍然相同 -> Bonjour
ResourceBundle.clearCache(loader);
ResourceBundle again = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
System.out.println("clearCache(loader) 后也重新加载 -> " + (after != again));
// => clearCache(loader) 后也重新加载 -> true
try {
    ResourceBundle.clearCache(null);
} catch (NullPointerException ex) {
    System.out.println("loader 为 null -> " + ex.getClass().getSimpleName());
// => loader 为 null -> NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ResourceBundle#clearCache, java.util.ResourceBundle#clearCache-ClassLoader}}

## 参见

- {{Jref java.util.ResourceBundle#getBundle-String-Locale-ClassLoader-ResourceBundleControl}} —— 带 `Control` 的加载入口，缓存策略由它决定
- [`ResourceBundle.Control`](../Control/index.md) —— 控制缓存与加载过程
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
