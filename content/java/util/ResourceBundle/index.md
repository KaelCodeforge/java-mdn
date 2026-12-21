---
title: ResourceBundle
compat: java.util.ResourceBundle
---

# ResourceBundle

**`ResourceBundle`** 是按区域（locale）存放资源的抽象容器：把随用户区域变化的文本、数组或其他对象从程序代码里抽出来，按基础名组织成资源族（family），运行时根据当前区域加载对应的那一份。

## 描述

资源包（resource bundle）包含与区域相关的对象。当程序需要某个与区域相关的资源（例如一个 `String`）时，可以从适合当前用户区域的资源包中加载它。这样写出的程序代码在很大程度上与用户区域无关，把大多数（即便不是全部）区域相关的信息隔离进资源包。这样一来，程序可以：

- 轻松本地化或翻译成不同语言；
- 同时处理多个区域；
- 日后方便地修改以支持更多区域。

### 资源族与命名

资源包属于一个个**族**：族内成员共享同一个**基础名**（base name），各自的名字后面再追加标识区域的成分。例如一个资源族的基础名可以叫 `MyResources`；这个族应当有一个默认资源包，名字就与族名相同（`MyResources`），当某个具体区域不受支持时用它作为最后兜底。族里可以按需提供任意多个区域专属成员，例如德语包 `MyResources_de`。

族里每个资源包包含的条目相同，只是条目被翻译成了该资源包所代表区域的语言。例如 `MyResources` 和 `MyResources_de` 里都可能有一个用于取消按钮的 `String`：`MyResources` 里是 `"Cancel"`，`MyResources_de` 里是 `"Abbrechen"`。如果不同国家有不同写法，还可以进一步细化：`MyResources_de_CH` 存放瑞士（CH）德语（de）的资源；在细化包里只需要修改与默认包不同的那些条目。

### 键值对与取值

需要区域相关的对象时，用 {{Jref java.util.ResourceBundle#getBundle-String-Locale}} 加载资源包：

```java
ResourceBundle myResources = ResourceBundle.getBundle("MyResources", currentLocale);
```

资源包里存放的是**键值对**：键唯一标识一个区域相关对象，键永远是 `String`；值可以是任意类型的对象，不限于字符串。下面是一个包含两个键值对的 `ListResourceBundle` 示例：

```java
public class MyResources extends ListResourceBundle {
    protected Object[][] getContents() {
        return new Object[][] {
            // LOCALIZE THE SECOND STRING OF EACH ARRAY (e.g., "OK")
            {"OkKey", "OK"},
            {"CancelKey", "Cancel"},
            // END OF MATERIAL TO LOCALIZE
        };
    }
}
```

上面示例里的键是 `"OkKey"` 和 `"CancelKey"`；示例中的值恰好也是 `String`（`"OK"` 与 `"Cancel"`），但它们不必是字符串，值可以是任意类型的对象。

取对象时使用对应的 getter：两个值都是字符串时用 {{Jref java.util.ResourceBundle#getString}}，文本数组用 {{Jref java.util.ResourceBundle#getStringArray}}，其他类型用通用的 {{Jref java.util.ResourceBundle#getObject}} 再自行强制转换：

```java
int[] myIntegers = (int[]) myResources.getObject("intList");
```

所有 getter 都要求传入键作为参数，找到就返回对象，找不到就抛出 `MissingResourceException`。

### 现成子类与自定义子类

平台自带两个 `ResourceBundle` 子类，提供相当简单的创建方式：`ListResourceBundle` 把资源管理为键值对列表（如上面的例子）；`PropertyResourceBundle` 用 `.properties` 文件管理资源。如果它们不满足需求，可以自己写 `ResourceBundle` 子类，子类必须重写两个方法：{{Jref java.util.ResourceBundle#handleGetObject}} 和 {{Jref java.util.ResourceBundle#getKeys}}。

如果 `ResourceBundle` 子类的实例会被多个线程同时使用，其实现必须是线程安全的。本类中非抽象方法的默认实现，以及已知直接具体子类 `ListResourceBundle`、`PropertyResourceBundle` 的方法都是线程安全的。

### ResourceBundle.Control

[`ResourceBundle.Control`](Control/index.md) 为接收 `Control` 参数的 `getBundle` 工厂方法提供加载过程所需的信息。可以继承并重写它来启用非标准的资源包格式、改变查找策略或者定义缓存参数，详见 [`Control`](Control/index.md) 和 {{Jref java.util.ResourceBundle#getBundle-String-Locale-ClassLoader-ResourceBundleControl}} 的说明。

不接收 `Control` 实例的 `getBundle` 方法，其默认加载行为可以被已安装的 `ResourceBundleControlProvider` 实现修改：这些提供者在 `ResourceBundle` 类加载时被检测到；只要有提供者为给定基础名提供了 `Control`，就用它替代默认的 `Control`；同一个基础名有多个提供者时，使用 `ServiceLoader` 返回的第一个。

### 缓存管理

由 `getBundle` 工厂方法创建的资源包实例默认会被缓存，一旦缓存，工厂方法多次调用会返回同一个实例。`getBundle` 的调用方可以清空缓存（{{Jref java.util.ResourceBundle#clearCache}}）、通过存活时间（TTL）管理缓存实例的生命周期，或者指定不缓存资源包实例。相关细节见 `getBundle` 的说明、`clearCache`，以及 `ResourceBundle.Control` 的 `getTimeToLive` 和 `needsReload` 方法。

### 自定义资源包的示例

下面是一个管理两个资源的简单子类 `MyResources`（资源较多时通常改用 `Map`）。注意 `okKey` 不需要在子类里重复提供值：同值的键可以由「上一级」资源包处理。

```java
// default (English language, United States)
public class MyResources extends ResourceBundle {
    public Object handleGetObject(String key) {
        if (key.equals("okKey")) return "Ok";
        if (key.equals("cancelKey")) return "Cancel";
        return null;
    }

    public Enumeration<String> getKeys() {
        return Collections.enumeration(keySet());
    }

    // Overrides handleKeySet() so that the getKeys() implementation
    // can rely on the keySet() value.
    protected Set<String> handleKeySet() {
        return new HashSet<String>(Arrays.asList("okKey", "cancelKey"));
    }
}

// German language
public class MyResources_de extends MyResources {
    public Object handleGetObject(String key) {
        // don't need okKey, since parent level handles it.
        if (key.equals("cancelKey")) return "Abbrechen";
        return null;
    }

    protected Set<String> handleKeySet() {
        return new HashSet<String>(Arrays.asList("cancelKey"));
    }
}
```

不必把自己限制在单一的资源族里：例如可以有一组存放异常消息的 `ExceptionResources`（`ExceptionResources_fr`、`ExceptionResources_de`、…），再有一组给界面控件的 `WidgetResources`（`WidgetResources_fr`、`WidgetResources_de`、…），按需要任意拆分资源。

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#ResourceBundle-class -->
```java
ResourceBundle frClass = ResourceBundle.getBundle(messagesName, Locale.FRENCH, loader);
System.out.println("fr 包覆盖的 greeting -> " + frClass.getString("greeting"));
// => fr 包覆盖的 greeting -> Bonjour
System.out.println("fr 包覆盖的 ok -> " + frClass.getString("ok"));
// => fr 包覆盖的 ok -> D'accord
System.out.println("父包才有的 count -> " + frClass.getObject("count"));
// => 父包才有的 count -> 3
System.out.println("父包才有的 colors -> " + Arrays.toString(frClass.getStringArray("colors")));
// => 父包才有的 colors -> [red, green, blue]
```
<!-- /doctest -->

示例中 `Messages_fr` 只覆盖了 `greeting` 和 `ok`，其余键沿父链自动从 `Messages` 取得，调用代码只需要按同一个基础名和区域取一个 `ResourceBundle`。

## 成员一览

{{Members java.util.ResourceBundle}}

## 版本兼容性

{{Compat java.util.ResourceBundle}}

{{MemberCompat java.util.ResourceBundle}}

## 参见

- [`java.util`](../index.md) —— 本包全部类型
- [`ResourceBundle.Control`](Control/index.md) —— 定制资源包查找、实例化与缓存过程
- [`ListResourceBundle`](../ListResourceBundle/index.md) —— 用键值对数组定义资源包
- [`PropertyResourceBundle`](../PropertyResourceBundle/index.md) —— 用 `.properties` 文件定义资源包
- [`MissingResourceException`](../MissingResourceException/index.md) —— 找不到资源或键时抛出的异常
- [`Locale`](../Locale/index.md) —— 表示区域
