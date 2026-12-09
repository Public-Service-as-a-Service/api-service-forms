CREATE TABLE form (
    id VARCHAR(36) NOT NULL,
    municipality_id VARCHAR(255) NOT NULL,
    form_key VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    owner VARCHAR(255),
    target_namespace VARCHAR(255),
    target_case_type VARCHAR(255),
    created_at DATETIME(6),
    PRIMARY KEY (id),
    CONSTRAINT uq_form_municipality_id_form_key UNIQUE (municipality_id, form_key)
);

CREATE TABLE form_version
(
    id           VARCHAR(36) NOT NULL,
    form_id      VARCHAR(36) NOT NULL,
    version      INT         NOT NULL,
    status       VARCHAR(255) NOT NULL,
    json_schema  LONGTEXT,
    ui_schema    LONGTEXT,
    created_at   DATETIME(6),
    published_at DATETIME(6),
    PRIMARY KEY (id),
    CONSTRAINT uq_form_version_form_id_version UNIQUE (form_id, version),
    CONSTRAINT fk_form_version_form_id FOREIGN KEY (form_id) REFERENCES form (id) ON DELETE CASCADE
);

CREATE TABLE form_question (
    id VARCHAR(36) NOT NULL,
    form_version_id VARCHAR(36) NOT NULL,
    name VARCHAR(255) NOT NULL,
    position INT NOT NULL,
    type VARCHAR(255) NOT NULL,
    label VARCHAR(255) NOT NULL,
    help_text LONGTEXT,
    placeholder VARCHAR(255),
    widget VARCHAR(255),
    options LONGTEXT,
    required BOOLEAN DEFAULT FALSE,
    show_if_question_id VARCHAR(36),
    show_if_value VARCHAR(255),
    PRIMARY KEY (id),
    CONSTRAINT uq_form_question_form_version_id_name UNIQUE (form_version_id, name),
    CONSTRAINT fk_form_question_form_version_id FOREIGN KEY (form_version_id) REFERENCES form_version (id) ON DELETE CASCADE,
    CONSTRAINT fk_form_question_show_if_question_id FOREIGN KEY (show_if_question_id) REFERENCES form_question (id) ON DELETE SET NULL
);

CREATE TABLE form_data (
    id varchar(36) NOT NULL,
    form_version_id VARCHAR(36) NOT NULL,
    status VARCHAR(255) NOT NULL,
    data LONGTEXT NOT NULL,
    submitted_by VARCHAR(100),
    created_at DATETIME(6) NOT NULL,
    updated_at DATETIME(6) NOT NULL,
    submitted_at DATETIME(6),
    PRIMARY KEY (id),
    CONSTRAINT fk_form_data_form_version_id FOREIGN KEY (form_version_id) REFERENCES form_version (id),
    INDEX idx_form_data_status_submitted_at (status, submitted_at)
);
