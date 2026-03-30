package com.dtt.logs.dto.service;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class OtpDTO {
	@NotNull
	@NotEmpty
    private String identifier;
	@NotNull
	@NotEmpty
    private String suid;
	@NotNull
	@NotEmpty
    private String email;

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

	public String getSuid() {
		return suid;
	}

	public void setSuid(String suid) {
		this.suid = suid;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "OtpDTO [identifier=" + identifier + ", suid=" + suid + ", email=" + email + "]";
	}     
}
