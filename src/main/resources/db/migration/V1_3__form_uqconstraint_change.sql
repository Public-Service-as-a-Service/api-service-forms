ALTER TABLE form MODIFY owner VARCHAR(255) NOT NULL;

ALTER TABLE form DROP INDEX uq_form_municipality_id_form_key;

ALTER TABLE form ADD CONSTRAINT uq_form_municipality_id_owner_form_key UNIQUE (municipality_id, owner, form_key);