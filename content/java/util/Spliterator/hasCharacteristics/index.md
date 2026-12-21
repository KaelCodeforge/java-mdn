---
title: hasCharacteristics()
compat: java.util.Spliterator#hasCharacteristics
---

# hasCharacteristics()

```java
public boolean hasCharacteristics(int characteristics)
```

## 描述

`Spliterator` 的 **`hasCharacteristics`** 检查这个 Spliterator 的 `characteristics()` 是否**包含全部**给定特征：全部存在返回 `true`，否则返回 `false`。

默认实现按位与判断：`(characteristics() & characteristics) == characteristics`。参数是特征常量的按位或组合，比如同时要求有序且大小已知就传 `Spliterator.ORDERED | Spliterator.SIZED`；只要其中有一个不存在就返回 `false`。

## 参数

<dl class="api-list">
<dt><code>characteristics</code></dt>
<dd>要检查的特征组合，用按位或 <code>|</code> 组合多个 <code>Spliterator</code> 特征常量；传 <code>0</code> 表示空组合，总是返回 <code>true</code>。</dd>
</dl>

## 返回值

返回 `boolean`：给定组合里的所有特征位都已设置时返回 `true`，只要缺少任意一个就返回 `false`。参数为 `0` 时恒为 `true`。方法只读，不消费元素。

## 示例

<!-- doctest java/util/Spliterator/SpliteratorJob054.java#hasCharacteristics-basic -->
```java
{
Spliterator<String> sp = new ArrayList<String>(Arrays.asList("a", "b")).spliterator();
System.out.println("ORDERED -> " + sp.hasCharacteristics(Spliterator.ORDERED));
// => ORDERED -> true
System.out.println("ORDERED | SIZED -> " + sp.hasCharacteristics(Spliterator.ORDERED | Spliterator.SIZED));
// => ORDERED | SIZED -> true
System.out.println("ORDERED | DISTINCT（DISTINCT 不在）-> "
        + sp.hasCharacteristics(Spliterator.ORDERED | Spliterator.DISTINCT));
// => ORDERED | DISTINCT（DISTINCT 不在）-> false
System.out.println("0（空组合）-> " + sp.hasCharacteristics(0));
// => 0（空组合）-> true
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Spliterator#hasCharacteristics}}

## 参见

- {{Jref java.util.Spliterator#characteristics}}：读取完整的特征位集合
- {{Jref java.util.Spliterator#getExactSizeIfKnown}}：`SIZED` 时返回精确大小
- {{Jref java.util.Spliterator#getComparator}}：`SORTED` 时返回比较器
- [`Spliterator`](../index.md)：这个接口的全部成员
