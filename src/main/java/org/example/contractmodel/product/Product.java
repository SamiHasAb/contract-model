
package org.example.contractmodel.product;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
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
import org.example.contractmodel.common.LanguageAndText;


/**
 * Product
 * <p>
 * Represents a product provided or owned by an actor
 * 
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@JsonPropertyOrder({
    "productCode",
    "productName",
    "description",
    "modelNumber",
    "modelName",
    "brand",
    "version",
    "productCategory",
    "productType",
    "status",
    "lifecycleStatus",
    "releaseDate",
    "endOfLifeDate",
    "actorCode",
    "specifications",
    "tags",
    "createdAt",
    "updatedAt"
})
@Generated("jsonschema2pojo")
public class Product {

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
    @JsonProperty("description")
    private List<LanguageAndText> description = new ArrayList<LanguageAndText>();
    @JsonProperty("modelNumber")
    private String modelNumber;
    @JsonProperty("modelName")
    private String modelName;
    @JsonProperty("brand")
    private String brand;
    @JsonProperty("version")
    private String version;
    /**
     * High-level classification of the product
     * 
     */
    @JsonProperty("productCategory")
    @JsonPropertyDescription("High-level classification of the product")
    private String productCategory;
    /**
     * Detailed type of the product
     * 
     */
    @JsonProperty("productType")
    @JsonPropertyDescription("Detailed type of the product")
    private String productType;
    /**
     * Indicates whether the product is currently active
     * 
     */
    @JsonProperty("status")
    @JsonPropertyDescription("Indicates whether the product is currently active")
    private Boolean status;
    /**
     * Lifecycle state such as DRAFT, ACTIVE, DISCONTINUED
     * 
     */
    @JsonProperty("lifecycleStatus")
    @JsonPropertyDescription("Lifecycle state such as DRAFT, ACTIVE, DISCONTINUED")
    private String lifecycleStatus;
    @JsonProperty("releaseDate")
    private Date releaseDate;
    @JsonProperty("endOfLifeDate")
    private Date endOfLifeDate;
    /**
     * Reference to the owning or providing actor
     * (Required)
     * 
     */
    @JsonProperty("actorCode")
    @JsonPropertyDescription("Reference to the owning or providing actor")
    private String actorCode;
    /**
     * Key-value technical specifications
     * 
     */
    @JsonProperty("specifications")
    @JsonPropertyDescription("Key-value technical specifications")
    private Specifications specifications;
    @JsonProperty("tags")
    private List<String> tags = new ArrayList<String>();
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

    @JsonProperty("description")
    public List<LanguageAndText> getDescription() {
        return description;
    }

    @JsonProperty("description")
    public void setDescription(List<LanguageAndText> description) {
        this.description = description;
    }

    @JsonProperty("modelNumber")
    public String getModelNumber() {
        return modelNumber;
    }

    @JsonProperty("modelNumber")
    public void setModelNumber(String modelNumber) {
        this.modelNumber = modelNumber;
    }

    @JsonProperty("modelName")
    public String getModelName() {
        return modelName;
    }

    @JsonProperty("modelName")
    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    @JsonProperty("brand")
    public String getBrand() {
        return brand;
    }

    @JsonProperty("brand")
    public void setBrand(String brand) {
        this.brand = brand;
    }

    @JsonProperty("version")
    public String getVersion() {
        return version;
    }

    @JsonProperty("version")
    public void setVersion(String version) {
        this.version = version;
    }

    /**
     * High-level classification of the product
     * 
     */
    @JsonProperty("productCategory")
    public String getProductCategory() {
        return productCategory;
    }

    /**
     * High-level classification of the product
     * 
     */
    @JsonProperty("productCategory")
    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }

    /**
     * Detailed type of the product
     * 
     */
    @JsonProperty("productType")
    public String getProductType() {
        return productType;
    }

    /**
     * Detailed type of the product
     * 
     */
    @JsonProperty("productType")
    public void setProductType(String productType) {
        this.productType = productType;
    }

    /**
     * Indicates whether the product is currently active
     * 
     */
    @JsonProperty("status")
    public Boolean getStatus() {
        return status;
    }

    /**
     * Indicates whether the product is currently active
     * 
     */
    @JsonProperty("status")
    public void setStatus(Boolean status) {
        this.status = status;
    }

    /**
     * Lifecycle state such as DRAFT, ACTIVE, DISCONTINUED
     * 
     */
    @JsonProperty("lifecycleStatus")
    public String getLifecycleStatus() {
        return lifecycleStatus;
    }

    /**
     * Lifecycle state such as DRAFT, ACTIVE, DISCONTINUED
     * 
     */
    @JsonProperty("lifecycleStatus")
    public void setLifecycleStatus(String lifecycleStatus) {
        this.lifecycleStatus = lifecycleStatus;
    }

    @JsonProperty("releaseDate")
    public Date getReleaseDate() {
        return releaseDate;
    }

    @JsonProperty("releaseDate")
    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    @JsonProperty("endOfLifeDate")
    public Date getEndOfLifeDate() {
        return endOfLifeDate;
    }

    @JsonProperty("endOfLifeDate")
    public void setEndOfLifeDate(Date endOfLifeDate) {
        this.endOfLifeDate = endOfLifeDate;
    }

    /**
     * Reference to the owning or providing actor
     * (Required)
     * 
     */
    @JsonProperty("actorCode")
    public String getActorCode() {
        return actorCode;
    }

    /**
     * Reference to the owning or providing actor
     * (Required)
     * 
     */
    @JsonProperty("actorCode")
    public void setActorCode(String actorCode) {
        this.actorCode = actorCode;
    }

    /**
     * Key-value technical specifications
     * 
     */
    @JsonProperty("specifications")
    public Specifications getSpecifications() {
        return specifications;
    }

    /**
     * Key-value technical specifications
     * 
     */
    @JsonProperty("specifications")
    public void setSpecifications(Specifications specifications) {
        this.specifications = specifications;
    }

    @JsonProperty("tags")
    public List<String> getTags() {
        return tags;
    }

    @JsonProperty("tags")
    public void setTags(List<String> tags) {
        this.tags = tags;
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
        sb.append(Product.class.getName()).append('@').append(Integer.toHexString(System.identityHashCode(this))).append('[');
        sb.append("productCode");
        sb.append('=');
        sb.append(((this.productCode == null)?"<null>":this.productCode));
        sb.append(',');
        sb.append("productName");
        sb.append('=');
        sb.append(((this.productName == null)?"<null>":this.productName));
        sb.append(',');
        sb.append("description");
        sb.append('=');
        sb.append(((this.description == null)?"<null>":this.description));
        sb.append(',');
        sb.append("modelNumber");
        sb.append('=');
        sb.append(((this.modelNumber == null)?"<null>":this.modelNumber));
        sb.append(',');
        sb.append("modelName");
        sb.append('=');
        sb.append(((this.modelName == null)?"<null>":this.modelName));
        sb.append(',');
        sb.append("brand");
        sb.append('=');
        sb.append(((this.brand == null)?"<null>":this.brand));
        sb.append(',');
        sb.append("version");
        sb.append('=');
        sb.append(((this.version == null)?"<null>":this.version));
        sb.append(',');
        sb.append("productCategory");
        sb.append('=');
        sb.append(((this.productCategory == null)?"<null>":this.productCategory));
        sb.append(',');
        sb.append("productType");
        sb.append('=');
        sb.append(((this.productType == null)?"<null>":this.productType));
        sb.append(',');
        sb.append("status");
        sb.append('=');
        sb.append(((this.status == null)?"<null>":this.status));
        sb.append(',');
        sb.append("lifecycleStatus");
        sb.append('=');
        sb.append(((this.lifecycleStatus == null)?"<null>":this.lifecycleStatus));
        sb.append(',');
        sb.append("releaseDate");
        sb.append('=');
        sb.append(((this.releaseDate == null)?"<null>":this.releaseDate));
        sb.append(',');
        sb.append("endOfLifeDate");
        sb.append('=');
        sb.append(((this.endOfLifeDate == null)?"<null>":this.endOfLifeDate));
        sb.append(',');
        sb.append("actorCode");
        sb.append('=');
        sb.append(((this.actorCode == null)?"<null>":this.actorCode));
        sb.append(',');
        sb.append("specifications");
        sb.append('=');
        sb.append(((this.specifications == null)?"<null>":this.specifications));
        sb.append(',');
        sb.append("tags");
        sb.append('=');
        sb.append(((this.tags == null)?"<null>":this.tags));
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
        result = ((result* 31)+((this.lifecycleStatus == null)? 0 :this.lifecycleStatus.hashCode()));
        result = ((result* 31)+((this.releaseDate == null)? 0 :this.releaseDate.hashCode()));
        result = ((result* 31)+((this.actorCode == null)? 0 :this.actorCode.hashCode()));
        result = ((result* 31)+((this.description == null)? 0 :this.description.hashCode()));
        result = ((result* 31)+((this.endOfLifeDate == null)? 0 :this.endOfLifeDate.hashCode()));
        result = ((result* 31)+((this.version == null)? 0 :this.version.hashCode()));
        result = ((result* 31)+((this.specifications == null)? 0 :this.specifications.hashCode()));
        result = ((result* 31)+((this.productName == null)? 0 :this.productName.hashCode()));
        result = ((result* 31)+((this.productCategory == null)? 0 :this.productCategory.hashCode()));
        result = ((result* 31)+((this.tags == null)? 0 :this.tags.hashCode()));
        result = ((result* 31)+((this.modelName == null)? 0 :this.modelName.hashCode()));
        result = ((result* 31)+((this.createdAt == null)? 0 :this.createdAt.hashCode()));
        result = ((result* 31)+((this.productCode == null)? 0 :this.productCode.hashCode()));
        result = ((result* 31)+((this.modelNumber == null)? 0 :this.modelNumber.hashCode()));
        result = ((result* 31)+((this.additionalProperties == null)? 0 :this.additionalProperties.hashCode()));
        result = ((result* 31)+((this.brand == null)? 0 :this.brand.hashCode()));
        result = ((result* 31)+((this.productType == null)? 0 :this.productType.hashCode()));
        result = ((result* 31)+((this.status == null)? 0 :this.status.hashCode()));
        result = ((result* 31)+((this.updatedAt == null)? 0 :this.updatedAt.hashCode()));
        return result;
    }

    @Override
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if ((other instanceof Product) == false) {
            return false;
        }
        Product rhs = ((Product) other);
        return ((((((((((((((((((((this.lifecycleStatus == rhs.lifecycleStatus)||((this.lifecycleStatus!= null)&&this.lifecycleStatus.equals(rhs.lifecycleStatus)))&&((this.releaseDate == rhs.releaseDate)||((this.releaseDate!= null)&&this.releaseDate.equals(rhs.releaseDate))))&&((this.actorCode == rhs.actorCode)||((this.actorCode!= null)&&this.actorCode.equals(rhs.actorCode))))&&((this.description == rhs.description)||((this.description!= null)&&this.description.equals(rhs.description))))&&((this.endOfLifeDate == rhs.endOfLifeDate)||((this.endOfLifeDate!= null)&&this.endOfLifeDate.equals(rhs.endOfLifeDate))))&&((this.version == rhs.version)||((this.version!= null)&&this.version.equals(rhs.version))))&&((this.specifications == rhs.specifications)||((this.specifications!= null)&&this.specifications.equals(rhs.specifications))))&&((this.productName == rhs.productName)||((this.productName!= null)&&this.productName.equals(rhs.productName))))&&((this.productCategory == rhs.productCategory)||((this.productCategory!= null)&&this.productCategory.equals(rhs.productCategory))))&&((this.tags == rhs.tags)||((this.tags!= null)&&this.tags.equals(rhs.tags))))&&((this.modelName == rhs.modelName)||((this.modelName!= null)&&this.modelName.equals(rhs.modelName))))&&((this.createdAt == rhs.createdAt)||((this.createdAt!= null)&&this.createdAt.equals(rhs.createdAt))))&&((this.productCode == rhs.productCode)||((this.productCode!= null)&&this.productCode.equals(rhs.productCode))))&&((this.modelNumber == rhs.modelNumber)||((this.modelNumber!= null)&&this.modelNumber.equals(rhs.modelNumber))))&&((this.additionalProperties == rhs.additionalProperties)||((this.additionalProperties!= null)&&this.additionalProperties.equals(rhs.additionalProperties))))&&((this.brand == rhs.brand)||((this.brand!= null)&&this.brand.equals(rhs.brand))))&&((this.productType == rhs.productType)||((this.productType!= null)&&this.productType.equals(rhs.productType))))&&((this.status == rhs.status)||((this.status!= null)&&this.status.equals(rhs.status))))&&((this.updatedAt == rhs.updatedAt)||((this.updatedAt!= null)&&this.updatedAt.equals(rhs.updatedAt))));
    }

}
