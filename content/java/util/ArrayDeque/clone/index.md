---
title: clone()
compat: java.util.ArrayDeque#clone
---

# clone()

```java
public ArrayDeque<E> clone()
```

## 描述

`ArrayDeque` 的 **`clone`** 返回此双端队列的一份副本：新队列按相同顺序包含相同的元素，但与当前队列各自持有独立的内部数组。

克隆是**浅拷贝**：只复制队列本身的结构，元素对象没有被克隆，两个队列引用的是同一批元素对象。副本与原队列互不影响，后续对任一方 `add`、`remove` 不会反映到另一方。

另需注意 `ArrayDeque` 没有重写 `equals` 和 `hashCode`，它们沿用 `Object` 的「引用相等」语义：即使副本内容完全相同，`copy.equals(original)` 也是 `false`，判断内容是否一致应逐元素比较或先转成列表。

## 返回值

返回一个新的 `ArrayDeque<E>` 对象，包含与原队列相同顺序的全部元素；返回类型已经是 `ArrayDeque<E>`，无需强制转换。它返回的是新副本而不是原对象，与原队列不共享内部存储。

## 示例

<!-- doctest java/util/ArrayDeque/ArrayDequeJob034.java#clone-basic -->
```java
{
ArrayDeque<String> original = new ArrayDeque<>(Arrays.asList("a", "b", "c"));
ArrayDeque<String> copy = original.clone();
System.out.println("copy     -> " + copy);
// => copy     -> [a, b, c]
System.out.println("== original -> " + (copy == original));
// => == original -> false
System.out.println("equals?  -> " + copy.equals(original));
// => equals?  -> false
copy.addFirst("z");
System.out.println("修改 copy 后 copy     -> " + copy);
// => 修改 copy 后 copy     -> [z, a, b, c]
System.out.println("修改 copy 后 original -> " + original);
// => 修改 copy 后 original -> [a, b, c]

}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ArrayDeque#clone}}

## 参见

- {{Jref java.util.ArrayDeque#ArrayDeque-Collection}}：用集合构造一份内容相同的队列
- {{Jref java.util.ArrayDeque#clear}}：清空队列
- [`ArrayDeque`](../index.md)：这个类型的全部成员
