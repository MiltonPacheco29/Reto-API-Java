package co.com.bancolombia.model.shared.common.value;

import java.util.regex.Pattern;

public class Password extends AbstractString {

    private static final Pattern PASSWORD_REGEX =
            Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&.,;:(){}\\[\\]<>_+=-]).{8,}$");

    public Password(String value) {
        super(value);
        if (!PASSWORD_REGEX.matcher(this.value).matches()) {
            throw new IllegalArgumentException("WEAK_PASSWORD - 400");
        }
    }

    @Override
    public String getValue() {
        return value;
    }
}
