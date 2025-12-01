package co.com.bancolombia.model.shared.common.value;

public class Name extends  AbstractString{

    public Name(String value) {
        super(value, 50);
    }

    @Override
    public String getValue() {
        return value;
    }
}
