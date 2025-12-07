package view;

import java.lang.reflect.Method;

public class VisualWrapper {
    private final Object inner;

    public VisualWrapper(Object inner) {
        this.inner = inner;
    }

    public void makeVisible() {
        invokeNoArgs("makeVisible");
    }

    public void makeInvisible() {
        invokeNoArgs("makeInvisible");
    }

    private void invokeNoArgs(String methodName) {
        try {
            Method m = findMethod(inner.getClass(), methodName);
            m.setAccessible(true);
            m.invoke(inner);
        } catch (Exception e) {
            throw new RuntimeException("Wrapper fail on method: " + methodName, e);
        }
    }

    private Method findMethod(Class<?> c, String name) throws NoSuchMethodException {
        while (c != null) {
            try {
                return c.getDeclaredMethod(name);
            } catch (NoSuchMethodException ignored) {}
            c = c.getSuperclass();
        }
        throw new NoSuchMethodException(name);
    }

    public Object raw() {
        return inner;
    }
}

