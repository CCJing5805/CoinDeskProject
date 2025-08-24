CREATE TABLE IF NOT EXISTS currency (
    chart_name      VARCHAR(255) NOT NULL,
    code            VARCHAR(10)  NOT NULL,
    code_name       VARCHAR(10),
    symbol          VARCHAR(10),
    rate            VARCHAR(50),
    description     VARCHAR(255),
    rate_float      DECIMAL(10, 4),
    create_user     VARCHAR(50),
    create_datetime TIMESTAMP,
    update_user     VARCHAR(50),
    update_datetime TIMESTAMP,
    PRIMARY KEY (chart_name, code)
);