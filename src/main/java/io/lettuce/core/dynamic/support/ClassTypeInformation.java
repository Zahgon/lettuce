package io.lettuce.core.dynamic.support;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.*;
import java.util.Map.Entry;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.internal.LettuceClassUtils;

/**
 * {@link TypeInformation} for a plain {@link Class}.
 */
@SuppressWarnings({ "unchecked", "rawtypes" })
public class ClassTypeInformation<S> extends TypeDiscoverer<S> {

    public static final ClassTypeInformation<Collection> COLLECTION = new ClassTypeInformation(Collection.class);

    public static final ClassTypeInformation<List> LIST = new ClassTypeInformation(List.class);

    public static final ClassTypeInformation<Set> SET = new ClassTypeInformation(Set.class);

    public static final ClassTypeInformation<Map> MAP = new ClassTypeInformation(Map.class);

    public static final ClassTypeInformation<Object> OBJECT = new ClassTypeInformation(Object.class);

    private static final Map<Class<?>, Reference<ClassTypeInformation<?>>> CACHE = Collections.synchronizedMap(new WeakHashMap<Class<?>, Reference<ClassTypeInformation<?>>>());

    static {
        for (ClassTypeInformation<?> info : Arrays.asList(COLLECTION, LIST, SET, MAP, OBJECT)) {
            CACHE.put(info.getType(), new WeakReference<>(info));
        }
    }

    private final Class<S> type;

    public static <S> ClassTypeInformation<S> from(Class<S> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <S> TypeInformation<S> fromReturnTypeOf(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <S> TypeInformation<S> fromMethodParameter(Method method, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates {@link ClassTypeInformation} for the given type.
     *
     * @param type
     */
    ClassTypeInformation(Class<S> type) {
        super(getUserClass(type), getTypeVariableMap(type));
        this.type = type;
    }

    /**
     * Return the user-defined class for the given class: usually simply the given class, but the original class in case of a
     * CGLIB-generated subclass.
     *
     * @param clazz the class to check
     * @return the user-defined class
     */
    private static Class<?> getUserClass(Class<?> clazz) {
        if (clazz != null && clazz.getName().contains(LettuceClassUtils.CGLIB_CLASS_SEPARATOR)) {
            Class<?> superclass = clazz.getSuperclass();
            if (superclass != null && Object.class != superclass) {
                return superclass;
            }
        }
        return clazz;
    }

    /**
     * Little helper to allow us to create a generified map, actually just to satisfy the compiler.
     *
     * @param type must not be {@code null}.
     * @return
     */
    private static Map<TypeVariable<?>, Type> getTypeVariableMap(Class<?> type) {
        return getTypeVariableMap(type, new HashSet<Type>());
    }

    @SuppressWarnings("deprecation")
    private static Map<TypeVariable<?>, Type> getTypeVariableMap(Class<?> type, Collection<Type> visited) {
        if (visited.contains(type)) {
            return Collections.emptyMap();
        } else {
            visited.add(type);
        }
        Map<TypeVariable, Type> source = GenericTypeResolver.getTypeVariableMap(type);
        Map<TypeVariable<?>, Type> map = new HashMap<>(source.size());
        for (Entry<TypeVariable, Type> entry : source.entrySet()) {
            Type value = entry.getValue();
            map.put(entry.getKey(), entry.getValue());
            if (value instanceof Class) {
                map.putAll(getTypeVariableMap((Class<?>) value, visited));
            }
        }
        return map;
    }

    @Override
    public Class<S> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClassTypeInformation<?> getRawTypeInformation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAssignableFrom(TypeInformation<?> target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
