package co.com.bancolombia.model.signup.model;

import co.com.bancolombia.model.shared.common.value.Email;
import co.com.bancolombia.model.shared.common.value.Name;
import co.com.bancolombia.model.shared.common.value.Password;
import lombok.Getter;

@Getter
public class SignUp {

    private final Email email;
    private final Password password;
    private final Name name;

    private SignUp(Builder builder) {
        this.email = builder.email;
        this.password = builder.password;
        this.name = builder.name;
        validateMandatoryFields();
    }

    private void validateMandatoryFields() {
        if (email == null || password == null) {
            throw new IllegalArgumentException("MALFORMED_REQUEST - 400");
            //throw new BusinessException(ConstantBusinessException.MALFORMED_REQUEST_EXCEPTION);
        }
    }

    public static class Builder {
        private Email email;
        private Password password;
        private Name name;

        public Builder email(String email) {
            this.email = new Email(email);
            return this;
        }

        public Builder password(String password) {
            this.password = new Password(password);
            return this;
        }

        public Builder name(String name) {
            this.name = new Name(name);
            return this;
        }

        public SignUp build() {
            return new SignUp(this);
        }
    }
}
