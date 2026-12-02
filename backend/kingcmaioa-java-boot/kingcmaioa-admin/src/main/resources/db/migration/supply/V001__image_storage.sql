-- Idempotent on an existing or partially initialized supply database.
CREATE TABLE IF NOT EXISTS kcg_image_settings (
    id INT PRIMARY KEY,
    write_mode VARCHAR(12) NOT NULL DEFAULT 'DEFAULT',
    read_mode VARCHAR(12) NOT NULL DEFAULT 'LOCAL',
    delivery VARCHAR(12) NOT NULL DEFAULT 'APP',
    cdn_origin VARCHAR(255) NOT NULL DEFAULT '',
    previous_origin VARCHAR(255) NOT NULL DEFAULT '',
    job_state VARCHAR(12) NOT NULL DEFAULT 'IDLE',
    scan_cursor VARCHAR(50) NOT NULL DEFAULT '',
    job_store CHAR(64) NOT NULL DEFAULT ''
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS kcg_image_copy (
    store_id CHAR(64) NOT NULL,
    path_hash CHAR(64) NOT NULL,
    relative_path TEXT NOT NULL,
    state VARCHAR(12) NOT NULL,
    byte_size BIGINT NOT NULL DEFAULT 0,
    sha256 CHAR(64),
    error_message VARCHAR(255),
    PRIMARY KEY (store_id, path_hash),
    INDEX kcg_image_copy_queue (store_id, state, path_hash)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT IGNORE INTO kcg_image_settings (id) VALUES (1);
