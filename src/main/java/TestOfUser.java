import org.junit.Test;

import static org.junit.Assert.assertEquals;

    import org.junit.Test;

import static org.junit.Assert.assertEquals;

    public class TestOfUser {

        @Test
        public void testOfUserName() {
            User user = new User("userName", "userName");
            String actual = user.getUserName();
            String expected = "anders";
            assertEquals(expected, actual);
        }

        @Test
        public void testOfUserPassword() {
            User user = new User("userName", "userName");
            String actual = user.getPassWord();
            String expected = "password17";
            assertEquals(expected, actual);
        }

    }
