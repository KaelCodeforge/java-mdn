---
title: findLibrary()
compat: java.lang.ClassLoader#findLibrary
---

# findLibrary()

```java
protected String findLibrary(String libraryName)
```

## 描述

`ClassLoader` 的 **`findLibrary`** 返回一个本地库（native library）的绝对路径。虚拟机在加载属于该加载器的类的本地库时会调用这个方法；如果它返回 `null`，虚拟机会改去 `java.library.path` 系统属性指定的路径里搜索。

默认实现固定返回 `null`。自定义类加载器如果要把本地库随自己的类一起发布，可以重写本方法，把 `libraryName` 映射到某个绝对路径（通常配合 `System.mapLibraryName` 拼出平台相关的文件名）。

## 参数

<dl class="api-list">
<dt><code>libraryName</code></dt>
<dd>要查找的本地库名称。</dd>
</dl>

## 返回值

返回本地库的绝对路径字符串；默认实现返回 `null`，表示交给虚拟机按 `java.library.path` 查找。

## 示例

**默认返回 `null`，重写后返回绝对路径**

<!-- doctest java/lang/ClassLoader/ClassLoaderJob037.java#findLibrary-basic -->
```java
DemoLoader libBase = new DemoLoader(null);
System.out.println("默认实现返回：" + libBase.findLibraryPublic("native"));
// => 默认实现返回：null
LibraryLoader libOverride = new LibraryLoader();
System.out.println("重写返回路径：" + libOverride.findLibraryPublic("native")
        + "，其他名字：" + libOverride.findLibraryPublic("other"));
// => 重写返回路径：/demo/libnative.so，其他名字：null
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.ClassLoader#findLibrary}}

## 参见

- [`ClassLoader`](../index.md) —— 这个类型的全部成员
