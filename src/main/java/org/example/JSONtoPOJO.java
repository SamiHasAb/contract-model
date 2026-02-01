package org.example;

import com.fasterxml.jackson.databind.JsonNode;
import com.sun.codemodel.JCodeModel;
import com.sun.codemodel.JDefinedClass;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jsonschema2pojo.DefaultGenerationConfig;
import org.jsonschema2pojo.Jackson2Annotator;
import org.jsonschema2pojo.SchemaGenerator;
import org.jsonschema2pojo.SchemaMapper;
import org.jsonschema2pojo.SchemaStore;
import org.jsonschema2pojo.SourceType;
import org.jsonschema2pojo.rules.RuleFactory;

public class JSONtoPOJO {

  public static void main(String[] args) throws IOException {

    JSONtoPOJO jsoNtoPOJO = new JSONtoPOJO();
    File outputPath = new File("src/main/java");

    URL actorJsonSource = new File("src/main/resources/actor.json").toURI().toURL();
    URL liteActorJsonSource = new File("src/main/resources/lightActor.json").toURI().toURL();
    URL productJsonSource = new File("src/main/resources/product.json").toURI().toURL();
    URL liteProductJsonSource = new File("src/main/resources/lightProduct.json").toURI().toURL();

    String actorPackageName = "org.example.contractmodel.actor";
    String lightActorPackageName = "org.example.contractmodel.lightactor";
    String productPackageName = "org.example.contractmodel.product";
    String lightProductPackageName = "org.example.contractmodel.lightproduct";

    jsoNtoPOJO.convertJsonSchemaToPOJO(actorJsonSource, outputPath, actorPackageName, "Actor");
    jsoNtoPOJO.convertJsonSchemaToPOJO(liteActorJsonSource, outputPath, lightActorPackageName, "LightActor");
    jsoNtoPOJO.convertJsonSchemaToPOJO(productJsonSource, outputPath, productPackageName, "Product");
    jsoNtoPOJO.convertJsonSchemaToPOJO(liteProductJsonSource, outputPath, lightProductPackageName, "LightProduct");
  }

  private void convertJsonSchemaToPOJO(URL jsonSource, File outputPath, String packageName,
      String className) throws IOException {
    JCodeModel jCodeModel = new JCodeModel();
    DefaultGenerationConfig config = new DefaultGenerationConfig() {
      @Override
      public boolean isGenerateBuilders() {
        return false;
      }

      @Override
      public SourceType getSourceType() {
        return SourceType.JSONSCHEMA; //here you can change the source type
      }

    };

    Jackson2Annotator annotations = new Jackson2Annotator(config) {

      @Override
      public void propertyInclusion(JDefinedClass clazz, JsonNode schema) {
        clazz.annotate(AllArgsConstructor.class);
        clazz.annotate(NoArgsConstructor.class);
        clazz.annotate(Data.class);
        clazz.annotate(Builder.class);
//        clazz.annotate(StringBuilder.class);

      }

    };

    SchemaMapper mapper = new SchemaMapper(new RuleFactory(config, annotations, new SchemaStore()),
        new SchemaGenerator());

    mapper.generate(jCodeModel, className, packageName, jsonSource);

    jCodeModel.build(outputPath);

  }
}