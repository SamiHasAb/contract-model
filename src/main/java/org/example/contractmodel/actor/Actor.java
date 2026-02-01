
package org.example.contractmodel.actor;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * Actor
 * <p>
 * Represents an actor such as an organisation or individual involved in a contract
 * 
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@JsonPropertyOrder({
    "actorCode",
    "actorType",
    "status",
    "organisation",
    "createdAt",
    "updatedAt"
})
@Generated("jsonschema2pojo")
public class Actor {

    /**
     * 
     * (Required)
     * 
     */
    @JsonProperty("actorCode")
    private String actorCode;
    /**
     * Defines whether the actor is an organisation or a natural person
     * (Required)
     * 
     */
    @JsonProperty("actorType")
    @JsonPropertyDescription("Defines whether the actor is an organisation or a natural person")
    private ActorType actorType;
    /**
     * Current lifecycle status of the actor
     * 
     */
    @JsonProperty("status")
    @JsonPropertyDescription("Current lifecycle status of the actor")
    private ActorStatus status;
    @JsonProperty("organisation")
    private Organisation organisation;
    @JsonProperty("createdAt")
    private Date createdAt;
    @JsonProperty("updatedAt")
    private Date updatedAt;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * 
     * (Required)
     * 
     */
    @JsonProperty("actorCode")
    public String getActorCode() {
        return actorCode;
    }

    /**
     * 
     * (Required)
     * 
     */
    @JsonProperty("actorCode")
    public void setActorCode(String actorCode) {
        this.actorCode = actorCode;
    }

    /**
     * Defines whether the actor is an organisation or a natural person
     * (Required)
     * 
     */
    @JsonProperty("actorType")
    public ActorType getActorType() {
        return actorType;
    }

    /**
     * Defines whether the actor is an organisation or a natural person
     * (Required)
     * 
     */
    @JsonProperty("actorType")
    public void setActorType(ActorType actorType) {
        this.actorType = actorType;
    }

    /**
     * Current lifecycle status of the actor
     * 
     */
    @JsonProperty("status")
    public ActorStatus getStatus() {
        return status;
    }

    /**
     * Current lifecycle status of the actor
     * 
     */
    @JsonProperty("status")
    public void setStatus(ActorStatus status) {
        this.status = status;
    }

    @JsonProperty("organisation")
    public Organisation getOrganisation() {
        return organisation;
    }

    @JsonProperty("organisation")
    public void setOrganisation(Organisation organisation) {
        this.organisation = organisation;
    }

    @JsonProperty("createdAt")
    public Date getCreatedAt() {
        return createdAt;
    }

    @JsonProperty("createdAt")
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @JsonProperty("updatedAt")
    public Date getUpdatedAt() {
        return updatedAt;
    }

    @JsonProperty("updatedAt")
    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    @JsonAnyGetter
    public Map<String, Object> getAdditionalProperties() {
        return this.additionalProperties;
    }

    @JsonAnySetter
    public void setAdditionalProperty(String name, Object value) {
        this.additionalProperties.put(name, value);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Actor.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("actorCode");
        sb.append('=');
        sb.append(((this.actorCode == null)?"<null>":this.actorCode));
        sb.append(',');
        sb.append("actorType");
        sb.append('=');
        sb.append(((this.actorType == null)?"<null>":this.actorType));
        sb.append(',');
        sb.append("status");
        sb.append('=');
        sb.append(((this.status == null)?"<null>":this.status));
        sb.append(',');
        sb.append("organisation");
        sb.append('=');
        sb.append(((this.organisation == null)?"<null>":this.organisation));
        sb.append(',');
        sb.append("createdAt");
        sb.append('=');
        sb.append(((this.createdAt == null)?"<null>":this.createdAt));
        sb.append(',');
        sb.append("updatedAt");
        sb.append('=');
        sb.append(((this.updatedAt == null)?"<null>":this.updatedAt));
        sb.append(',');
        sb.append("additionalProperties");
        sb.append('=');
        sb.append(((this.additionalProperties == null)?"<null>":this.additionalProperties));
        sb.append(',');
        if (sb.charAt((sb.length()- 1)) == ',') {
            sb.setCharAt((sb.length()- 1), ']');
        } else {
            sb.append(']');
        }
        return sb.toString();
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = ((result* 31)+((this.createdAt == null)? 0 :this.createdAt.hashCode()));
        result = ((result* 31)+((this.actorType == null)? 0 :this.actorType.hashCode()));
        result = ((result* 31)+((this.actorCode == null)? 0 :this.actorCode.hashCode()));
        result = ((result* 31)+((this.organisation == null)? 0 :this.organisation.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.status == null)? 0 :this.status.hashCode()));
        result = ((result* 31)+((this.updatedAt == null)? 0 :this.updatedAt.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof Actor) == false) {
            return false;
        }
        Actor rhs = ((Actor) other);
        return ((((((((this.createdAt == rhs.createdAt)||((this.createdAt!= null)&&this.createdAt.equals(rhs.createdAt)))&&((this.actorType == rhs.actorType)||((this.actorType!= null)&&this.actorType.equals(rhs.actorType))))&&((this.actorCode == rhs.actorCode)||((this.actorCode!= null)&&this.actorCode.equals(rhs.actorCode))))&&((this.organisation == rhs.organisation)||((this.organisation!= null)&&this.organisation.equals(rhs.organisation))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.status == rhs.status)||((this.status!= null)&&this.status.equals(rhs.status))))&&((this.updatedAt == rhs.updatedAt)||((this.updatedAt!= null)&&this.updatedAt.equals(rhs.updatedAt))));
    }

}
