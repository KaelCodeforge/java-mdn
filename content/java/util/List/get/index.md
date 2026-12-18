---
title: get()
compat: java.util.List#get
---

# get()

`List` 的 **`get(int)`** 返回列表中指定下标处的元素，下标从 `0` 开始。

```java
public abstract E get(int index)
```

## 参数

<dl class="api-list">
<dt><code>index</code></dt>
<dd>要取出的元素下标，合法范围是 <code>0</code> 到 <code>size() - 1</code>。</dd>
</dl>

## 返回值

返回 `E`：该下标处的元素（就是列表里存的那个引用本身，不复制对象）。`index` 为负数或不小于 `size()` 时抛 `IndexOutOfBoundsException`。

`get` 的时间复杂度取决于实现：`ArrayList`、`Vector` 底层是数组，随机访问是 O(1)；`LinkedList` 需要从头或尾沿着链表走到下标处，耗时与 `index` 成正比。如果调用方不知道具体实现，顺序遍历整个列表应优先使用迭代器或 for-each。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `index` 越界（`index < 0 || index >= size()`） | `IndexOutOfBoundsException` |

## 示例

**按下标取值**

<!-- doctest java/util/List/ListMembersJob048.java#get-basic -->
```java
List<String> getList = new ArrayList<String>(Arrays.asList("a", "b", "c"));
System.out.println("get(0) -> " + getList.get(0));
// => get(0) -> a
System.out.println("get(2) -> " + getList.get(2));
// => get(2) -> c
```
<!-- /doctest -->

**越界情况**

<!-- doctest java/util/List/ListMembersJob048.java#get-out-of-bounds -->
```java
List<String> getErr = new ArrayList<String>(Arrays.asList("a", "b", "c"));
try {
    getErr.get(3);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("get(3) -> " + ex.getClass().getSimpleName());
// => get(3) -> IndexOutOfBoundsException
}
try {
    getErr.get(-1);
} catch (IndexOutOfBoundsException ex) {
    System.out.println("get(-1) -> " + ex.getClass().getSimpleName());
// => get(-1) -> ArrayIndexOutOfBoundsException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.util.List#get}}

## 参见

- {{Jref java.util.List#set}} —— 替换指定位置的元素
- {{Jref java.util.List#size}} —— 决定下标的合法上限
- {{Jref java.util.List#indexOf}} —— 反过来，由元素找下标
- {{Jref java.util.List#listIterator}} —— 顺序遍历时比按下标循环更通用
- [`List`](../index.md) —— 这个类型的全部成员
