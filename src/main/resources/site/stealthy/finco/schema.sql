CREATE TABLE IF NOT EXISTS type (
    type_id INTEGER PRIMARY KEY AUTOINCREMENT,
    type_name TEXT NOT NULL UNIQUE,

    -- meta data
    created_on INTEGER DEFAULT 0, -- Unix timestamp
    updated_on INTEGER DEFAULT 0 -- Unix timestamp
);


CREATE TABLE IF NOT EXISTS expense (
    expense_id INTEGER PRIMARY KEY AUTOINCREMENT,
    expense_type INTEGER REFERENCES type (type_id),
    expense_reason TEXT DEFAULT "",
    expense_amount FLOAT NOT NULL,

    -- meta data
    created_on INTEGER DEFAULT 0, -- Unix timestamp
    updated_on INTEGER DEFAULT 0 -- Unix timestamp
);

CREATE TABLE IF NOT EXISTS income (
    income_id INTEGER PRIMARY KEY AUTOINCREMENT,
    income_amount FLOAT NOT NULL,

    created_on INTEGER DEFAULT 0, -- Unix timestamp
    updated_on INTEGER DEFAULT 0  -- Unix timestamp
);


CREATE TRIGGER IF NOT EXISTS type_created_on AFTER INSERT ON type FOR EACH ROW
BEGIN
    UPDATE type SET created_on = unixepoch(), updated_on = unixepoch()
    WHERE type_id = new.type_id;
END;

CREATE TRIGGER IF NOT EXISTS expense_created_on AFTER INSERT ON expense FOR EACH ROW
BEGIN
    UPDATE expense SET created_on = unixepoch(), updated_on = unixepoch()
    WHERE expense_id = new.expense_id;
END;

CREATE TRIGGER IF NOT EXISTS income_created_on AFTER INSERT ON income FOR EACH ROW
BEGIN
    UPDATE income SET created_on = unixepoch(), updated_on = unixepoch()
    WHERE income_id = new.income_id;
END;


CREATE TRIGGER IF NOT EXISTS type_updated_on AFTER UPDATE ON type FOR EACH ROW
BEGIN
    UPDATE type SET updated_on = unixepoch()
    WHERE type_id = new.type_id;
END;

CREATE TRIGGER IF NOT EXISTS expense_updated_on AFTER UPDATE ON expense FOR EACH ROW
BEGIN
    UPDATE expense SET updated_on = unixepoch()
    WHERE expense_id = new.expense_id;
END;


CREATE TRIGGER IF NOT EXISTS income_updated_on AFTER UPDATE ON income FOR EACH ROW
BEGIN
    UPDATE income SET updated_on = unixepoch()
    WHERE icome_id = new.icome_id;
END;


-- views
CREATE VIEW IF NOT EXISTS expenses_this_month AS
    SELECT strftime('%d/%m/%Y %I:%M %p', expense.created_on, 'unixepoch') AS expense_date, 
        type_name,
        expense_amount,
        expense_reason
    FROM expense JOIN type ON (expense.expense_type = type.type_id)
    WHERE expense.created_on >= unixepoch('now', 'start of month');

