package co.com.bancolombia.model.shared.common.value;

import java.util.regex.Pattern;

public class Email extends AbstractString {

    private static final Pattern EMAIL_REGEX =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    public Email(String value) {
        super(value);
        if (!EMAIL_REGEX.matcher(this.value).matches()) {
            throw new IllegalArgumentException("INVALID_EMAIL_FORMAT - 400");
        }
    }

    @Override
    public String getValue() {
        return value;
    }
}
