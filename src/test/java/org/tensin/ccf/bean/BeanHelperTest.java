package org.tensin.ccf.bean;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

public class BeanHelperTest {

    private static final class TestBean {

        @BeanField
        private String name;

        @BeanField
        private int value;

        public TestBean(final String name, final int value) {
            this.name = name;
            this.value = value;
        }

        @Override
        public boolean equals(final Object obj) {
            return BeanHelper.equals(this, obj);
        }

        @Override
        public int hashCode() {
            return BeanHelper.hashCode(this);
        }

        @Override
        public String toString() {
            return BeanHelper.toString(this);
        }
    }

    @Test
    public void equalsSameValues() {
        TestBean a = new TestBean("test", 42);
        TestBean b = new TestBean("test", 42);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void notEqualsDifferentValues() {
        TestBean a = new TestBean("test", 42);
        TestBean b = new TestBean("other", 42);

        assertNotEquals(a, b);
    }

    @Test
    public void toStringContainsFields() {
        TestBean bean = new TestBean("myName", 99);
        String str = bean.toString();

        assertNotNull(str);
        assertEquals(true, str.toString().contains("myName") || str.contains("99"));
    }

    @Test
    public void equalsNull() {
        TestBean bean = new TestBean("test", 42);
        assertNotEquals(bean, null);
    }

    @Test
    public void equalsSelf() {
        TestBean bean = new TestBean("test", 42);
        assertEquals(bean, bean);
    }

    @Test
    public void equalsDifferentType() {
        TestBean bean = new TestBean("test", 42);
        final String other = "test";

        assertNotEquals(bean, other);
    }
}