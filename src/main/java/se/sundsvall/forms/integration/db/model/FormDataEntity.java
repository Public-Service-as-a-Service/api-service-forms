package se.sundsvall.forms.integration.db.model;

import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.TimeZoneStorage;
import org.hibernate.annotations.TimeZoneStorageType;
import org.hibernate.annotations.UuidGenerator;
import se.sundsvall.forms.integration.db.model.enums.FormDataStatus;

import static jakarta.persistence.CascadeType.ALL;
import static java.time.ZoneId.systemDefault;
import static java.time.temporal.ChronoUnit.MILLIS;
import static org.hibernate.type.SqlTypes.LONG32VARCHAR;

@Entity
@Table(name = "form_data",
	indexes = {
		@Index(name = "idx_form_data_status_submitted_at", columnList = "status, submitted_at")
	})
public class FormDataEntity {
	@Id
	@UuidGenerator
	@Column(name = "id")
	private String id;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "form_version_id")
	private FormVersionEntity formVersion;

	@Enumerated(EnumType.STRING)
	@Column(name = "status", nullable = false)
	private FormDataStatus status;

	@JdbcTypeCode(LONG32VARCHAR)
	@Column(name = "data", nullable = false, columnDefinition = "longtext")
	private String data;

	@Column(name = "submitted_by", length = 100)
	private String submittedBy;

	@TimeZoneStorage(TimeZoneStorageType.NORMALIZE)
	@Column(name = "created_at", nullable = false, updatable = false)
	private OffsetDateTime createdAt;

	@TimeZoneStorage(TimeZoneStorageType.NORMALIZE)
	@Column(name = "updated_at", nullable = false)
	private OffsetDateTime updatedAt;

	@TimeZoneStorage(TimeZoneStorageType.NORMALIZE)
	@Column(name = "submitted_at")
	private OffsetDateTime submittedAt;

	@OneToMany(cascade = ALL, orphanRemoval = true)
	@JoinColumn(name = "form_data_id", nullable = false, foreignKey = @ForeignKey(name = "fk_attachment_form_data_id"))
	private List<AttachmentEntity> attachments = new ArrayList<>();

	public static FormDataEntity create() {
		return new FormDataEntity();
	}

	public String getId() {
		return id;
	}

	public void setId(final String id) {
		this.id = id;
	}

	public FormDataEntity withId(final String id) {
		this.id = id;
		return this;
	}

	public FormVersionEntity getFormVersion() {
		return formVersion;
	}

	public void setFormVersion(final FormVersionEntity formVersion) {
		this.formVersion = formVersion;
	}

	public FormDataEntity withFormVersion(final FormVersionEntity formVersion) {
		this.formVersion = formVersion;
		return this;
	}

	public FormDataStatus getStatus() {
		return status;
	}

	public void setStatus(final FormDataStatus status) {
		this.status = status;
	}

	public FormDataEntity withStatus(final FormDataStatus status) {
		this.status = status;
		return this;
	}

	public String getData() {
		return data;
	}

	public void setData(final String data) {
		this.data = data;
	}

	public FormDataEntity withData(final String data) {
		this.data = data;
		return this;
	}

	public String getSubmittedBy() {
		return submittedBy;
	}

	public void setSubmittedBy(final String submittedBy) {
		this.submittedBy = submittedBy;
	}

	public FormDataEntity withSubmittedBy(final String submittedBy) {
		this.submittedBy = submittedBy;
		return this;
	}

	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(final OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public FormDataEntity withCreatedAt(final OffsetDateTime createdAt) {
		this.createdAt = createdAt;
		return this;
	}

	public OffsetDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(final OffsetDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public FormDataEntity withUpdatedAt(final OffsetDateTime updatedAt) {
		this.updatedAt = updatedAt;
		return this;
	}

	public OffsetDateTime getSubmittedAt() {
		return submittedAt;
	}

	public void setSubmittedAt(final OffsetDateTime submittedAt) {
		this.submittedAt = submittedAt;
	}

	public FormDataEntity withSubmittedAt(final OffsetDateTime submittedAt) {
		this.submittedAt = submittedAt;
		return this;
	}

	public List<AttachmentEntity> getAttachments() {
		return attachments;
	}

	public void setAttachments(final List<AttachmentEntity> attachments) {
		this.attachments = attachments;
	}

	public FormDataEntity withAttachments(final List<AttachmentEntity> attachments) {
		this.attachments = attachments;
		return this;
	}

	@PrePersist
	void prePersist() {
		createdAt = OffsetDateTime.now(systemDefault()).truncatedTo(MILLIS);
		updatedAt = createdAt;
	}

	@PreUpdate
	void preUpdate() {
		updatedAt = OffsetDateTime.now(systemDefault()).truncatedTo(MILLIS);
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass())
			return false;
		FormDataEntity that = (FormDataEntity) o;
		return Objects.equals(id, that.id)
			&& Objects.equals(formVersion != null ? formVersion.getId() : null,
				that.formVersion != null ? that.formVersion.getId() : null)
			&& status == that.status && Objects.equals(data, that.data)
			&& Objects.equals(submittedBy, that.submittedBy)
			&& Objects.equals(createdAt, that.createdAt)
			&& Objects.equals(updatedAt, that.updatedAt)
			&& Objects.equals(submittedAt, that.submittedAt);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, formVersion != null ? formVersion.getId() : null, status, data, submittedBy, createdAt, updatedAt, submittedAt);
	}

	@Override
	public String toString() {
		final var builder = new StringBuilder();
		builder.append("FormDataEntity [id=").append(id)
			.append(", formVersion=").append(formVersion != null ? formVersion.getId() : null)
			.append(", status=").append(status)
			.append(", dataLength=").append(data != null ? data.length() : null).append(", submittedBy=").append(submittedBy)
			.append(", createdAt=").append(createdAt)
			.append(", updatedAt=").append(updatedAt)
			.append(", submittedAt=").append(submittedAt)
			.append("]");
		return builder.toString();
	}
}
