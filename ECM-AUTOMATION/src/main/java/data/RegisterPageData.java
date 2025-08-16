package data;

import java.util.Map;

public class RegisterPageData {
    public static final String[][] FIELDS = {
            {"#Input_Email", "label[for='Input_Email']", "Enter your email", "Email *"},
            {"#Input_Password", "label[for='Input_Password']", "Enter your password", "Password *"},
            {"#Input_ConfirmPassword", "label[for='Input_ConfirmPassword']", "Confirm your password", "Confirm Password *"},
            {"#Input_FullName", "label[for='Input_FullName']", "Enter your full name", "Full Name * "},
            {"#Input_PhoneNumber", "label[for='Input_PhoneNumber']", "Enter your phone number", "Phone Number *"},
            {"#Input_Address", "label[for='Input_Address']", "Enter your address", "Address *"}
    };
    public static final Map<String, String> Messages_Required = Map.of(
            "email", "Email is required",
            "password", "Password is required.",
            "fullName", "Full name is required",
            "phoneNumber", "Phone number is required",
            "address", "Address is required"
    );
    public static String[] ExpectedFieldNames = {
            "Input_Email",
            "Input_Password",
            "Input_ConfirmPassword",
            "Input_FullName",
            "Input_PhoneNumber",
            "Input_Address",
            "registerSubmit"
    };

    public static class Password {
        public static String InvalidLength() {
            return "The Password must be at least 6 and at max 100 characters long.";
        }

        public static String ConfirmNotMatch() {
            return "The password and confirmation password do not match.";
        }
    }

    public static class FullName {
        public static String EmptyField() {
            return "Full name is required";
        }

        public static String InvalidFormat() {
            return "Invalid full name format";
        }
    }

    public static class PhoneNumber {
        public static String EmptyField() {
            return "Phone number is required";
        }

        public static String InvalidLength() {
            return "The phone number must be 10 character long";
        }

        public static String InvalidFormat() {
            return "Invalid full name format";
        }
    }

    public static class Address {
        public static String EmptyField() {
            return "Address is required";
        }

        public static String InvalidLength() {
            return "The phone number must be  character long";
        }
    }

}
