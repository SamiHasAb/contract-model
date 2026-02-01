
package org.example.contractmodel.lightproduct;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.processing.Generated;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.contractmodel.common.LanguageAndText;


/**
 * SlimProduct
 * <p>
 * Lightweight representation of a product
 * 
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@JsonPropertyOrder({
    "productCode",
    "productName",
    "modelNumber"
})
@Generated("jsonschema2pojo")
public class LightProduct {

    /**
     * 
     * (Required)
     * 
     */
    @JsonProperty("productCode")
    private String productCode;
    /**
     * 
     * (Required)
     * 
     */
    @JsonProperty("productName")
    private List<LanguageAndText> productName = new ArrayList<LanguageAndText>();
    @JsonProperty("modelNumber")
    private String modelNumber;
    @JsonIgnore
    private Map<String, Object> additionalProperties = new LinkedHashMap<String, Object>();

    /**
     * 
     * (Required)
     * 
     */
    @JsonProperty("productCode")
    public String getProductCode() {
        return productCode;
    }

    /**
     * 
     * (Required)
     * 
     */
    @JsonProperty("productCode")
    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    /**
     * 
     * (Required)
     * 
     */
    @JsonProperty("productName")
    public List<LanguageAndText> getProductName() {
        return productName;
    }

    /**
     * 
     * (Required)
     * 
     */
    @JsonProperty("productName")
    public void setProductName(List<LanguageAndText> productName) {
        this.productName = productName;
    }

    @JsonProperty("modelNumber")
    public String getModelNumber() {
        return modelNumber;
    }

    @JsonProperty("modelNumber")
    public void setModelNumber(String modelNumber) {
        this.modelNumber = modelNumber;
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
        sb.append(LightProduct.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("productCode");
        sb.append('=');
        sb.append(((this.productCode == null)?"<null>":this.productCode));
        sb.append(',');
        sb.append("productName");
        sb.append('=');
        sb.append(((this.productName == null)?"<null>":this.productName));
        sb.append(',');
        sb.append("modelNumber");
        sb.append('=');
        sb.append(((this.modelNumber == null)?"<null>":this.modelNumber));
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
        result = ((result* 31)+((this.modelNumber == null)? 0 :this.modelNumber.hashCode()));
        result = ((result* 31)+((this.productCode == null)? 0 :this.productCode.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.productName == null)? 0 :this.productName.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof LightProduct) == false) {
            return false;
        }
        LightProduct rhs = ((LightProduct) other);
        return (((((this.modelNumber == rhs.modelNumber)||((this.modelNumber!= null)&&this.modelNumber.equals(rhs.modelNumber)))&&((this.productCode == rhs.productCode)||((this.productCode!= null)&&this.productCode.equals(rhs.productCode))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.productName == rhs.productName)||((this.productName!= null)&&this.productName.equals(rhs.productName))));
    }

}
