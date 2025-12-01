package co.com.bancolombia.model.signin.model;

import co.com.bancolombia.model.shared.common.value.Email;
import co.com.bancolombia.model.shared.common.value.Password;
import lombok.Getter;

@Getter
public class SignIn {

    private final Email email;
    private final Password password;

    public SignIn(Builder builder) {
        this.email = builder.email;
        this.password = builder.password;
        validateMandatoryFields();
    }

    private void validateMandatoryFields() {
        if (email == null || password == null) {
            throw new IllegalArgumentException("MALFORMED_REQUEST - 400");
        }
    }

    public static class Builder {
        private Email email;
        private Password password;

        public Builder email(String email) {
            this.email = new Email(email);
            return this;
        }

        public Builder password(String password) {
            this.password = new Password(password);
            return this;
        }

        public SignIn build() {
            return new SignIn(this);
        }
    }


}
