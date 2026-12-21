---
title: getenv()
compat: java.lang.System#getenv
---

# getenv()

```java
public static Map<String, String> getenv()
public static String getenv(String name)
```

## 描述

`System` 的 **`getenv`** 读取系统环境变量，有两个重载：无参版本返回全部环境变量的不可修改映射视图，单参数版本按名字读取一个变量的值。环境变量是系统相关的外部命名值，由父进程传递给子进程。

**无参重载**返回当前系统环境的不可修改字符串映射视图。如果系统不支持环境变量，返回空映射。返回的映射永远不会包含 `null` 键或值；查询 `null` 键或值会抛 `NullPointerException`，查询非 `String` 类型的键或值会抛 `ClassCastException`。返回的映射及其集合视图可能不遵守 `Object.equals` 与 `Object.hashCode` 的一般约定；该映射在所有平台上通常都是大小写敏感的。如果存在安全管理器，会以 `RuntimePermission("getenv.*")` 调用它的 `checkPermission` 方法，可能抛出 `SecurityException`。

**单参数重载**返回指定环境变量的值。如果存在安全管理器，会以 `RuntimePermission("getenv." + name)` 调用 `checkPermission` 方法，可能抛出 `SecurityException`；没有异常时返回变量的值。在 UNIX 系统上，`name` 的大小写通常有意义；在 Microsoft Windows 系统上通常不区分大小写。

**系统属性与环境变量的取舍。** 两者在概念上都是名字到值的映射，都可以向 Java 进程传递用户自定义信息。环境变量的影响更全局：它不仅对直接的 Java 子进程可见，还对所有后代进程可见；它们在不同操作系统上可能有微妙不同的语义（例如大小写不敏感），因此更容易带来意料之外的副作用。条件允许时应优先使用系统属性；只有在确实需要全局效果，或者外部系统接口要求使用环境变量（例如 `PATH`）时才用环境变量。给 Java 子进程传递信息时，一般也更推荐系统属性。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>环境变量名。</dd>
</dl>

## 返回值

- `getenv()`：返回 `Map<String, String>`，当前环境变量名到值的映射（不可修改视图）。
- `getenv(String name)`：返回 `String`，该环境变量的值；如果变量没有在系统环境中定义，返回 `null`。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 存在安全管理器，且它不允许访问该环境变量（无参版本需要 `RuntimePermission("getenv.*")`，单参数版本需要 `RuntimePermission("getenv." + name)`） | `SecurityException` |
| 单参数版本的 `name` 为 `null` | `NullPointerException` |

另外，对无参版本返回的映射查询 `null` 键或值会抛 `NullPointerException`，查询非 `String` 的键或值会抛 `ClassCastException`。

## 示例

<!-- doctest java/lang/System/SystemJob038Examples.java#getenv-basic -->
```java
Map<String, String> environment = System.getenv();
System.out.println("环境变量表非空 -> " + (!environment.isEmpty()));
// => 环境变量表非空 -> true
String anyName = environment.keySet().iterator().next();
System.out.println("getenv(name) 与映射中的值一致 -> "
        + System.getenv(anyName).equals(environment.get(anyName)));
// => getenv(name) 与映射中的值一致 -> true
System.out.println("查询未定义的变量 -> " + System.getenv("JAVA_MDN_JOB038_NOT_DEFINED"));
// => 查询未定义的变量 -> null
try {
    environment.put("JAVA_MDN_JOB038", "x");
} catch (UnsupportedOperationException e) {
    System.out.println("返回的映射不可修改 -> " + e.getClass().getSimpleName());
// => 返回的映射不可修改 -> UnsupportedOperationException
}
```
<!-- /doctest -->

<!-- doctest java/lang/System/SystemJob038Examples.java#getenv-errors -->
```java
try {
    System.getenv(null);
} catch (NullPointerException e) {
    System.out.println("name 为 null -> " + e.getClass().getSimpleName());
// => name 为 null -> NullPointerException
}
try {
    System.getenv().get(null);
} catch (NullPointerException e) {
    System.out.println("映射查询 null 键 -> " + e.getClass().getSimpleName());
// => 映射查询 null 键 -> NullPointerException
}
System.out.println("查询一个肯定未设置的变量 -> " + System.getenv("JAVA_MDN_JOB038_UNSET_VARIABLE"));
// => 查询一个肯定未设置的变量 -> null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.System#getenv, java.lang.System#getenv-String}}

## 参见

- {{Jref java.lang.System#getProperty-String}}：按名字读取系统属性
- {{Jref java.lang.System#getProperties}}：读取全部系统属性
- [`System`](../index.md)：这个类型的全部成员
