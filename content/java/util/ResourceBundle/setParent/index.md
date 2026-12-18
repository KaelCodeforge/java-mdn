---
title: setParent()
compat: java.util.ResourceBundle#setParent
---

# setParent()

```java
protected void setParent(java.util.ResourceBundle parent)
```

## 描述

`ResourceBundle` 的 **`setParent`** 设置这个资源包的父包：{{Jref java.util.ResourceBundle#getObject}} 在本包找不到某个资源时会到父包里继续找。它是 `protected` 方法，供子类在初始化时建立资源包之间的父子关系。

通过 `getBundle` 加载资源包时，框架会自动完成父链的搭建：找到匹配的本地化资源包后，会用剩下的候选区域继续实例化上级资源包，并逐个调用 `setParent` 串起来。只有自己实现加载逻辑或手动组装资源包时，才需要直接调用它。子类可以通过暴露一个公开或包内可见的方法来间接调用受保护的 `setParent`，见下方示例。

## 参数

<dl class="api-list">
<dt><code>parent</code></dt>
<dd>这个资源包的父包。传 <code>null</code> 表示解除已有的父包关系，此后不再沿父链查找。</dd>
</dl>

## 返回值

没有返回值。

## 示例

<!-- doctest java/util/ResourceBundle/ResourceBundleBasics.java#setParent-detach -->
```java
MapBundle pBase = new MapBundle("title", "Base title");
MapBundle pChild = new MapBundle("only", "child only");
pChild.attach(pBase);
System.out.println("挂上父包后可查到 title -> " + pChild.getString("title"));
// => 挂上父包后可查到 title -> Base title
pChild.attach(null);
System.out.println("setParent(null) 后 parent 为 null -> " + (pChild.parentField() == null));
// => setParent(null) 后 parent 为 null -> true
try {
    pChild.getString("title");
} catch (MissingResourceException e) {
    System.out.println("摘掉父包后找不到 title -> " + e.getClass().getSimpleName() + "，key=" + e.getKey());
// => 摘掉父包后找不到 title -> MissingResourceException，key=title
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ResourceBundle#setParent}}

## 参见

- {{Jref java.util.ResourceBundle#parent}} —— 保存父包的受保护字段
- {{Jref java.util.ResourceBundle#getObject}} —— 沿父链查找
- [`ResourceBundle`](../index.md) —— 这个类型的全部成员
