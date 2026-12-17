package se.sundsvall.forms.integration.db.model;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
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
 * A file, for example a doctor's certificate. Owned by the entity that has the attachments (for example
 * FormDataEntity).
 */
@Entity
@Table(name = "attachment")
public class AttachmentEntity {

	@Id
	@UuidGenerator
	@Column(name = "id")
	private String id;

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

	public static AttachmentEntity create() {
		return new AttachmentEntity();
	}

	public String getId() {
		return id;
	}

	public void setId(final String id) {
		this.id = id;
	}

	public AttachmentEntity withId(final String id) {
		this.id = id;
		return this;
	}

	public String getAttachmentType() {
		return attachmentType;
	}

	public void setAttachmentType(final String attachmentType) {
		this.attachmentType = attachmentType;
	}

	public AttachmentEntity withAttachmentType(final String attachmentType) {
		this.attachmentType = attachmentType;
		return this;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(final String fileName) {
		this.fileName = fileName;
	}

	public AttachmentEntity withFileName(final String fileName) {
		this.fileName = fileName;
		return this;
	}

	public String getContentType() {
		return contentType;
	}

	public void setContentType(final String contentType) {
		this.contentType = contentType;
	}

	public AttachmentEntity withContentType(final String contentType) {
		this.contentType = contentType;
		return this;
	}

	public Long getSizeBytes() {
		return sizeBytes;
	}

	public void setSizeBytes(final Long sizeBytes) {
		this.sizeBytes = sizeBytes;
	}

	public AttachmentEntity withSizeBytes(final Long sizeBytes) {
		this.sizeBytes = sizeBytes;
		return this;
	}

	public Blob getContent() {
		return content;
	}

	public void setContent(final Blob content) {
		this.content = content;
	}

	public AttachmentEntity withContent(final Blob content) {
		this.content = content;
		return this;
	}

	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(final OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public AttachmentEntity withCreatedAt(final OffsetDateTime createdAt) {
		this.createdAt = createdAt;
		return this;
	}

	@PrePersist
	void prePersist() {
		createdAt = now(systemDefault()).truncatedTo(MILLIS);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, attachmentType, fileName, contentType, sizeBytes, createdAt);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null || getClass() != obj.getClass()) {
			return false;
		}
		AttachmentEntity other = (AttachmentEntity) obj;
		return Objects.equals(id, other.id) && Objects.equals(attachmentType, other.attachmentType)
			&& Objects.equals(fileName, other.fileName) && Objects.equals(contentType, other.contentType) && Objects.equals(sizeBytes, other.sizeBytes)
			&& Objects.equals(createdAt, other.createdAt);
	}

	@Override
	public String toString() {
		return "AttachmentEntity [id=" + id + ", attachmentType=" + attachmentType + ", fileName=" + fileName
			+ ", contentType=" + contentType + ", sizeBytes=" + sizeBytes + ", createdAt=" + createdAt + "]";
	}
}
