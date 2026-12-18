/**
 * Boolean 的成员示例：构造器、字段与常用静态/实例方法。
 */
public class BooleanJob060 {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    static void secClassBasics() {
        section("Boolean-basics");
        Boolean boxed = Boolean.valueOf(true);
        boolean primitive = Boolean.parseBoolean("false");
        System.out.println("包装对象: " + boxed + "，拆箱: " + boxed.booleanValue());
        System.out.println("字符串转基本类型: " + primitive + "，再转字符串: " + Boolean.toString(primitive));
    }

    static void secConstructorString() {
        section("constructors-String");
        Boolean fromTrue = new Boolean("True");
        System.out.println("new Boolean(\"True\") -> " + fromTrue);
        System.out.println("new Boolean(\"yes\")  -> " + new Boolean("yes"));
        System.out.println("new Boolean((String) null) -> " + new Boolean((String) null));
        System.out.println("与 Boolean.TRUE 同一对象: " + (fromTrue == Boolean.TRUE));
        System.out.println("与 Boolean.TRUE 值相等: " + fromTrue.equals(Boolean.TRUE));
    }

    static void secConstructorBoolean() {
        section("constructors-boolean");
        Boolean fromTrue = new Boolean(true);
        Boolean fromFalse = new Boolean(false);
        System.out.println("new Boolean(true)  -> " + fromTrue);
        System.out.println("new Boolean(false) -> " + fromFalse);
        System.out.println("与 valueOf(true) 同一对象: " + (fromTrue == Boolean.valueOf(true)));
        System.out.println("与 valueOf(true) 值相等: " + fromTrue.equals(Boolean.valueOf(true)));
    }

    static void secTrue() {
        section("TRUE-value");
        System.out.println("TRUE.booleanValue() -> " + Boolean.TRUE.booleanValue());
        System.out.println("TRUE.toString()     -> " + Boolean.TRUE.toString());
        System.out.println("TRUE == valueOf(true) -> " + (Boolean.TRUE == Boolean.valueOf(true)));
        System.out.println("TRUE.equals(new Boolean(true)) -> " + Boolean.TRUE.equals(new Boolean(true)));
    }

    static void secFalse() {
        section("FALSE-value");
        System.out.println("FALSE.booleanValue() -> " + Boolean.FALSE.booleanValue());
        System.out.println("FALSE.toString()     -> " + Boolean.FALSE.toString());
        System.out.println("FALSE == valueOf(false) -> " + (Boolean.FALSE == Boolean.valueOf(false)));
        System.out.println("FALSE.equals(new Boolean(false)) -> " + Boolean.FALSE.equals(new Boolean(false)));
    }

    static void secType() {
        section("TYPE-primitive");
        System.out.println("Boolean.TYPE.getName()       -> " + Boolean.TYPE.getName());
        System.out.println("Boolean.TYPE.isPrimitive()   -> " + Boolean.TYPE.isPrimitive());
        System.out.println("Boolean.TYPE == boolean.class -> " + (Boolean.TYPE == boolean.class));
        System.out.println("Boolean.class.getName()      -> " + Boolean.class.getName());
    }

    static void secBooleanValue() {
        section("booleanValue-basic");
        Boolean truthy = Boolean.valueOf(true);
        Boolean falsy = Boolean.valueOf(false);
        boolean a = truthy.booleanValue();
        System.out.println("TRUE 拆箱: " + a);
        System.out.println("FALSE 拆箱: " + falsy.booleanValue());
        System.out.println("拆箱结果与解析一致: " + (Boolean.parseBoolean("TrUe") == truthy.booleanValue()));
    }

    static void secCompare() {
        section("compare-cases");
        System.out.println("compare(true, true)   -> " + Boolean.compare(true, true));
        System.out.println("compare(false, false) -> " + Boolean.compare(false, false));
        System.out.println("compare(false, true)  -> " + Boolean.compare(false, true));
        System.out.println("compare(true, false)  -> " + Boolean.compare(true, false));
        System.out.println("与 compareTo 一致: " + (Boolean.compare(false, true) == Boolean.valueOf(false).compareTo(Boolean.valueOf(true))));
    }

    static void secCompareTo() {
        section("compareTo-cases");
        System.out.println("TRUE.compareTo(TRUE)    -> " + Boolean.TRUE.compareTo(Boolean.TRUE));
        System.out.println("FALSE.compareTo(FALSE)  -> " + Boolean.FALSE.compareTo(Boolean.FALSE));
        System.out.println("TRUE.compareTo(FALSE)   -> " + Boolean.TRUE.compareTo(Boolean.FALSE));
        System.out.println("FALSE.compareTo(TRUE)   -> " + Boolean.FALSE.compareTo(Boolean.TRUE));
    }

    static void secCompareToNull() {
        section("compareTo-null");
        try {
            Boolean.TRUE.compareTo(null);
        } catch (NullPointerException e) {
            System.out.println("compareTo(null) 抛: " + e.getClass().getSimpleName());
        }
    }

    static void secEquals() {
        section("equals-same-different");
        Boolean t1 = new Boolean(true);
        Boolean t2 = Boolean.valueOf(true);
        System.out.println("true 与 true 相等: " + t1.equals(t2));
        System.out.println("true 与 false 相等: " + t2.equals(Boolean.FALSE));
        System.out.println("TRUE.equals(TRUE): " + Boolean.TRUE.equals(Boolean.TRUE));
    }

    static void secEqualsNullOther() {
        section("equals-null-other");
        System.out.println("TRUE.equals(null): " + Boolean.TRUE.equals(null));
        System.out.println("TRUE.equals(\"true\"): " + Boolean.TRUE.equals("true"));
        System.out.println("FALSE.equals(Boolean.valueOf(false)): " + Boolean.FALSE.equals(Boolean.valueOf(false)));
    }

    static void secGetBooleanSet() {
        section("getBoolean-set");
        System.setProperty("job060.verbose", "true");
        System.setProperty("job060.upper", "TRUE");
        System.setProperty("job060.other", "yes");
        System.out.println("属性为 \"true\": " + Boolean.getBoolean("job060.verbose"));
        System.out.println("属性为 \"TRUE\": " + Boolean.getBoolean("job060.upper"));
        System.out.println("属性为 \"yes\":  " + Boolean.getBoolean("job060.other"));
    }

    static void secGetBooleanUnset() {
        section("getBoolean-unset");
        System.out.println("不存在的属性: " + Boolean.getBoolean("job060.missing"));
        System.out.println("name 为 null: " + Boolean.getBoolean(null));
        System.out.println("name 为空串:  " + Boolean.getBoolean(""));
    }

    static void secHashCodeInstance() {
        section("hashCode-instance");
        System.out.println("Boolean.TRUE.hashCode()  -> " + Boolean.TRUE.hashCode());
        System.out.println("Boolean.FALSE.hashCode() -> " + Boolean.FALSE.hashCode());
        System.out.println("new Boolean(true).hashCode() 与 TRUE 相同: "
                + (new Boolean(true).hashCode() == Boolean.TRUE.hashCode()));
    }

    static void secHashCodeStatic() {
        section("hashCode-static");
        System.out.println("Boolean.hashCode(true)  -> " + Boolean.hashCode(true));
        System.out.println("Boolean.hashCode(false) -> " + Boolean.hashCode(false));
        System.out.println("与实例方法一致: "
                + (Boolean.hashCode(true) == Boolean.TRUE.hashCode() && Boolean.hashCode(false) == Boolean.FALSE.hashCode()));
    }

    static void secLogicalAnd() {
        section("logicalAnd-truth-table");
        System.out.println("false && false -> " + Boolean.logicalAnd(false, false));
        System.out.println("false && true  -> " + Boolean.logicalAnd(false, true));
        System.out.println("true  && false -> " + Boolean.logicalAnd(true, false));
        System.out.println("true  && true  -> " + Boolean.logicalAnd(true, true));
    }

    static void secLogicalOr() {
        section("logicalOr-truth-table");
        System.out.println("false || false -> " + Boolean.logicalOr(false, false));
        System.out.println("false || true  -> " + Boolean.logicalOr(false, true));
        System.out.println("true  || false -> " + Boolean.logicalOr(true, false));
        System.out.println("true  || true  -> " + Boolean.logicalOr(true, true));
    }

    static void secLogicalXor() {
        section("logicalXor-truth-table");
        System.out.println("false ^ false -> " + Boolean.logicalXor(false, false));
        System.out.println("false ^ true  -> " + Boolean.logicalXor(false, true));
        System.out.println("true  ^ false -> " + Boolean.logicalXor(true, false));
        System.out.println("true  ^ true  -> " + Boolean.logicalXor(true, true));
    }

    static void secParseBooleanTrue() {
        section("parseBoolean-true");
        System.out.println("parseBoolean(\"true\")  -> " + Boolean.parseBoolean("true"));
        System.out.println("parseBoolean(\"True\")  -> " + Boolean.parseBoolean("True"));
        System.out.println("parseBoolean(\"TRUE\")  -> " + Boolean.parseBoolean("TRUE"));
        System.out.println("parseBoolean(\"tRuE\")  -> " + Boolean.parseBoolean("tRuE"));
    }

    static void secParseBooleanFalse() {
        section("parseBoolean-false");
        System.out.println("parseBoolean(\"false\") -> " + Boolean.parseBoolean("false"));
        System.out.println("parseBoolean(\"yes\")   -> " + Boolean.parseBoolean("yes"));
        System.out.println("parseBoolean(\" true \") -> " + Boolean.parseBoolean(" true "));
        System.out.println("parseBoolean(null)    -> " + Boolean.parseBoolean(null));
    }

    static void secToStringInstance() {
        section("toString-instance");
        Boolean t = Boolean.valueOf(true);
        Boolean f = new Boolean(false);
        System.out.println("t.toString() -> " + t.toString());
        System.out.println("f.toString() -> " + f.toString());
        System.out.println("字符串拼接隐式调用: " + f);
    }

    static void secToStringStatic() {
        section("toString-static");
        System.out.println("Boolean.toString(true)  -> " + Boolean.toString(true));
        System.out.println("Boolean.toString(false) -> " + Boolean.toString(false));
        System.out.println("与实例方法一致: " + Boolean.toString(true).equals(Boolean.TRUE.toString()));
    }

    static void secValueOfBoolean() {
        section("valueOf-boolean");
        Boolean t = Boolean.valueOf(true);
        Boolean f = Boolean.valueOf(false);
        System.out.println("valueOf(true)  == Boolean.TRUE:  " + (t == Boolean.TRUE));
        System.out.println("valueOf(false) == Boolean.FALSE: " + (f == Boolean.FALSE));
        System.out.println("valueOf(true) 值: " + t + "，valueOf(false) 值: " + f);
    }

    static void secValueOfString() {
        section("valueOf-String");
        Boolean t = Boolean.valueOf("true");
        Boolean mixed = Boolean.valueOf("TrUe");
        Boolean other = Boolean.valueOf("yes");
        System.out.println("valueOf(\"true\") == Boolean.TRUE:  " + (t == Boolean.TRUE));
        System.out.println("valueOf(\"TrUe\") == Boolean.TRUE:  " + (mixed == Boolean.TRUE));
        System.out.println("valueOf(\"yes\")  == Boolean.FALSE: " + (other == Boolean.FALSE));
        System.out.println("valueOf((String) null) == Boolean.FALSE: " + (Boolean.valueOf((String) null) == Boolean.FALSE));
    }

    public static void main(String[] args) {
        secClassBasics();
        secConstructorString();
        secConstructorBoolean();
        secTrue();
        secFalse();
        secType();
        secBooleanValue();
        secCompare();
        secCompareTo();
        secCompareToNull();
        secEquals();
        secEqualsNullOther();
        secGetBooleanSet();
        secGetBooleanUnset();
        secHashCodeInstance();
        secHashCodeStatic();
        secLogicalAnd();
        secLogicalOr();
        secLogicalXor();
        secParseBooleanTrue();
        secParseBooleanFalse();
        secToStringInstance();
        secToStringStatic();
        secValueOfBoolean();
        secValueOfString();
    }
}
