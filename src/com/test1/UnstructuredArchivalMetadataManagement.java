package com.test1;

public class UnstructuredArchivalMetadataManagement {
	private long archivalConfigurationId;
	private long archivalExecutionId;
	private long proposalId;
	private String recordId;
	private String recordName;
	private String recordVersion;
	private String metadataSchemaId;
	private String metadataSchemaVersion;
	private String sourceMetadata;
	private String archivedMetadata;
	private String metadataMappingStrategy;
	private String mandatoryMetadataFields;
	private String missingMetadataFields;
	private String customMetadataAttributes;
	private String metadataEnrichmentEnabled;
	private String metadataPreservationRequired;
	private String metadataTransformationRule;
	private String metadataValidationStatus;

	public UnstructuredArchivalMetadataManagement() {

	}

	public UnstructuredArchivalMetadataManagement(long archivalConfigurationId, long archivalExecutionId,
			long proposalId, String recordId, String recordName, String recordVersion, String metadataSchemaId,
			String metadataSchemaVersion, String sourceMetadata, String archivedMetadata,
			String metadataMappingStrategy, String mandatoryMetadataFields, String missingMetadataFields,
			String customMetadataAttributes, String metadataEnrichmentEnabled, String metadataPreservationRequired,
			String metadataTransformationRule, String metadataValidationStatus) {
		super();
		this.archivalConfigurationId = archivalConfigurationId;
		this.archivalExecutionId = archivalExecutionId;
		this.proposalId = proposalId;
		this.recordId = recordId;
		this.recordName = recordName;
		this.recordVersion = recordVersion;
		this.metadataSchemaId = metadataSchemaId;
		this.metadataSchemaVersion = metadataSchemaVersion;
		this.sourceMetadata = sourceMetadata;
		this.archivedMetadata = archivedMetadata;
		this.metadataMappingStrategy = metadataMappingStrategy;
		this.mandatoryMetadataFields = mandatoryMetadataFields;
		this.missingMetadataFields = missingMetadataFields;
		this.customMetadataAttributes = customMetadataAttributes;
		this.metadataEnrichmentEnabled = metadataEnrichmentEnabled;
		this.metadataPreservationRequired = metadataPreservationRequired;
		this.metadataTransformationRule = metadataTransformationRule;
		this.metadataValidationStatus = metadataValidationStatus;
	}

	public long getArchivalConfigurationId() {
		return archivalConfigurationId;
	}

	public void setArchivalConfigurationId(long archivalConfigurationId) {
		this.archivalConfigurationId = archivalConfigurationId;
	}

	public long getArchivalExecutionId() {
		return archivalExecutionId;
	}

	public void setArchivalExecutionId(long archivalExecutionId) {
		this.archivalExecutionId = archivalExecutionId;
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

	public String getRecordVersion() {
		return recordVersion;
	}

	public void setRecordVersion(String recordVersion) {
		this.recordVersion = recordVersion;
	}

	public String getMetadataSchemaId() {
		return metadataSchemaId;
	}

	public void setMetadataSchemaId(String metadataSchemaId) {
		this.metadataSchemaId = metadataSchemaId;
	}

	public String getMetadataSchemaVersion() {
		return metadataSchemaVersion;
	}

	public void setMetadataSchemaVersion(String metadataSchemaVersion) {
		this.metadataSchemaVersion = metadataSchemaVersion;
	}

	public String getSourceMetadata() {
		return sourceMetadata;
	}

	public void setSourceMetadata(String sourceMetadata) {
		this.sourceMetadata = sourceMetadata;
	}

	public String getArchivedMetadata() {
		return archivedMetadata;
	}

	public void setArchivedMetadata(String archivedMetadata) {
		this.archivedMetadata = archivedMetadata;
	}

	public String getMetadataMappingStrategy() {
		return metadataMappingStrategy;
	}

	public void setMetadataMappingStrategy(String metadataMappingStrategy) {
		this.metadataMappingStrategy = metadataMappingStrategy;
	}

	public String getMandatoryMetadataFields() {
		return mandatoryMetadataFields;
	}

	public void setMandatoryMetadataFields(String mandatoryMetadataFields) {
		this.mandatoryMetadataFields = mandatoryMetadataFields;
	}

	public String getMissingMetadataFields() {
		return missingMetadataFields;
	}

	public void setMissingMetadataFields(String missingMetadataFields) {
		this.missingMetadataFields = missingMetadataFields;
	}

	public String getCustomMetadataAttributes() {
		return customMetadataAttributes;
	}

	public void setCustomMetadataAttributes(String customMetadataAttributes) {
		this.customMetadataAttributes = customMetadataAttributes;
	}

	public String getMetadataEnrichmentEnabled() {
		return metadataEnrichmentEnabled;
	}

	public void setMetadataEnrichmentEnabled(String metadataEnrichmentEnabled) {
		this.metadataEnrichmentEnabled = metadataEnrichmentEnabled;
	}

	public String getMetadataPreservationRequired() {
		return metadataPreservationRequired;
	}

	public void setMetadataPreservationRequired(String metadataPreservationRequired) {
		this.metadataPreservationRequired = metadataPreservationRequired;
	}

	public String getMetadataTransformationRule() {
		return metadataTransformationRule;
	}

	public void setMetadataTransformationRule(String metadataTransformationRule) {
		this.metadataTransformationRule = metadataTransformationRule;
	}

	public String getMetadataValidationStatus() {
		return metadataValidationStatus;
	}

	public void setMetadataValidationStatus(String metadataValidationStatus) {
		this.metadataValidationStatus = metadataValidationStatus;
	}

}
