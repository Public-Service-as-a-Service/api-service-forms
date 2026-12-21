INSERT INTO form (id, municipality_id, form_key, name, owner, target_role, created_at) VALUES
    ('10000000-0000-4000-8000-000000000001', '2281', 'bara-publicerad', 'B formulär publicerat', 'lop', 'EMPLOYEE', NOW(6)),
    ('10000000-0000-4000-8000-000000000002', '2281', 'publicerad-och-utkast', 'A formulär med utkast', 'lop', 'EMPLOYEE', NOW(6)),
    ('10000000-0000-4000-8000-000000000003', '2281', 'bara-utkast', 'C formulär bara utkast', 'lop', 'EMPLOYEE', NOW(6)),
    ('10000000-0000-4000-8000-000000000005', '2262', 'annan-kommun', 'E formulär annan kommun', 'lop', 'EMPLOYEE', NOW(6));

INSERT INTO form_version (id, form_id, version, status, json_schema, ui_schema, created_at, published_at) VALUES
	('20000000-0000-4000-8000-000000000001', '10000000-0000-4000-8000-000000000001', 1, 'PUBLISHED', '{}', '{}', NOW(6), NOW(6)),
	('20000000-0000-4000-8000-000000000002', '10000000-0000-4000-8000-000000000002', 1, 'PUBLISHED', '{}', '{}', NOW(6), NOW(6)),
	('20000000-0000-4000-8000-000000000003', '10000000-0000-4000-8000-000000000002', 2, 'DRAFT', '{}', '{}', NOW(6), NULL),
	('20000000-0000-4000-8000-000000000004', '10000000-0000-4000-8000-000000000003', 1, 'DRAFT', '{}', '{}', NOW(6), NULL),
	('20000000-0000-4000-8000-000000000007', '10000000-0000-4000-8000-000000000005', 1, 'PUBLISHED', '{}', '{}', NOW(6), NOW(6));