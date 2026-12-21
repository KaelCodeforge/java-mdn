---
title: copyInto()
compat: java.util.Vector#copyInto
---

# copyInto()

```java
public void copyInto(Object[] array)
```

## 描述

`Vector.copyInto(Object[])` 把 `Vector` 中的元素复制到指定的数组里：`Vector` 中下标为 `k` 的元素复制到数组下标为 `k` 的位置。

它按位置逐个覆盖数组的前 `size()` 个槽位，不做任何类型转换，数组必须已经分配好且长度至少为 `size()`。数组比 `Vector` 长时，多出来的位置保持原样不动。新代码更常用 `toArray()`。

## 参数

<dl class="api-list">
<dt><code>array</code></dt>
<dd>用来接收元素的数组，长度必须至少等于本 <code>Vector</code> 的 <code>size()</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 传入的数组为 `null` | `NullPointerException` |
| 指定的数组不够大，装不下 `Vector` 的全部元素 | `IndexOutOfBoundsException` |
| `Vector` 中某个元素的运行时类型无法存入指定数组 | `ArrayStoreException` |

## 示例

<!-- doctest java/util/Vector/VectorJob017.java#copyInto -->
```java
Vector<String> source = new Vector<String>(Arrays.asList("甲", "乙"));
String[] exact = new String[2];
source.copyInto(exact);
System.out.println("刚好的数组: " + Arrays.toString(exact));
// => 刚好的数组: [甲, 乙]
String[] roomy = new String[] {"旧", "旧", "旧"};
source.copyInto(roomy);
System.out.println("更大的数组（尾部不变）: " + Arrays.toString(roomy));
// => 更大的数组（尾部不变）: [甲, 乙, 旧]
try {
    source.copyInto(new String[1]);
} catch (IndexOutOfBoundsException e) {
    System.out.println("数组太小: " + e.getClass().getSimpleName());
// => 数组太小: ArrayIndexOutOfBoundsException
}
try {
    source.copyInto(null);
} catch (NullPointerException e) {
    System.out.println("数组为 null: " + e.getClass().getSimpleName());
// => 数组为 null: NullPointerException
}
try {
    source.copyInto(new Integer[2]);
} catch (ArrayStoreException e) {
    System.out.println("类型不兼容: " + e.getClass().getSimpleName());
// => 类型不兼容: ArrayStoreException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.Vector#copyInto}}

## 参见

- {{Jref java.util.Vector#toArray}} —— 返回一个新分配的数组，不必自己准备缓冲区
- {{Jref java.util.Vector#elementAt}} —— 按下标取单个元素
- [`Vector`](../index.md) —— 这个类型的全部成员
