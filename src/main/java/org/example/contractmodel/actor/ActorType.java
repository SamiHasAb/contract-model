
package org.example.contractmodel.actor;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;


/**
 * Defines whether the actor is an organisation or a natural person
 * 
 */
@Generated("jsonschema2pojo")
public enum ActorType {

    LEGAL_ENTITY("LEGAL_ENTITY"),
    NATURAL_PERSON("NATURAL_PERSON");
    private final String value;
    private final static Map<String, ActorType> CONSTANTS = new HashMap<String, ActorType>();

    static {
        for (ActorType c: values()) {
            CONSTANTS.put(c.value, c);
        }
    }

    ActorType(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return this.value;
    }

    @JsonValue
    public String value() {
        return this.value;
    }

    @JsonCreator
    public static ActorType fromValue(String value) {
        ActorType constant = CONSTANTS.get(value);
        if (constant == null) {
            throw new IllegalArgumentException(value);
        } else {
            return constant;
        }
    }

}
