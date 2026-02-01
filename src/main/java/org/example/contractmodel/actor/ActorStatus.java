
package org.example.contractmodel.actor;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;


/**
 * Current lifecycle status of the actor
 * 
 */
@Generated("jsonschema2pojo")
public enum ActorStatus {

    ACTIVE("ACTIVE"),
    INACTIVE("INACTIVE");
    private final String value;
    private final static Map<String, ActorStatus> CONSTANTS = new HashMap<String, ActorStatus>();

    static {
        for (ActorStatus c: values()) {
            CONSTANTS.put(c.value, c);
        }
    }

    ActorStatus(String value) {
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
    public static ActorStatus fromValue(String value) {
        ActorStatus constant = CONSTANTS.get(value);
        if (constant == null) {
            throw new IllegalArgumentException(value);
        } else {
            return constant;
        }
    }

}
