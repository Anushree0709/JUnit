import java.beans.Transient;

import org.junit.*;

public class addTest {
    @Test
    public void testAddNumbers() {
        add add_var = new add();
        Assert.assertEquals(5, add_var.addNumbers(2, 3));
        Assert.assertEquals(9, add_var.addNumbers(4,5));
        Assert.assertEquals(-8, add_var.addNumbers(-2, -6));
    }
}