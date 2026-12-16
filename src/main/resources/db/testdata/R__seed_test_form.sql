-- Testdata for local development. Should never be in db/migration
-- Use profile "local" to reach data

SET
@municipality_id = '2281';
SET
@json_schema = '{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "title": "LoP testformulär",
  "type": "object",
  "required": ["fornamn", "efternamn"],
  "properties": {
    "fornamn":     { "type": "string", "title": "Förnamn", "minLength": 1 },
    "efternamn":   { "type": "string", "title": "Efternamn", "minLength": 1 }
    "intygande":   { "type": "boolean", "title": "Jag intygar att uppgifterna stämmer" }
  }
}';
SET
@ui_schema = '{
  "ui:order": ["fornamn", "efternamn", "intygande"],
  "epost": { "ui:placeholder": "namn@exempel.se" },
  "beskrivning": { "ui:widget": "textarea" }
}';
SET
@json_schema_draft = '{
  "$schema": "https://json-schema.org/draft/2020-12/schema",
  "title": "LoP testformulär (UTKAST)",
  "type": "object",
  "required": ["fornamn", "efternamn"],
  "properties": {
    "fornamn":     { "type": "string", "title": "Förnamn", "minLength": 1 },
    "efternamn":   { "type": "string", "title": "Efternamn", "minLength": 1 },
    "telefon":     { "type": "string", "title": "Telefon" },
    "intygande":   { "type": "boolean", "title": "Jag intygar att uppgifterna stämmer" }
  }
}';

-- ------------------
-- ---- FORMS -------
-- ------------------
INSERT
    INTO
        form(
            id,
            municipality_id,
            form_key,
            name,
            description,
            owner,
            target_role,
            target_namespace,
            target_case_type,
            created_at
        )
    VALUES(
        '5eed0000-0000-4000-8000-000000000001',
        @municipality_id,
        'test-lop-publicerad',
        'LoP testformulär',
        'Fall 1: en publicerad version',
        'testdata',
        'EMPLOYEE',
        'LOP',
        'TEST',
        NOW(6)
    ),
    (
        '5eed0000-0000-4000-8000-000000000002',
        @municipality_id,
        'test-lop-publicerad-och-utkast',
        'LoP testformulär med utkast',
        'Fall 2: publicerad version + utkast',
        'testdata',
        'MANAGER',
        'LOP',
        'TEST',
        NOW(6)
    ),
    (
        '5eed0000-0000-4000-8000-000000000003',
        @municipality_id,
        'test-lop-bara-utkast',
        'LoP testformulär bara utkast',
        'Fall 3: bara utkast, ska ge 404',
        'testdata',
        'EMPLOYEE',
        'LOP',
        'TEST',
        NOW(6)
    ) ON
    DUPLICATE KEY UPDATE
        name =
    VALUES(name),
    description =
VALUES(description),
target_role =
VALUE(target_role);

-- ------------------
-- FORM VERSIONS ---
-- ------------------
INSERT
    INTO
        form_version(
            id,
            form_id,
            version,
            status,
            json_schema,
            ui_schema,
            created_at,
            published_at
        )
    VALUES(
        '5eed0000-0000-4000-8000-000000000101',
        '5eed0000-0000-4000-8000-000000000001',
        1,
        'PUBLISHED',
        @json_schema,
        @ui_schema,
        NOW(6),
        NOW(6)
    ),
    (
        '5eed0000-0000-4000-8000-000000000201',
        '5eed0000-0000-4000-8000-000000000002',
        1,
        'PUBLISHED',
        @json_schema,
        @ui_schema,
        NOW(6),
        NOW(6)
    ),
    (
        '5eed0000-0000-4000-8000-000000000202',
        '5eed0000-0000-4000-8000-000000000002',
        2,
        'DRAFT',
        @json_schema_draft,
        @ui_schema,
        NOW(6),
        NULL
    ),
    (
        '5eed0000-0000-4000-8000-000000000301',
        '5eed0000-0000-4000-8000-000000000003',
        1,
        'DRAFT',
        @json_schema,
        @ui_schema,
        NOW(6),
        NULL
    ) ON
    DUPLICATE KEY UPDATE
        status =
    VALUES(status),
    json_schema =
VALUES(json_schema),
ui_schema =
VALUES(ui_schema),
published_at =
VALUES(published_at);