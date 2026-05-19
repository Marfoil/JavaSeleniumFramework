package helpers;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;
import core.TestContext;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class JsonSchemaValidatorHelper {
    private TestContext testContext;
    static Set<ValidationMessage> validationResult;

    private static InputStream inputStreamFromClasspath(String path) {
        return Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
    }

    public static void checkResponseJsonSchema(String jsonString, String jsonSchemaPath, String schemaVersion) throws IOException {
        JsonSchemaFactory schemaFactory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.valueOf(schemaVersion));
        InputStream schemaStream = new ByteArrayInputStream(TestDataHelper.readJsonSchemaFile(jsonSchemaPath + ".json").getBytes());
        JsonSchema schema = schemaFactory.getSchema(schemaStream);
        InputStream jsonStream = new ByteArrayInputStream(jsonString.getBytes());
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode json = objectMapper.readTree(jsonStream);
        validationResult = schema.validate(json);
        if (!validationResult.isEmpty()) {
            validationResult.forEach(vm -> System.out.println(vm.getMessage()));
        }
        assertThat(validationResult.isEmpty()).isTrue();
    }
}


