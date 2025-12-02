package ai.healthyoda.pdfcreateapi.service;

import ai.healthyoda.pdfcreateapi.service.exception.PdfGenerationException;
import lombok.RequiredArgsConstructor;
import org.openpdf.pdf.ITextRenderer;
import org.openpdf.text.DocumentException;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.ByteArrayOutputStream;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class PdfGenerationService {

    private final TemplateEngine templateEngine;


    public byte[] generatePdf(String templateBody, Map<String, Object> variables) {
        Objects.requireNonNull(templateBody, "Template must not be null");

        Context context = new Context();
        context.setVariables(variables == null ? Collections.emptyMap() : variables);

        String processedHtml = templateEngine.process(templateBody, context);
        return renderPdf(processedHtml);
    }

    private byte[] renderPdf(String html) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        try {
            ITextRenderer renderer = ITextRenderer.fromString(html);
            renderer.layout();
            renderer.createPDF(outputStream);
            renderer.finishPDF();
            return outputStream.toByteArray();
        } catch (DocumentException e) {
            throw new PdfGenerationException("Failed to render PDF from template", e);
        }
    }

}
