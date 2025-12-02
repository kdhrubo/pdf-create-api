package ai.healthyoda.pdfcreateapi.api;

import jakarta.validation.constraints.NotBlank;

import java.util.Collections;
import java.util.Map;

public record PdfRenderRequest(
        @NotBlank(message = "Template body is required")
        String template,
        Map<String, Object> variables
) {

    public Map<String, Object> variablesOrEmpty() {
        return variables == null ? Collections.emptyMap() : variables;
    }
}
