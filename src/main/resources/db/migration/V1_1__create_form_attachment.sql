CREATE TABLE form_attachment (
                                 id VARCHAR(36) NOT NULL,
                                 form_data_id VARCHAR(36) NOT NULL,
                                 attachment_type VARCHAR(255) NOT NULL,
                                 file_name VARCHAR(255) NOT NULL,
                                 content_type VARCHAR(255) NOT NULL,
                                 size_bytes BIGINT NOT NULL,
                                 content LONGBLOB NOT NULL,
                                 created_at DATETIME(6),
                                 PRIMARY KEY (id),
                                 CONSTRAINT fk_form_attachment_form_data_id FOREIGN KEY (form_data_id) REFERENCES form_data (id) ON DELETE CASCADE,
                                 INDEX idx_form_attachment_form_data_id (form_data_id)
);