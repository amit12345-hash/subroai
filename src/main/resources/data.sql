INSERT INTO claim (claim_number, claimant_name, loss_date, loss_description, liability_indicator, third_party_involved, third_party_name, third_party_policy_number, third_party_contact, severity_level, estimated_loss_amount, status) VALUES
('CLM-1001', 'A. Patel', '2026-06-01', 'Rear-end collision with delivery truck', 'THIRD_PARTY', true, 'BlueStar Logistics Ltd', 'POL-88421', 'claims@bluestarlogistics.com', 'HIGH', 180000.0, 'NEW'),
('CLM-1002', 'M. Chen', '2026-06-03', 'Slip and fall in retail store', 'NO_FAULT', false, null, null, null, 'MEDIUM', 42000.0, 'NEW'),
('CLM-1003', 'R. Gomez', '2026-06-05', 'Vehicle impact involving utility pole', 'THIRD_PARTY', true, 'Metro Transit Services', 'POL-77312', 'triage@metrotransit.com', 'HIGH', 210000.0, 'NEW');
