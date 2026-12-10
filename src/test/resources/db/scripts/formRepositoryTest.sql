insert into form
     (id, created_at, municipality_id, form_key, name, description, owner, target_namespace, target_case_type)
values
     ('7d3f6e1a-1b2c-4d5e-8f90-123456789001', NOW(6), '2281', 'sjukfranvaro', 'Anmälan om sjukfrånvaro', 'Formulär för sjukfrånvaro', 'Lön och pension', 'LOP', 'SICK_LEAVE'),
     ('7d3f6e1a-1b2c-4d5e-8f90-123456789002', NOW(6), '2281', 'semester', 'Ansökan om semester', 'Formulär för semester', 'Lön och pension', 'LOP', 'VACATION');
