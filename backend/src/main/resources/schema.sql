CREATE TABLE IF NOT EXISTS Users (
  user_id INT PRIMARY KEY AUTO_INCREMENT,
  password VARCHAR(255) NOT NULL,
  nickname VARCHAR(50) NOT NULL,
  group_id INT,
  group_permission TINYINT NOT NULL DEFAULT 0,
  is_active TINYINT NOT NULL DEFAULT 1,
  unfreeze_date_time DATETIME NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT chk_users_perm CHECK (group_permission IN (0,1,2)),
  CONSTRAINT chk_users_active CHECK (is_active IN (0,1))
);

CREATE INDEX IF NOT EXISTS idx_users_group ON Users(group_id);
CREATE INDEX IF NOT EXISTS idx_users_active ON Users(is_active);

CREATE TABLE IF NOT EXISTS Groups (
  group_id INT PRIMARY KEY AUTO_INCREMENT,
  group_name VARCHAR(100) NOT NULL,
  description TEXT,
  status TINYINT NOT NULL DEFAULT 0,
  created_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  created_by_user_id INT,
  CONSTRAINT uq_groups_name UNIQUE (group_name),
  CONSTRAINT chk_groups_status CHECK (status IN (0,1,2))
);

CREATE INDEX IF NOT EXISTS idx_groups_status ON Groups(status);

CREATE TABLE IF NOT EXISTS UserGroups (
  user_group_id INT PRIMARY KEY AUTO_INCREMENT,
  user_id INT NOT NULL,
  group_id INT NOT NULL,
  group_permission TINYINT NOT NULL DEFAULT 0,
  join_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  status TINYINT NOT NULL DEFAULT 0,
  CONSTRAINT chk_usergroups_perm CHECK (group_permission IN (0,1,2)),
  CONSTRAINT chk_usergroups_status CHECK (status IN (0,1,2)),
  CONSTRAINT uq_usergroups UNIQUE (user_id, group_id)
);

CREATE TABLE IF NOT EXISTS Tasks (
  task_id INT PRIMARY KEY AUTO_INCREMENT,
  group_id INT NOT NULL,
  publisher_id INT NOT NULL,
  title VARCHAR(100) NOT NULL,
  content TEXT,
  publish_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  deadline DATETIME NULL,
  is_valid TINYINT NOT NULL DEFAULT 1,
  CONSTRAINT chk_tasks_valid CHECK (is_valid IN (0,1))
);

CREATE INDEX IF NOT EXISTS idx_tasks_group_deadline ON Tasks(group_id, deadline);

CREATE TABLE IF NOT EXISTS Entries (
  entry_id INT PRIMARY KEY AUTO_INCREMENT,
  task_id INT NOT NULL,
  submitter_id INT NOT NULL,
  summary VARCHAR(255) NOT NULL,
  content TEXT,
  submit_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  audit_status TINYINT NOT NULL DEFAULT 0,
  CONSTRAINT chk_entries_audit CHECK (audit_status IN (0,1,2,3))
);

CREATE INDEX IF NOT EXISTS idx_entries_task_submitter ON Entries(task_id, submitter_id);

CREATE TABLE IF NOT EXISTS AuditEntries (
  audit_entry_id INT PRIMARY KEY AUTO_INCREMENT,
  entry_id INT NOT NULL,
  auditor_id INT NOT NULL,
  audit_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  audit_result TINYINT NOT NULL,
  description TEXT,
  CONSTRAINT chk_audit_result CHECK (audit_result IN (0,1))
);

CREATE INDEX IF NOT EXISTS idx_audit_entry_auditor ON AuditEntries(entry_id, auditor_id);

CREATE TABLE IF NOT EXISTS Notifications (
  notification_id INT PRIMARY KEY AUTO_INCREMENT,
  publisher_id INT NOT NULL,
  group_id INT,
  publish_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  title VARCHAR(100) NOT NULL,
  content TEXT,
  is_pinned TINYINT NOT NULL DEFAULT 0,
  CONSTRAINT chk_notif_pinned CHECK (is_pinned IN (0,1))
);

CREATE INDEX IF NOT EXISTS idx_notifications_group_time ON Notifications(group_id, publish_time);

CREATE TABLE IF NOT EXISTS NotificationConfirmations (
  confirmation_id INT PRIMARY KEY AUTO_INCREMENT,
  notification_id INT NOT NULL,
  user_id INT NOT NULL,
  confirm_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT uq_notif_confirm UNIQUE (notification_id, user_id)
);

CREATE TABLE IF NOT EXISTS Attachments (
  attachment_id INT PRIMARY KEY AUTO_INCREMENT,
  group_id INT NOT NULL,
  owner_type VARCHAR(20) NOT NULL,
  owner_id INT NOT NULL,
  uploader_id INT NOT NULL,
  upload_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS AuditLogs (
  log_id INT PRIMARY KEY AUTO_INCREMENT,
  user_id INT,
  action VARCHAR(100) NOT NULL,
  table_name VARCHAR(50),
  action_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);
