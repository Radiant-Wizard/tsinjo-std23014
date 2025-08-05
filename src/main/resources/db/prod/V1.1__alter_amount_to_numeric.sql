-- src/main/resources/db/migration/V1.1__alter_amount_to_numeric.sql

-- Convertir la colonne 'amount' dans la table 'payment'
ALTER TABLE payment ALTER COLUMN amount TYPE numeric(38,0) USING amount::numeric(38,0);

-- Convertir la colonne 'amount' dans la table 'donation'
ALTER TABLE donation ALTER COLUMN amount TYPE numeric(38,0) USING amount::numeric(38,0);

-- Convertir la colonne 'amount' dans la table 'help'
ALTER TABLE help ALTER COLUMN amount TYPE numeric(38,0) USING amount::numeric(38,0);