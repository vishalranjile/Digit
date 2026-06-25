package digit.application.web.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import org.egov.common.contract.models.Address;
import org.egov.common.contract.models.AuditDetails;
import org.hibernate.validator.constraints.Length;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;
import lombok.Builder;

/**
 * Application
 */
@Validated
@jakarta.annotation.Generated(value = "org.egov.codegen.SpringBootCodegen", date = "2024-09-09T14:51:43.484446283+05:30[Asia/Calcutta]")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BenefitIDResponseBody {
	@JsonProperty("benefit_id")
	private String benefit_id = null;
	 
	@JsonProperty("benefit_name")
	private String benefit_name = null;
	 
	@JsonProperty("schema")
	public String schema;
}
