package com.votezy.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VoteRequestDTO {
	@NotNull(message="Voter id is required.")
	Long voterId;
	
	@NotNull(message="Candidate id is required.")
	Long candidateId;
	
}
