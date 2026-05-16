package com.translation.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LLMConfig {
    
    @NotBlank(message = "API endpoint is required")
    private String apiEndpoint;
    
    @NotBlank(message = "API key is required")
    private String apiKey;
    
    @NotBlank(message = "Model name is required")
    private String modelName;
    
    @NotNull(message = "Temperature is required")
    private Double temperature = 0.3;
    
    private Integer maxTokens = 2000;
    
    private Double topP = 1.0;
    
    private Double frequencyPenalty = 0.0;
    
    private Double presencePenalty = 0.0;
}
