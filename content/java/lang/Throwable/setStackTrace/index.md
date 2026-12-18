---
title: setStackTrace()
compat: java.lang.Throwable#setStackTrace
---

# setStackTrace()

```java
public void setStackTrace(StackTraceElement[] stackTrace)
```

## 描述

`Throwable` 的 **`setStackTrace`** 方法设置之后由 {{Jref java.lang.Throwable#getStackTrace}} 返回、由 {{Jref java.lang.Throwable#printStackTrace}} 及相关方法打印的栈帧元素。它面向 RPC 框架等高级系统：在构造或反序列化时默认生成的栈回溯之外，允许调用方用自定义的栈帧覆盖它。

如果本异常的栈回溯在创建时被设为不可写（受保护构造器传入 `writableStackTrace = false`），调用这个方法除了校验参数之外没有任何效果。

## 参数

<dl class="api-list">
<dt><code>stackTrace</code></dt>
<dd>要与本异常关联的栈帧数组。调用时会复制这个数组；方法返回后再修改传入的数组，不会影响本异常保存的栈回溯。数组及其中的元素都不能为 <code>null</code>。</dd>
</dl>

## 返回值

没有返回值。

## 异常

| 情况 | 抛出的异常 |
|---|---|
| `stackTrace` 为 `null`，或者数组中任何一个元素为 `null`（元素为 `null` 时消息形如 `stackTrace[0]`） | `NullPointerException` |

## 示例

**替换为自定义栈帧**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#setStackTrace-replace -->
```java
Throwable forged = new Throwable("伪造栈");
StackTraceElement frame = new StackTraceElement("com.example.Fake", "call", "Fake.java", 42);
forged.setStackTrace(new StackTraceElement[]{frame});
StackTraceElement[] forgedTrace = forged.getStackTrace();
System.out.println("长度: " + forgedTrace.length + "，第一条: " + forgedTrace[0]);
// => 长度: 1，第一条: com.example.Fake.call(Fake.java:42)
```
<!-- /doctest -->

**传入的数组会被复制**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#setStackTrace-copy -->
```java
Throwable copiedTrace = new Throwable("复制");
StackTraceElement[] input = new StackTraceElement[]{new StackTraceElement("com.example.A", "one", "A.java", 1)};
copiedTrace.setStackTrace(input);
input[0] = new StackTraceElement("com.example.B", "two", "B.java", 2);
System.out.println("事后改传入数组不影响: " + copiedTrace.getStackTrace()[0].getMethodName());
// => 事后改传入数组不影响: one
```
<!-- /doctest -->

**数组为 null**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#setStackTrace-null -->
```java
Throwable rejectsNull = new Throwable("空数组");
try {
    rejectsNull.setStackTrace(null);
} catch (NullPointerException e) {
    System.out.println("传 null: " + e.getClass().getSimpleName());
// => 传 null: NullPointerException
}
```
<!-- /doctest -->

**数组元素为 null**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#setStackTrace-null-element -->
```java
Throwable rejectsElement = new Throwable("空元素");
try {
    rejectsElement.setStackTrace(new StackTraceElement[]{null});
} catch (NullPointerException e) {
    System.out.println("元素含 null: " + e.getClass().getSimpleName() + " - " + e.getMessage());
// => 元素含 null: NullPointerException - stackTrace[0]
}
```
<!-- /doctest -->

**栈不可写时只校验参数、不生效**

<!-- doctest java/lang/Throwable/ThrowableBasics.java#setStackTrace-not-writable -->
```java
class QuietSet extends Exception {
    QuietSet() {
        super("不可写栈", null, true, false);
    }
}
QuietSet fixed = new QuietSet();
fixed.setStackTrace(new StackTraceElement[]{new StackTraceElement("Fake", "call", "Fake.java", 1)});
System.out.println("不可写时仍为空: " + fixed.getStackTrace().length);
// => 不可写时仍为空: 0
try {
    fixed.setStackTrace(null);
} catch (NullPointerException e) {
    System.out.println("但仍校验参数: " + e.getClass().getSimpleName());
// => 但仍校验参数: NullPointerException
}
```
<!-- /doctest -->

## 版本兼容性

{{Compat java.lang.Throwable#setStackTrace}}

## 参见

- {{Jref java.lang.Throwable#getStackTrace}} —— 读取栈回溯（每次返回副本）
- {{Jref java.lang.Throwable#fillInStackTrace}} —— 重新记录当前栈
- {{Jref java.lang.Throwable#printStackTrace}} —— 按设置的栈帧打印
- [`Throwable`](../index.md) —— 这个类型的全部成员
