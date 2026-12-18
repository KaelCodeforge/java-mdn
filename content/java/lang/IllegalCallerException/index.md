---
title: IllegalCallerException
compat: java.lang.IllegalCallerException
---

# IllegalCallerException

**`IllegalCallerException`** 表示某个方法被不合适的调用方调用了：方法本身可以被访问、参数也合法，但发起的调用方身份不符合要求。

```java
public class IllegalCallerException extends RuntimeException
```

## 描述

`IllegalCallerException` 在被不合适（inappropriate）的调用方调用时抛出。它通常用于**调用者敏感**的方法：方法内部会检查当前调用链上的调用方是谁（例如哪个类、哪个模块），如果不允许这个调用方使用，就主动抛出该异常拒绝调用。

**标准库中的例子。** `StackWalker.getCallerClass()` 要求存在调用者帧：如果配置了 `Option.RETAIN_CLASS_REFERENCE` 后直接在调用栈最底层（例如 `main` 方法里）调用它，没有更上一层的调用者可以返回，就会抛出 `IllegalCallerException`。`Module.addExports` 等方法也要求调用方就是当前模块本身，否则抛出它。

**它是非受检异常。** `IllegalCallerException` 继承自 `RuntimeException`，不需要在方法签名里声明 `throws`。它表示的是调用关系上的限制，而不是普通业务状态。

**与访问权限异常的区别：**

| 异常 | 关注点 |
|---|---|
| `IllegalCallerException` | “谁在调用”这个身份不符合方法要求，通常在调用者检查失败时由应用或库主动抛出 |
| `IllegalAccessException` / `IllegalAccessError` | 调用方有没有权限访问某个类或成员：前者是反射 API 抛出的受检异常，后者是链接阶段的错误 |
| `IllegalArgumentException` | 传入的参数值不合法，与谁在调用无关 |

**自定义调用者检查。** 常见写法是在受限方法里通过 `StackWalker` 取出调用者，再与允许的类比较；不匹配就抛出 `IllegalCallerException`，并在消息里写明不允许的调用方：

```java
private static final StackWalker WALKER =
        StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE);

public static void restricted() {
    Class<?> caller = WALKER.getCallerClass();
    if (caller != MyApi.class) {
        throw new IllegalCallerException("不允许的调用方: " + caller.getSimpleName());
    }
    // 只有允许的调用方才能执行到这里
}
```

在方法内部调用 `getCallerClass()` 得到的是调用该方法的那个方法的声明类；如果这个方法本身就是调用栈最底层（没有调用者帧），则直接抛出 `IllegalCallerException`。

**构造对象。** 它有四个构造器：无参、仅详细消息、同时指定消息与 cause、仅指定 cause，消息与 cause 都允许为 `null`，详见 [`IllegalCallerException(...)`](constructors/)。

## 示例

**存在调用者帧时取得调用者**

<!-- doctest java/lang/IllegalCallerException/IllegalCallerExceptionBasics.java#caller-frame-available -->
```java
class Probe {
    Class<?> whoCalledMe() {
        return StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass();
    }
}
System.out.println("getCallerClass() 返回调用者 -> " + new Probe().whoCalledMe().getSimpleName());
// => getCallerClass() 返回调用者 -> IllegalCallerExceptionBasics
```
<!-- /doctest -->

**调用栈最底层没有调用者帧**

<!-- doctest java/lang/IllegalCallerException/IllegalCallerExceptionBasics.java#no-caller-frame -->
```java
try {
    StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass();
} catch (IllegalCallerException e) {
    System.out.println("main 顶层直接调用 -> " + e.getClass().getName());
// => main 顶层直接调用 -> java.lang.IllegalCallerException
    System.out.println("异常消息 -> " + e.getMessage());
// => 异常消息 -> no caller frame
}
```
<!-- /doctest -->

**自定义调用者检查通过**

<!-- doctest java/lang/IllegalCallerException/IllegalCallerExceptionBasics.java#custom-caller-check -->
```java
class Guard {
    void check() {
        Class<?> caller = StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass();
        if (caller != IllegalCallerExceptionBasics.class) {
            throw new IllegalCallerException("不允许的调用方: " + caller.getSimpleName());
        }
    }
}
new Guard().check();
System.out.println("来自本类的调用 -> 通过");
// => 来自本类的调用 -> 通过
```
<!-- /doctest -->

**自定义调用者检查拒绝其他调用方**

<!-- doctest java/lang/IllegalCallerException/IllegalCallerExceptionBasics.java#custom-caller-rejected -->
```java
class Guard2 {
    void check() {
        Class<?> caller = StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE).getCallerClass();
        if (caller != IllegalCallerExceptionBasics.class) {
            throw new IllegalCallerException("不允许的调用方: " + caller.getSimpleName());
        }
    }
}
class Intruder {
    void call(Guard2 guard) {
        guard.check();
    }
}
try {
    new Intruder().call(new Guard2());
} catch (IllegalCallerException e) {
    System.out.println("Intruder 调用被拒绝 -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
// => Intruder 调用被拒绝 -> IllegalCallerException: 不允许的调用方: Intruder
}
```
<!-- /doctest -->

{{Members java.lang.IllegalCallerException}}

## 版本兼容性

{{Compat java.lang.IllegalCallerException}}

{{MemberCompat java.lang.IllegalCallerException}}

## 参见

- [`java.lang`](../index.md) —— 本包全部类型
- [`RuntimeException`](../RuntimeException/index.md) —— 直接父类
- [`StackWalker`](../StackWalker/index.md) —— 查看调用栈、取得调用者所在的类
- {{Jref java.lang.StackWalker#getCallerClass}} —— 取调用者，没有调用者帧时抛出本异常
- [`IllegalAccessException`](../IllegalAccessException/index.md) —— 反射访问权限不足时抛出
