package se.sundsvall.forms.integration.db.model;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.sql.Blob;
import java.time.OffsetDateTime;
import java.util.Objects;
import org.hibernate.annotations.TimeZoneStorage;
import org.hibernate.annotations.UuidGenerator;

import static jakarta.persistence.FetchType.LAZY;
import static java.time.OffsetDateTime.now;
import static java.time.ZoneId.systemDefault;
import static java.time.temporal.ChronoUnit.MILLIS;
import static org.hibernate.annotations.TimeZoneStorageType.NORMALIZE;

/**
 * A file that belongs to a form data (draft), for example a doctor's certificate.
 */
@Entity
@Table(name = "form_attachment",
	indexes = {
		@Index(name = "idx_form_attachment_form_data_id", columnList = "form_data_id")
	})
public class FormAttachmentEntity {

	@Id
	@UuidGenerator
	@Column(name = "id")
	private String id;

	@ManyToOne(fetch = LAZY)
	@JoinColumn(name = "form_data_id", nullable = false)
	private FormDataEntity formData;

	@Column(name = "attachment_type", nullable = false)
	private String attachmentType;

	@Column(name = "file_name", nullable = false)
	private String fileName;

	@Column(name = "content_type", nullable = false)
	private String contentType;

	@Column(name = "size_bytes", nullable = false)
	private Long sizeBytes;

	@Lob
	@Basic(fetch = LAZY)
	@Column(name = "content", nullable = false, columnDefinition = "longblob")
	private Blob content;

	@TimeZoneStorage(NORMALIZE)
	@Column(name = "created_at")
	private OffsetDateTime createdAt;

	public static FormAttachmentEntity create() {
		return new FormAttachmentEntity();
	}

	public String getId() {
		return id;
	}

	public void setId(final String id) {
		this.id = id;
	}

	public FormAttachmentEntity withId(final String id) {
		this.id = id;
		return this;
	}

	public FormDataEntity getFormData() {
		return formData;
	}

	public void setFormData(final FormDataEntity formData) {
		this.formData = formData;
	}

	public FormAttachmentEntity withFormData(final FormDataEntity formData) {
		this.formData = formData;
		return this;
	}

	public String getAttachmentType() {
		return attachmentType;
	}

	public void setAttachmentType(final String attachmentType) {
		this.attachmentType = attachmentType;
	}

	public FormAttachmentEntity withAttachmentType(final String attachmentType) {
		this.attachmentType = attachmentType;
		return this;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(final String fileName) {
		this.fileName = fileName;
	}

	public FormAttachmentEntity withFileName(final String fileName) {
		this.fileName = fileName;
		return this;
	}

	public String getContentType() {
		return contentType;
	}

	public void setContentType(final String contentType) {
		this.contentType = contentType;
	}

	public FormAttachmentEntity withContentType(final String contentType) {
		this.contentType = contentType;
		return this;
	}

	public Long getSizeBytes() {
		return sizeBytes;
	}

	public void setSizeBytes(final Long sizeBytes) {
		this.sizeBytes = sizeBytes;
	}

	public FormAttachmentEntity withSizeBytes(final Long sizeBytes) {
		this.sizeBytes = sizeBytes;
		return this;
	}

	public Blob getContent() {
		return content;
	}

	public void setContent(final Blob content) {
		this.content = content;
	}

	public FormAttachmentEntity withContent(final Blob content) {
		this.content = content;
		return this;
	}

	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(final OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public FormAttachmentEntity withCreatedAt(final OffsetDateTime createdAt) {
		this.createdAt = createdAt;
		return this;
	}

	@PrePersist
	void prePersist() {
		createdAt = now(systemDefault()).truncatedTo(MILLIS);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, formDataId(formData), attachmentType, fileName, contentType, sizeBytes, createdAt);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		FormAttachmentEntity other = (FormAttachmentEntity) obj;
		return Objects.equals(id, other.id) && Objects.equals(formDataId(formData), formDataId(other.formData)) && Objects.equals(attachmentType, other.attachmentType)
			&& Objects.equals(fileName, other.fileName) && Objects.equals(contentType, other.contentType) && Objects.equals(sizeBytes, other.sizeBytes)
			&& Objects.equals(createdAt, other.createdAt);
	}

	@Override
	public String toString() {
		return "FormAttachmentEntity [id=" + id + ", formDataId=" + formDataId(formData) + ", attachmentType=" + attachmentType + ", fileName=" + fileName
			+ ", contentType=" + contentType + ", sizeBytes=" + sizeBytes + ", createdAt=" + createdAt + "]";
	}

	private static String formDataId(FormDataEntity formData) {
		return formData != null ? formData.getId() : null;
	}
}
