package com.test1;

public class UnstructuredArchivalLegalHoldManagement {
	private long legalHoldManagementId;
	private long archivalconfigurationId;
	private long proposalId;
	private String recordId;
	private String recordName;
	private String legalHoldReferenceId;
	private String legalCaseId;
	private String legalCaseName;
	private String legalHoldType;
	private String legalHoldReason;
	private String legalHoldScope;
	private String legalHoldRequestedBy;
	private String legalHoldApprovedBy;
	private String responsibleLegalDepartment;
	private long affectedRecordCount;
	private String legalHoldStartDate;
	private String legalHoldReviewDate;
	private String legalHoldReleaseDate;

	public UnstructuredArchivalLegalHoldManagement() {

	}

	public UnstructuredArchivalLegalHoldManagement(long legalHoldManagementId, long archivalconfigurationId,
			long proposalId, String recordId, String recordName, String legalHoldReferenceId, String legalCaseId,
			String legalCaseName, String legalHoldType, String legalHoldReason, String legalHoldScope,
			String legalHoldRequestedBy, String legalHoldApprovedBy, String responsibleLegalDepartment,
			long affectedRecordCount, String legalHoldStartDate, String legalHoldReviewDate,
			String legalHoldReleaseDate) {
		super();
		this.legalHoldManagementId = legalHoldManagementId;
		this.archivalconfigurationId = archivalconfigurationId;
		this.proposalId = proposalId;
		this.recordId = recordId;
		this.recordName = recordName;
		this.legalHoldReferenceId = legalHoldReferenceId;
		this.legalCaseId = legalCaseId;
		this.legalCaseName = legalCaseName;
		this.legalHoldType = legalHoldType;
		this.legalHoldReason = legalHoldReason;
		this.legalHoldScope = legalHoldScope;
		this.legalHoldRequestedBy = legalHoldRequestedBy;
		this.legalHoldApprovedBy = legalHoldApprovedBy;
		this.responsibleLegalDepartment = responsibleLegalDepartment;
		this.affectedRecordCount = affectedRecordCount;
		this.legalHoldStartDate = legalHoldStartDate;
		this.legalHoldReviewDate = legalHoldReviewDate;
		this.legalHoldReleaseDate = legalHoldReleaseDate;
	}

	public long getLegalHoldManagementId() {
		return legalHoldManagementId;
	}

	public void setLegalHoldManagementId(long legalHoldManagementId) {
		this.legalHoldManagementId = legalHoldManagementId;
	}

	public long getArchivalconfigurationId() {
		return archivalconfigurationId;
	}

	public void setArchivalconfigurationId(long archivalconfigurationId) {
		this.archivalconfigurationId = archivalconfigurationId;
	}

	public long getProposalId() {
		return proposalId;
	}

	public void setProposalId(long proposalId) {
		this.proposalId = proposalId;
	}

	public String getRecordId() {
		return recordId;
	}

	public void setRecordId(String recordId) {
		this.recordId = recordId;
	}

	public String getRecordName() {
		return recordName;
	}

	public void setRecordName(String recordName) {
		this.recordName = recordName;
	}

	public String getLegalHoldReferenceId() {
		return legalHoldReferenceId;
	}

	public void setLegalHoldReferenceId(String legalHoldReferenceId) {
		this.legalHoldReferenceId = legalHoldReferenceId;
	}

	public String getLegalCaseId() {
		return legalCaseId;
	}

	public void setLegalCaseId(String legalCaseId) {
		this.legalCaseId = legalCaseId;
	}

	public String getLegalCaseName() {
		return legalCaseName;
	}

	public void setLegalCaseName(String legalCaseName) {
		this.legalCaseName = legalCaseName;
	}

	public String getLegalHoldType() {
		return legalHoldType;
	}

	public void setLegalHoldType(String legalHoldType) {
		this.legalHoldType = legalHoldType;
	}

	public String getLegalHoldReason() {
		return legalHoldReason;
	}

	public void setLegalHoldReason(String legalHoldReason) {
		this.legalHoldReason = legalHoldReason;
	}

	public String getLegalHoldScope() {
		return legalHoldScope;
	}

	public void setLegalHoldScope(String legalHoldScope) {
		this.legalHoldScope = legalHoldScope;
	}

	public String getLegalHoldRequestedBy() {
		return legalHoldRequestedBy;
	}

	public void setLegalHoldRequestedBy(String legalHoldRequestedBy) {
		this.legalHoldRequestedBy = legalHoldRequestedBy;
	}

	public String getLegalHoldApprovedBy() {
		return legalHoldApprovedBy;
	}

	public void setLegalHoldApprovedBy(String legalHoldApprovedBy) {
		this.legalHoldApprovedBy = legalHoldApprovedBy;
	}

	public String getResponsibleLegalDepartment() {
		return responsibleLegalDepartment;
	}

	public void setResponsibleLegalDepartment(String responsibleLegalDepartment) {
		this.responsibleLegalDepartment = responsibleLegalDepartment;
	}

	public long getAffectedRecordCount() {
		return affectedRecordCount;
	}

	public void setAffectedRecordCount(long affectedRecordCount) {
		this.affectedRecordCount = affectedRecordCount;
	}

	public String getLegalHoldStartDate() {
		return legalHoldStartDate;
	}

	public void setLegalHoldStartDate(String legalHoldStartDate) {
		this.legalHoldStartDate = legalHoldStartDate;
	}

	public String getLegalHoldReviewDate() {
		return legalHoldReviewDate;
	}

	public void setLegalHoldReviewDate(String legalHoldReviewDate) {
		this.legalHoldReviewDate = legalHoldReviewDate;
	}

	public String getLegalHoldReleaseDate() {
		return legalHoldReleaseDate;
	}

	public void setLegalHoldReleaseDate(String legalHoldReleaseDate) {
		this.legalHoldReleaseDate = legalHoldReleaseDate;
	}

}
