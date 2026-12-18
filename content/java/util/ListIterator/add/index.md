---
title: add()
compat: java.util.ListIterator#add
---

# add()

```java
public abstract void add(E element)
```

## 描述

`ListIterator` 的 **`add`** 把指定元素插入列表，位置在**紧挨着游标之前**：也就是下一次 {{Jref java.util.ListIterator#next}} 会返回的元素之前、最后一次 {{Jref java.util.ListIterator#previous}} 返回的元素之后（如果存在的话）。这是一个可选操作。

插入后游标仍停在原来的逻辑位置之后：下一次 `next()` 不受影响，仍返回原本的元素；下一次 `previous()` 则返回刚插入的新元素。这次调用会让 {{Jref java.util.ListIterator#nextIndex}} 与 {{Jref java.util.ListIterator#previousIndex}} 报告的下标都加一。如果列表原本为空，新元素会成为列表里唯一的元素。

## 参数

<dl class="api-list">
<dt><code>element</code></dt>
<dd>要插入列表的元素。元素类型必须与列表兼容，否则可能抛 <code>ClassCastException</code> 或 <code>IllegalArgumentException</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| 这个列表迭代器不支持 `add` 操作 | `UnsupportedOperationException` |
| 指定元素的类型不允许加入该列表 | `ClassCastException` |
| 指定元素的某些方面不允许加入该列表 | `IllegalArgumentException` |

## 示例

<!-- doctest java/util/ListIterator/ListIteratorJob075.java#add-basic -->
```java
{
    List<String> list = letters("a", "c");
    ListIterator<String> it = list.listIterator(1);
    System.out.println("add 前 previousIndex=" + it.previousIndex()
            + "，nextIndex=" + it.nextIndex());
// => add 前 previousIndex=0，nextIndex=1
    it.add("b");
    System.out.println("在 \"a\" 与 \"c\" 之间 add(\"b\") -> " + list);
// => 在 "a" 与 "c" 之间 add("b") -> [a, b, c]
    System.out.println("add 后 previousIndex=" + it.previousIndex()
            + "，nextIndex=" + it.nextIndex());
// => add 后 previousIndex=1，nextIndex=2
    System.out.println("add 后 previous() -> " + it.previous());
// => add 后 previous() -> b
    System.out.println("再 next() -> " + it.next() + "，继续 next() -> " + it.next());
// => 再 next() -> b，继续 next() -> c
    List<String> empty = letters();
    ListIterator<String> emptyIt = empty.listIterator();
    emptyIt.add("only");
    System.out.println("空列表 add 后 -> " + empty);
// => 空列表 add 后 -> [only]
    List<String> fixed = Collections.unmodifiableList(letters("x"));
    try {
        fixed.listIterator().add("y");
    } catch (UnsupportedOperationException e) {
        System.out.println("不可修改列表 add -> " + e.getClass().getSimpleName());
// => 不可修改列表 add -> UnsupportedOperationException
    }
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.ListIterator#add}}

## 参见

- {{Jref java.util.ListIterator#set}}：替换最后返回的元素，而不是插入新元素
- {{Jref java.util.ListIterator#remove}}：删除最后返回的元素
- {{Jref java.util.ListIterator#nextIndex}}：`add` 后游标下标加一
- [`ListIterator`](../index.md) —— 这个接口的全部成员
