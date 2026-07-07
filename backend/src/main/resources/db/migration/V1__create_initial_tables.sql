create table condominiums (
    id bigserial primary key,
    name varchar(255) not null,
    address varchar(255) not null,
    postal_code varchar(255) not null,
    city varchar(255) not null,
    phone varchar(255),
    mobile varchar(255),
    email varchar(255),
    tax_number varchar(255)
);

create table people (
    id bigserial primary key,
    name varchar(255) not null,
    email varchar(255),
    cpf varchar(255) unique,
    date_of_birth date,
    created_at timestamp,
    updated_at timestamp
);

create table residents (
    id bigserial primary key,
    person_id bigint not null references people(id),
    created_at timestamp,
    updated_at timestamp
);

create table dependents (
    id bigserial primary key,
    resident_id bigint not null references residents(id),
    person_id bigint not null references people(id),
    classification varchar(31) not null,
    created_at timestamp,
    updated_at timestamp
);

create table employees (
    id bigserial primary key,
    person_id bigint not null references people(id),
    function varchar(31) not null,
    wage numeric(12,2) not null,
    description varchar(255),
    created_at timestamp,
    updated_at timestamp
);

create table units (
    id bigserial primary key,
    code varchar(255) not null unique,
    num integer,
    street varchar(255),
    block varchar(31),
    situation varchar(31),
    permillage numeric(10,4) not null,
    active boolean not null,
    type varchar(31) not null,
    condominium_id bigint not null references condominiums(id),
    resident_id bigint not null references residents(id)
);

create table budgets (
    id bigserial primary key,
    "year" integer not null,
    version varchar(255) not null,
    budget_date date not null,
    status varchar(31) not null
);

create table expense_categories (
    id bigserial primary key,
    name varchar(255) not null unique
);

create table budget_categories (
    id bigserial primary key,
    budget_id bigint not null references budgets(id),
    category_id bigint not null references expense_categories(id),
    amount_cents integer not null
);

create table expenses (
    id bigserial primary key,
    budget_id bigint not null references budgets(id),
    category_id bigint not null references expense_categories(id),
    description varchar(255) not null,
    amount_cents integer not null,
    expense_date date not null
);

create table sub_budgets (
    id bigserial primary key,
    budget_id bigint not null references budgets(id),
    name varchar(255) not null,
    budget_date date not null
);

create table sub_budget_categories (
    id bigserial primary key,
    sub_budget_id bigint not null references sub_budgets(id),
    category_id bigint not null references expense_categories(id),
    description varchar(255) not null,
    amount_cents integer not null
);

create table budget_observations (
    id bigserial primary key,
    budget_id bigint not null references budgets(id),
    unit_code varchar(255) not null,
    description varchar(500) not null,
    unique (budget_id, unit_code)
);

create table budget_units (
    id bigserial primary key,
    budget_id bigint not null references budgets(id),
    unit_code varchar(255) not null,
    unique (budget_id, unit_code)
);

create table budget_category_units (
    id bigserial primary key,
    budget_category_id bigint not null references budget_categories(id),
    unit_code varchar(255) not null,
    unique (budget_category_id, unit_code)
);

create table sub_budget_units (
    id bigserial primary key,
    sub_budget_id bigint not null references sub_budgets(id),
    unit_code varchar(255) not null,
    unique (sub_budget_id, unit_code)
);

create table sub_budget_category_units (
    id bigserial primary key,
    sub_budget_category_id bigint not null references sub_budget_categories(id),
    unit_code varchar(255) not null,
    unique (sub_budget_category_id, unit_code)
);

create table debit_notices (
    id bigserial primary key,
    budget_id bigint not null,
    sub_budget_id bigint,
    type varchar(31) not null,
    unit_code varchar(255) not null,
    "month" integer not null,
    amount_cents integer not null,
    total_debt_cents integer not null,
    issue_date date not null,
    due_date date not null,
    description varchar(255) not null,
    settled boolean not null
);

create table unit_quotas (
    id bigserial primary key,
    budget_id bigint not null references budgets(id),
    unit_code varchar(255) not null,
    monthly_cents integer not null,
    annual_cents integer not null,
    unique (budget_id, unit_code)
);

create table sub_budget_unit_quotas (
    id bigserial primary key,
    sub_budget_id bigint not null references sub_budgets(id),
    unit_code varchar(255) not null,
    monthly_cents integer not null,
    annual_cents integer not null,
    unique (sub_budget_id, unit_code)
);

create table receipts (
    id bigserial primary key,
    receipt_date date not null,
    total_cents integer not null
);

create table receipt_lines (
    id bigserial primary key,
    receipt_id bigint not null references receipts(id),
    debit_notice_id bigint not null references debit_notices(id),
    paid_cents integer not null,
    description varchar(255) not null
);

create table users (
    id bigserial primary key,
    username varchar(255) not null unique,
    password varchar(255) not null,
    email varchar(255) not null unique,
    role varchar(31) not null,
    otp_code varchar(10),
    otp_expiry timestamp
);

create table document_files (
    id bigserial primary key,
    file_path varchar(500) not null,
    file_name varchar(255) not null,
    document_type varchar(50) not null,
    unit_code varchar(255) not null,
    creation_date timestamp not null
);

create table inventories (
    id bigserial primary key,
    name varchar(255) not null,
    type varchar(31) not null,
    created_at timestamp,
    updated_at timestamp
);

create table item_inventories (
    id bigserial primary key,
    name varchar(255) not null,
    description varchar(255),
    quantity integer not null,
    value numeric(12,2) not null,
    situation varchar(31) not null,
    inventory_id bigint not null references inventories(id) on delete cascade,
    created_at timestamp,
    updated_at timestamp
);

create table occurrences (
    id bigserial primary key,
    name varchar(255) not null,
    description varchar(255),
    vality date not null,
    type varchar(31) not null,
    created_at timestamp,
    updated_at timestamp
);

create table occurrence_residents (
    id bigserial primary key,
    occurrence_id bigint not null references occurrences(id) on delete cascade,
    resident_id bigint not null references residents(id),
    created_at timestamp,
    updated_at timestamp
);