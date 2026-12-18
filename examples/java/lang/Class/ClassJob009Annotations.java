import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.AnnotatedType;
import java.util.Arrays;

public class ClassJob009Annotations {

    static void section(String name) {
        System.out.println("@@@ " + name);
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @Inherited
    @interface Marker {
        String value();
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @interface Tag {
        String value();
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @Repeatable(Reps.class)
    @interface Rep {
        String value();
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @interface Reps {
        Rep[] value();
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE_USE)
    @interface TypeUse {
        String value();
    }

    @Marker("base")
    @Tag("t1")
    @Rep("r1")
    @Rep("r2")
    static class Base {
    }

    static class Sub extends Base {
    }

    @Marker("subOwn")
    static class SubWithMarker extends Base {
    }

    interface I1 {
    }

    interface I2 {
    }

    static class Impl implements I1, I2 {
    }

    static class AnnotatedImpl implements @TypeUse("on-i1") I1, I2 {
    }

    static class AnnotatedSuper extends @TypeUse("on-base") Base {
    }

    static String annotationNames(Annotation[] annotations) {
        String[] names = new String[annotations.length];
        for (int i = 0; i < annotations.length; i++) {
            names[i] = annotations[i].annotationType().getSimpleName();
        }
        Arrays.sort(names);
        return Arrays.toString(names);
    }

    public static void main(String[] args) {
        section("getAnnotation-basic");
        Marker direct = Base.class.getAnnotation(Marker.class);
        System.out.println("Base 上的 Marker -> " + (direct == null ? null : direct.value()));
        Marker inherited = Sub.class.getAnnotation(Marker.class);
        System.out.println("Sub 继承 @Inherited 的 Marker -> "
                + (inherited == null ? null : inherited.value()));
        Marker own = SubWithMarker.class.getAnnotation(Marker.class);
        System.out.println("SubWithMarker 自身的 Marker -> " + (own == null ? null : own.value()));
        System.out.println("非 @Inherited 的 Tag 不会从父类继承 -> " + Sub.class.getAnnotation(Tag.class));

        section("getAnnotation-null");
        Class<Marker> noAnnotation = null;
        try {
            Base.class.getAnnotation(noAnnotation);
        } catch (NullPointerException ex) {
            System.out.println("getAnnotation(null) -> " + ex.getClass().getName());
        }

        section("getAnnotations-basic");
        Annotation[] baseAnnotations = Base.class.getAnnotations();
        System.out.println("Base.getAnnotations() -> " + annotationNames(baseAnnotations));
        System.out.println("Sub.getAnnotations() 只含可继承的 -> "
                + annotationNames(Sub.class.getAnnotations()));

        section("getAnnotationsByType-basic");
        Marker[] markers = Base.class.getAnnotationsByType(Marker.class);
        System.out.println("Base 的 Marker 个数 -> " + markers.length + "，值 -> " + markers[0].value());
        Tag[] inheritedTags = Sub.class.getAnnotationsByType(Tag.class);
        System.out.println("Sub 的 Tag 个数（非 @Inherited）-> " + inheritedTags.length);
        Rep[] reps = Base.class.getAnnotationsByType(Rep.class);
        String[] repValues = new String[reps.length];
        for (int i = 0; i < reps.length; i++) {
            repValues[i] = reps[i].value();
        }
        Arrays.sort(repValues);
        System.out.println("Base 的可重复 Rep -> " + Arrays.toString(repValues));

        section("getAnnotationsByType-null");
        Class<Tag> noTag = null;
        try {
            Base.class.getAnnotationsByType(noTag);
        } catch (NullPointerException ex) {
            System.out.println("getAnnotationsByType(null) -> " + ex.getClass().getName());
        }

        section("getDeclaredAnnotation-basic");
        Marker baseDeclared = Base.class.getDeclaredAnnotation(Marker.class);
        System.out.println("Base.getDeclaredAnnotation(Marker) -> "
                + (baseDeclared == null ? null : baseDeclared.value()));
        System.out.println("Sub.getDeclaredAnnotation(Marker) 看不到继承的 -> "
                + Sub.class.getDeclaredAnnotation(Marker.class));
        Marker ownDeclared = SubWithMarker.class.getDeclaredAnnotation(Marker.class);
        System.out.println("SubWithMarker.getDeclaredAnnotation(Marker) -> "
                + (ownDeclared == null ? null : ownDeclared.value()));

        section("getDeclaredAnnotation-null");
        Class<Marker> noMarker = null;
        try {
            Base.class.getDeclaredAnnotation(noMarker);
        } catch (NullPointerException ex) {
            System.out.println("getDeclaredAnnotation(null) -> " + ex.getClass().getName());
        }

        section("getDeclaredAnnotations-basic");
        System.out.println("Base.getDeclaredAnnotations() -> "
                + annotationNames(Base.class.getDeclaredAnnotations()));
        System.out.println("Sub.getDeclaredAnnotations() 个数 -> "
                + Sub.class.getDeclaredAnnotations().length);
        System.out.println("SubWithMarker.getDeclaredAnnotations() -> "
                + annotationNames(SubWithMarker.class.getDeclaredAnnotations()));

        section("getDeclaredAnnotationsByType-basic");
        Rep[] declaredReps = Base.class.getDeclaredAnnotationsByType(Rep.class);
        String[] declaredValues = new String[declaredReps.length];
        for (int i = 0; i < declaredReps.length; i++) {
            declaredValues[i] = declaredReps[i].value();
        }
        Arrays.sort(declaredValues);
        System.out.println("Base.getDeclaredAnnotationsByType(Rep) -> " + Arrays.toString(declaredValues));
        System.out.println("Sub.getDeclaredAnnotationsByType(Marker) 个数 -> "
                + Sub.class.getDeclaredAnnotationsByType(Marker.class).length);
        Marker[] ownDeclaredMarkers = SubWithMarker.class.getDeclaredAnnotationsByType(Marker.class);
        System.out.println("SubWithMarker.getDeclaredAnnotationsByType(Marker) -> "
                + ownDeclaredMarkers[0].value());

        section("getDeclaredAnnotationsByType-null");
        Class<Rep> noRep = null;
        try {
            Base.class.getDeclaredAnnotationsByType(noRep);
        } catch (NullPointerException ex) {
            System.out.println("getDeclaredAnnotationsByType(null) -> " + ex.getClass().getName());
        }

        section("getAnnotatedInterfaces-basic");
        AnnotatedType[] plain = Impl.class.getAnnotatedInterfaces();
        System.out.println("Impl 的接口数 -> " + plain.length);
        System.out.println("顺序与 implements 子句一致 -> "
                + plain[0].getType().getTypeName() + ", " + plain[1].getType().getTypeName());
        System.out.println("Impl 接口上的类型注解数 -> " + plain[0].getAnnotations().length);
        AnnotatedType[] annotated = AnnotatedImpl.class.getAnnotatedInterfaces();
        System.out.println("AnnotatedImpl 第一个接口注解数 -> " + annotated[0].getAnnotations().length);
        System.out.println("AnnotatedImpl 第二个接口注解数 -> " + annotated[1].getAnnotations().length);
        System.out.println("Object.class -> " + Object.class.getAnnotatedInterfaces().length);
        System.out.println("int.class -> " + int.class.getAnnotatedInterfaces().length);

        section("getAnnotatedSuperclass-basic");
        AnnotatedType superType = AnnotatedSuper.class.getAnnotatedSuperclass();
        System.out.println("父类类型 -> " + superType.getType().getTypeName());
        System.out.println("父类上的类型注解数 -> " + superType.getAnnotations().length);
        AnnotatedType baseSuper = Base.class.getAnnotatedSuperclass();
        System.out.println("Base 的父类 -> " + baseSuper.getType().getTypeName());
        System.out.println("Base 父类上的类型注解数 -> " + baseSuper.getAnnotations().length);
        System.out.println("Object.class -> " + Object.class.getAnnotatedSuperclass());
        System.out.println("接口 I1 -> " + I1.class.getAnnotatedSuperclass());
        System.out.println("int.class -> " + int.class.getAnnotatedSuperclass());
        System.out.println("String[].class -> " + String[].class.getAnnotatedSuperclass());
    }
}
