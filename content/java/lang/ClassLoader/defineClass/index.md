---
title: defineClass()
compat: java.lang.ClassLoader#defineClass
---

# defineClass()

```java
protected final Class<?> defineClass(String name, java.nio.ByteBuffer buffer, java.security.ProtectionDomain protectionDomain)
protected final Class<?> defineClass(String name, byte[] array, int off, int length)
protected final Class<?> defineClass(String name, byte[] array, int off, int length, java.security.ProtectionDomain protectionDomain)
protected final Class<?> defineClass(byte[] array, int off, int length)
```

## 描述

> **已废弃**：重载 `defineClass(byte[] array, int off, int length)` 已废弃，请改用带类名或 `ProtectionDomain` 参数的 `defineClass` 重载。

`ClassLoader` 的 **`defineClass`** 把一段符合类文件格式的字节数据转换成 `Class` 对象。它是自定义类加载器的核心：`findClass` 找到字节码后，调用 `defineClass` 把字节码定义成类；`Class` 返回后还必须解析（resolve）才能使用；返回的类尚未解析，需要时调用 `resolveClass` 解析，解析前不适合直接访问其成员。

四个重载的差别：

- `defineClass(String, byte[], int, int)`：从字节数组的 `[off, off+length)` 区间读取类数据，分配**默认** `ProtectionDomain`（相当于调用 `Policy.getPolicy().getPermissions(new CodeSource(null, null))` 得到的权限集，首次调用时创建并复用）。
- `defineClass(String, byte[], int, int, ProtectionDomain)`：同上，但允许指定 `ProtectionDomain`；传 `null` 时同样使用默认域。包内第一个被定义的类决定该包要求的证书集合，后续加入同包的类必须携带相同证书，否则抛 `SecurityException`。
- `defineClass(String, ByteBuffer, ProtectionDomain)`：从 `ByteBuffer` 当前位置到 `limit` 之间读取类数据，等价于把剩余字节取出后调用数组版本。
- `defineClass(byte[], int, int)`：不指定预期类名的旧重载，等价于 `name` 传 `null`。

类名 `name` 应是类的二进制名；若传入非 `null` 且与字节码中的类名不一致，会抛 `NoClassDefFoundError`。`name` 不能以 `java.` 开头，`java.*` 包只能由引导类加载器定义。由于这些方法都是 `final` 的，子类只能调用，不能重写。

## 参数

<dl class="api-list">
<dt><code>name</code></dt>
<dd>期望的类二进制名（例如 <code>java.lang.String</code>、<code>Outer$Inner</code>），未知时可传 <code>null</code>。非 <code>null</code> 时必须与字节码里的类名一致。</dd>
<dt><code>buffer</code></dt>
<dd>仅 <code>defineClass(String, ByteBuffer, ProtectionDomain)</code> 使用：class 数据所在的缓冲区，从 <code>b.position()</code> 到 <code>b.limit()-1</code> 的内容应构成合法的类文件。</dd>
<dt><code>protectionDomain</code></dt>
<dd>仅带 <code>ProtectionDomain</code> 的重载使用：该类的保护域；传 <code>null</code> 时分配默认保护域。</dd>
<dt><code>array</code></dt>
<dd>组成类数据的字节数组，位置 <code>off</code> 到 <code>off+length-1</code> 的字节应构成合法的类文件。</dd>
<dt><code>off</code></dt>
<dd>类数据在数组（或缓冲区）中的起始偏移。</dd>
<dt><code>length</code></dt>
<dd>类数据的长度（字节数）。</dd>
</dl>

## 返回值

返回新定义出来的 `Class<?>` 对象，它对应的类加载器就是当前调用 `defineClass` 的加载器；返回的不是传入的字节数组或缓冲区本身。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 数据不包含合法的类文件 | `ClassFormatError` |
| `name` 非 `null` 且与字节码中的二进制名不一致 | `NoClassDefFoundError` |
| `name` 以 `java.` 开头 | `SecurityException` |
| 试图向含有不同证书签名的类所在包中添加这个类 | `SecurityException` |
| `off` 或 `length` 为负，或 `off+length` 超过数组（缓冲区）长度 | `IndexOutOfBoundsException` |

## 示例

**从字节数组定义类并指定偏移**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#defineClass-bytes -->
```java
DemoLoader loader1 = new DemoLoader(null);
Class<?> defined1 = loader1.defineClassPublic("ClassLoaderJob037", classBytes, 0, classBytes.length);
System.out.println("defineClass(String, byte[], int, int) 得到：" + defined1.getName()
        + "，定义加载器就是它：" + (defined1.getClassLoader() == loader1));
// => defineClass(String, byte[], int, int) 得到：ClassLoaderJob037，定义加载器就是它：true
```
<!-- /doctest -->

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#defineClass-offset -->
```java
byte[] padded = new byte[classBytes.length + 3];
System.arraycopy(classBytes, 0, padded, 3, classBytes.length);
DemoLoader loader2 = new DemoLoader(null);
Class<?> defined2 = loader2.defineClassPublic("ClassLoaderJob037", padded, 3, classBytes.length);
System.out.println("带偏移定义成功：" + defined2.getName());
// => 带偏移定义成功：ClassLoaderJob037
```
<!-- /doctest -->

**指定保护域、使用 ByteBuffer 与不传类名的重载**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#defineClass-protection-domain -->
```java
DemoLoader loader3 = new DemoLoader(null);
Class<?> defined3 = loader3.defineClassPublic("ClassLoaderJob037", classBytes, 0, classBytes.length, null);
System.out.println("domain 为 null 时用默认域：" + (defined3.getProtectionDomain() != null));
// => domain 为 null 时用默认域：true
```
<!-- /doctest -->

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#defineClass-byte-buffer -->
```java
DemoLoader loader4 = new DemoLoader(null);
Class<?> defined4 = loader4.defineClassBufferPublic("ClassLoaderJob037", ByteBuffer.wrap(classBytes), null);
System.out.println("ByteBuffer 重载得到：" + defined4.getName());
// => ByteBuffer 重载得到：ClassLoaderJob037
```
<!-- /doctest -->

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#defineClass-unnamed -->
```java
DemoLoader loader5 = new DemoLoader(null);
Class<?> defined5 = loader5.defineClassBytesPublic(classBytes, 0, classBytes.length);
System.out.println("不传 name 的旧重载得到：" + defined5.getName());
// => 不传 name 的旧重载得到：ClassLoaderJob037
```
<!-- /doctest -->

**非法输入抛出的异常**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#defineClass-errors -->
```java
DemoLoader errorLoader = new DemoLoader(null);
try {
    errorLoader.defineClassPublic("Broken", new byte[]{1, 2, 3}, 0, 3);
} catch (ClassFormatError e) {
    System.out.println("非法字节码抛：" + e.getClass().getSimpleName());
// => 非法字节码抛：ClassFormatError
}
try {
    new DemoLoader(null).defineClassPublic("WrongName", classBytes, 0, classBytes.length);
} catch (NoClassDefFoundError e) {
    System.out.println("name 与字节码不符抛：" + e.getClass().getSimpleName());
// => name 与字节码不符抛：NoClassDefFoundError
}
try {
    new DemoLoader(null).defineClassPublic("java.lang.Fake", classBytes, 0, classBytes.length);
} catch (SecurityException e) {
    System.out.println("java. 开头包名抛：" + e.getClass().getSimpleName());
// => java. 开头包名抛：SecurityException
}
try {
    new DemoLoader(null).defineClassPublic("ClassLoaderJob037", classBytes, -1, classBytes.length);
} catch (IndexOutOfBoundsException e) {
    System.out.println("偏移越界属于 IndexOutOfBoundsException：" + (e instanceof IndexOutOfBoundsException));
// => 偏移越界属于 IndexOutOfBoundsException：true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#defineClass-String-ByteBuffer-ProtectionDomain, java.lang.ClassLoader#defineClass-String-byte-int-int, java.lang.ClassLoader#defineClass-String-byte-int-int-ProtectionDomain, java.lang.ClassLoader#defineClass-byte-int-int}}

## 参见

- {{Jref java.lang.ClassLoader#findClass}} —— 自定义加载器通常在这里调用 `defineClass`
- {{Jref java.lang.ClassLoader#resolveClass}} —— 链接并解析刚定义的类
- {{Jref java.lang.ClassLoader#definePackage}} —— 在定义类之前先定义它所属的包
- [`ClassLoader`](../index.md) —— 这个类型的全部成员
